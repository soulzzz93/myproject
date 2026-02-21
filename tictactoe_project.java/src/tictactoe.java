import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class tictactoe implements ActionListener {

    JFrame frame = new JFrame("Tic Tac Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JButton[][] buttons = new JButton[3][3];

    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX;
    boolean gameOver = false;
    int turns = 0;

    public static void main(String[] args) {
        @SuppressWarnings("unused")
        tictactoe game = new tictactoe();
    }

    @SuppressWarnings("Convert2Lambda")
    public tictactoe() {
        frame.setSize(600, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        textLabel.setBackground(Color.DARK_GRAY);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD,50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic Tac Toe");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                boardPanel.add(buttons[i][j]);
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 80));
                buttons[i][j].setFocusable(false);
                buttons[i][j].setBackground(Color.darkGray);
                buttons[i][j].setForeground(Color.WHITE);
                buttons[i][j].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        tictactoe.this.actionPerformed(e);
                    }
                });
            }
        }

        frame.add(textPanel, BorderLayout.NORTH);
        frame.add(boardPanel);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        JButton clicked = (JButton) e.getSource();
        if (!clicked.getText().equals("")) return;

        clicked.setText(currentPlayer);
        turns++;

        if (checkWin()) {
            textLabel.setForeground(Color.green);
            textLabel.setText(currentPlayer + " wins!");
            gameOver = true;
        } else if (turns == 9) {
            textLabel.setForeground(Color.orange);
            textLabel.setText("Draw!");
            gameOver = true;
        } else {
            currentPlayer = currentPlayer.equals(playerX) ? playerO : playerX;
            textLabel.setText(currentPlayer + "'s turn");
        }
    }

    public boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (buttons[i][0].getText().equals(currentPlayer) &&
                buttons[i][1].getText().equals(currentPlayer) &&
                buttons[i][2].getText().equals(currentPlayer)) {
                    buttons[i][0].setBackground(Color.GREEN);
                    buttons[i][1].setBackground(Color.GREEN);
                    buttons[i][2].setBackground(Color.GREEN);
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (buttons[0][i].getText().equals(currentPlayer) &&
                buttons[1][i].getText().equals(currentPlayer) &&
                buttons[2][i].getText().equals(currentPlayer)) {
                buttons[0][i].setBackground(Color.GREEN);
                buttons[1][i].setBackground(Color.GREEN);
                buttons[2][i].setBackground(Color.GREEN);
                return true;
            }
        }

        // Check diagonals
        if (buttons[0][0].getText().equals(currentPlayer) &&
            buttons[1][1].getText().equals(currentPlayer) &&
            buttons[2][2].getText().equals(currentPlayer)) {
            buttons[0][0].setBackground(Color.GREEN);
            buttons[1][1].setBackground(Color.GREEN);
            buttons[2][2].setBackground(Color.GREEN);
            return true;
        }
        if (buttons[0][2].getText().equals(currentPlayer) &&
            buttons[1][1].getText().equals(currentPlayer) &&
            buttons[2][0].getText().equals(currentPlayer)) {
            buttons[0][2].setBackground(Color.GREEN);
            buttons[1][1].setBackground(Color.GREEN);
            buttons[2][0].setBackground(Color.GREEN);
            return true;
        }

        return false;
    }
} 




    

  

            

            
        




 
 