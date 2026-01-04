import javax.swing.*;


public class LibraryUI {
public static void main(String[] args) {
JFrame frame = new JFrame("Library Management System");
JButton issueBtn = new JButton("Issue Book");
JButton returnBtn = new JButton("Return Book");


issueBtn.setBounds(50, 50, 150, 30);
returnBtn.setBounds(50, 100, 150, 30);


frame.add(issueBtn);
frame.add(returnBtn);
frame.setSize(300, 250);
frame.setLayout(null);
frame.setVisible(true);


issueBtn.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Book Issued"));
returnBtn.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Book Returned"));
}
}
