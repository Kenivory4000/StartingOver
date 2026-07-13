import javax.swing.*;

public  class HelloWorld extends JFrame {

    public HelloWorld(){

setTitle("Starting Over");
setSize(500,400);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);


JButton button = new JButton("GO!!!");
JLabel label = new JLabel("Names");
JTextField field = new JTextField("     ");


JPanel panel = new JPanel();

panel.add(button);
panel.add(label);
panel.add(field);

add(panel);
    }
    public static void main(String[] args) {

       new HelloWorld().setVisible(true);

    }
}