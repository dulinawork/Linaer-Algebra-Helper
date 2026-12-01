
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * LinearAlgebraGUI - a simple Swing window around the existing terminal program.
 * It redirects System.out / System.err into a text area and System.in from a text field,
 * then runs Main.main(...) on a background thread. No other file needs to change.
 */
public class LinearAlgebraGUI {

    private static JTextArea output;
    private static JTextField input;
    private static JButton sendButton;
    private static final QueueInputStream inputStream = new QueueInputStream();

    public static void main(String[] args) throws Exception {
        // 1) Redirect the streams BEFORE Main (and its static Scanners) is loaded
        System.setIn(inputStream);
        PrintStream guiOut = new PrintStream(new GuiOutputStream(), true, "UTF-8");
        System.setOut(guiOut);
        System.setErr(guiOut);

        // 2) Build the window on the Swing thread
        SwingUtilities.invokeLater(LinearAlgebraGUI::createWindow);
    }

    // ---------------------------------------------------------------
    // Window
    // ---------------------------------------------------------------
    private static void createWindow() {
        JFrame frame = new JFrame("Linear Algebra Helper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 650);
        frame.setLocationRelativeTo(null);

        // Output area (read-only, monospaced so the aligned working lines up)
        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        output.setLineWrap(false);
        output.setBackground(Color.BLACK);
        output.setForeground(Color.GREEN);
        JScrollPane scroll = new JScrollPane(output);

        // Input row
        input = new JTextField();
        input.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        sendButton = new JButton("Send");
        JButton clearButton = new JButton("Clear");

        JPanel buttons = new JPanel(new GridLayout(1, 2, 5, 0));
        buttons.add(sendButton);
        buttons.add(clearButton);

        JPanel bottom = new JPanel(new BorderLayout(5, 0));
        bottom.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.EAST);

        frame.add(scroll, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        // Enter key and Send button do the same thing
        input.addActionListener(e -> sendInput());
        sendButton.addActionListener(e -> sendInput());
        clearButton.addActionListener(e -> {
            output.setText("");
            input.requestFocusInWindow();
        });

        frame.setVisible(true);
        input.requestFocusInWindow();

        startProgram();
    }

    // Takes the typed text, echoes it like a terminal, and feeds it to the Scanners
    private static void sendInput() {
        String text = input.getText();
        input.setText("");
        output.append(text + "\n");
        output.setCaretPosition(output.getDocument().getLength());
        inputStream.feed(text + "\n");
        input.requestFocusInWindow();
    }

    // Runs the existing main menu on a background thread (Scanner blocks while waiting)
    private static void startProgram() {
        Thread worker = new Thread(() -> {
            try {
                Main.main(new String[0]);
            } catch (Throwable t) {
                t.printStackTrace();   // goes to the text area
            }
            SwingUtilities.invokeLater(() -> {
                output.append("\n--- Program finished. Close the window to exit. ---\n");
                output.setCaretPosition(output.getDocument().getLength());
                input.setEnabled(false);
                sendButton.setEnabled(false);
            });
        });
        worker.setDaemon(true);
        worker.start();
    }

    // ---------------------------------------------------------------
    // Output stream: everything printed goes into the text area
    // ---------------------------------------------------------------
    private static class GuiOutputStream extends OutputStream {
        @Override
        public void write(int b) {
            write(new byte[]{(byte) b}, 0, 1);
        }

        @Override
        public void write(byte[] b, int off, int len) {
            String text = new String(b, off, len, StandardCharsets.UTF_8);
            // remove terminal bold/reset codes such as ESC[1m and ESC[0m
            final String clean = text.replaceAll("\u001B\\[[0-9;]*m", "");
            SwingUtilities.invokeLater(() -> {
                output.append(clean);
                output.setCaretPosition(output.getDocument().getLength());
            });
        }
    }

    // ---------------------------------------------------------------
    // Input stream: the GUI puts bytes in, the Scanners take them out
    // ---------------------------------------------------------------
    private static class QueueInputStream extends InputStream {
        private final LinkedBlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

        void feed(String text) {
            for (byte b : text.getBytes(StandardCharsets.UTF_8)) {
                queue.add(b & 0xFF);
            }
        }

        // Blocks until a byte is available
        @Override
        public int read() throws IOException {
            try {
                return queue.take();
            } catch (InterruptedException e) {
                throw new InterruptedIOException();
            }
        }

        // Blocks for the first byte only, then returns whatever else is already waiting.
        // (The default version would keep blocking and hang the Scanner.)
        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            if (len == 0) {
                return 0;
            }
            b[off] = (byte) read();
            int count = 1;
            Integer next;
            while (count < len && (next = queue.poll()) != null) {
                b[off + count] = (byte) next.intValue();
                count++;
            }
            return count;
        }

        @Override
        public int available() {
            return queue.size();
        }
    }
}