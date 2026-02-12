import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FortuneTellerFrame extends JFrame
{
    private JPanel titlePanel;
    ImageIcon icon;
    private JLabel titleLabel;
    private JPanel contentPanel;
    private JTextArea fortuneTextArea;
    private JScrollPane fortuneScroll;
    private JPanel buttonPanel;
    private JButton fortuneButton;
    private  JButton quitButton;
    private int lastFortuneDex;

    public FortuneTellerFrame()
    {
        setTitle("Fortune Teller");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Title Panel
        titlePanel = new JPanel();
        titleLabel = new JLabel("Welcome to the Fortune Teller!");
        icon = new ImageIcon("src/FortuneTellerImage.png");
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        icon.setImage(icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        titleLabel.setIcon(icon);
        titlePanel.add(titleLabel);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.TOP);
        add(titlePanel, BorderLayout.NORTH);

        // Content Panel
        contentPanel = new JPanel();
        fortuneTextArea = new JTextArea(10, 30);
        fortuneTextArea.setEditable(false);
        fortuneScroll = new JScrollPane(fortuneTextArea);
        contentPanel.add(fortuneScroll);
        add(contentPanel, BorderLayout.CENTER);

        // Button Panel
        buttonPanel = new JPanel();
        fortuneButton = new JButton("Get Fortune");
        quitButton = new JButton("Quit");

        fortuneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] fortunes = {
                        "It will be a good day today!",
                        "A surprise is waiting for you.",
                        "Good news is on the way.",
                        "You will meet someone special.",
                        "Your hard work will pay off.",
                        "Your luck will turn around soon.",
                        "Change is coming, embrace it.",
                        "Probably not going to happen, but you should still try.",

                };
                int randomIndex;
                do {
                    randomIndex = (int)(Math.random() * fortunes.length);
                } while (randomIndex == lastFortuneDex);

                lastFortuneDex = randomIndex;
                fortuneTextArea.append(fortunes[randomIndex] + "\n\n");
                fortuneTextArea.setCaretPosition(fortuneTextArea.getDocument().getLength());
            }
        });

        quitButton.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        buttonPanel.add(fortuneButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args)
    {
        FortuneTellerFrame frame = new FortuneTellerFrame();
    }

}
