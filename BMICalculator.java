
package bmi.calculator;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class BMICalculator {
    public static void main(String[] args) {
      JFrame x = new JFrame("BMI Calculator");
      x.setLayout(null);
      
      JLabel a = new JLabel("weight(kg)");
      a.setBounds(10, 10, 100, 30);
      JTextField weightField = new JTextField();
      weightField.setBounds(140, 10, 120, 30);
      
      JLabel b = new JLabel("height(m)");
      b.setBounds(10, 50, 100, 30);
      JTextField heightField = new JTextField();
      heightField.setBounds(140, 50, 120, 30);
      
      JLabel c = new JLabel("your BMI is");
      c.setBounds(10, 90, 100, 30);
      JTextField bmiField = new JTextField();
      bmiField.setEditable(false);
      bmiField.setBounds(140, 90, 120, 30);
      
      JLabel d =new JLabel("Outcome");
      d.setBounds(10, 130, 100, 30);
      JTextField recc = new JTextField();
      recc.setEditable(false);
      recc.setBounds(140, 130, 120, 30);
      
      
      JButton calculate = new JButton("calculate");
      calculate.setBounds(100, 170, 100, 30);
      calculate.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent e){
              float w = Float.parseFloat(weightField.getText());
              float k = Float.parseFloat(heightField.getText());
              float bmi = w/(k*k);
              String rec = null;
               if (bmi<18.5) {rec ="underweight";}
               else if (bmi>18.5 && bmi<25){ rec ="Normal";}
               else if (bmi>25&& bmi<30){rec="Overweight";}
               else rec = "obesse";
               
               bmiField.setText(String.format("%.2f", bmi));
               recc.setText(rec);
               
            }
        });
       x.add(a);
       x.add(weightField);
       x.add(b);
       x.add(heightField);
       x.add(c);
       x.add(bmiField);
       x.add(d);
       x.add(recc);
       x.add(calculate);
       x.setSize(300,300);
       x.setVisible(true);
       x.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
