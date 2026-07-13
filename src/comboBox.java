import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class comboBox extends JFrame implements ActionListener {
    // JComboBox= a gui component that combines a button or editable feild and drop down list

    JComboBox box;
    comboBox(){

        String[] animals={"cat","dog","muel"};

         box=new JComboBox(animals);
         box.addActionListener(this);


        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420,420);
        this.setLayout(new FlowLayout());
        this.getContentPane().setBackground(Color.darkGray);
        this.add(box);
        this.pack();
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==box){

            System.out.println(box.getSelectedItem());
        }

    }
}
