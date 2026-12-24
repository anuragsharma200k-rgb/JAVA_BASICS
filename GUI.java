import javax.swing.JOptionPane;
public class GUI{
public static void main(String[]args){

    String name = JOptionPane.showInputDialog("Enter a number");
    JOptionPane.showMessageDialog(null," HELLO " +name);
    int age = Integer.parseInt(JOptionPane.showInputDialog("Enter you age"));
        JOptionPane.showMessageDialog(null,"you are " +age+ " Years old");
        double height = Double.parseDouble(JOptionPane.showInputDialog("Enter your height"));
        JOptionPane.showMessageDialog(null,"You are " +height+ " cm tall");
        double weight = Double.parseDouble(JOptionPane.showInputDialog("Enter your weight"));
        JOptionPane.showMessageDialog(null,"Your weight is  " +weight+ "kg");


}
}