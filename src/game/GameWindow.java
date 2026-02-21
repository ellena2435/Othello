package game;



import javax.swing.*;

public class GameWindow extends JFrame {

    public GameWindow(int aiDepth, boolean userFirst) {
        GamePanel gp = new GamePanel(aiDepth, userFirst);
        this.add(gp);
        this.setTitle("MyReversi ");
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.pack();
        this.setVisible(true);
    }

    public static void main(String[] args) {

        // Ask for AI search depth
        String inputDepth = JOptionPane.showInputDialog(
                null,
                "Enter the maximum search depth for MiniMax (e.g. 3–8):",
                "AI Configuration",
                JOptionPane.QUESTION_MESSAGE
        );

        int depth = 4; // default
        try {
            if (inputDepth != null) depth = Integer.parseInt(inputDepth.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input — using default depth 4.");
        }

        // Ask who plays first
        int choice = JOptionPane.showOptionDialog(
                null,
                "Who should play first?",
                "Choose Starting Player",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Me (Black)", "Computer (Black)"},
                "Me (Black)"
        );

        boolean userFirst = (choice == 0); // true if user chose to go first

        new GameWindow(depth, userFirst);
    }
}