import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrameServer extends JFrame {
    private JTextField messageField;
    private JLabel messageLabel;
    private ClientFrame clientFrame;

    public FrameServer() {
        setTitle("Server");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        messageField = new JTextField(20);
        JButton sendButton = new JButton("Send");
        messageLabel = new JLabel("Message");
        add(messageLabel);
        add(messageField);
        add(sendButton);

        clientFrame = new ClientFrame(this);

        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String message = messageField.getText();
                clientFrame.getMessageLabel().setText(message);
            }
        });

        setSize(300, 100);
        setVisible(true);
    }

    public JLabel getMessageLabel() {
        return messageLabel;
    }

    public static void main(String[] args) {
        new ServerFrame();
    }
}