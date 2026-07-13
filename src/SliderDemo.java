//import javax.swing.*;
//import javax.swing.event.ChangeEvent;
//import javax.swing.event.ChangeListener;
//import java.awt.*;
//
//public class SliderDemo  implements ChangeListener {
//    // JSlider = a gui component that lets user enter a value by using
//    // an adjustable sliding knob on track
//
//    JFrame frame;
//    JPanel panel;
//    JLabel cal;
//    JLabel far;
//    JLabel kal;
//    JSlider slider;
//
//    SliderDemo(){
//        frame=new JFrame("JSlider");
//        panel=new JPanel();
//        cal=new JLabel();
//        far=new JLabel();
//
//        slider=new JSlider(0,100,50);
//        slider.setPreferredSize(new Dimension(400,200));
//
//        slider.setPaintTicks(true);
//        slider.setMinorTickSpacing(10);
//
//        slider.setPaintTrack(true);
//        slider.setMajorTickSpacing(25);
//
//        slider.setPaintLabels(true);
//        slider.setFont(new Font("MV Boli",Font.PLAIN,15));
//
//        // calcius
//        cal.setFont(new Font("MV Boli",Font.PLAIN,25));
//        cal.setText("°C = "+ slider.getValue());
//
//        //faranhiet
//        far.setFont(new Font("MV Boli",Font.PLAIN,25));
//        far.setText("°F = "+ slider.getValue()/23);
//
//        slider.addChangeListener(this);
//
//        slider.setOrientation(SwingConstants.VERTICAL);
//        //slider.setOrientation(SwingConstants.HORIZONTAL);
//
//        panel.add(slider);
//        panel.add(cal);
//        panel.add(cal);
//        frame.add(panel);
//
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(400,400);
//        frame.setVisible(true);
//    }
//
//    @Override
//    public void stateChanged(ChangeEvent e) {
//        cal.setText("°C = "+ slider.getValue());
//
//    }
//
//    public static void main(String args[]) {
//        new SliderDemo();
//    }
//}


import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class SliderDemo implements ChangeListener {
    // JSlider = a gui component that lets user enter a value by using
    // an adjustable sliding knob on track

    JFrame frame;
    JPanel panel;
    JLabel cal;
    JLabel far;
    JLabel kal;
    JSlider slider;

    SliderDemo() {
        frame = new JFrame("JSlider");
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // stack labels neatly

        cal = new JLabel();
        far = new JLabel();
        kal = new JLabel(); // was missing before

        slider = new JSlider(0, 100, 50);
        slider.setPreferredSize(new Dimension(400, 200));

        slider.setPaintTicks(true);
        slider.setMinorTickSpacing(10);

        slider.setPaintTrack(true);
        slider.setMajorTickSpacing(25);

        slider.setPaintLabels(true);
        slider.setFont(new Font("Dialog", Font.PLAIN, 15));

        // celsius
        cal.setFont(new Font("Dialog", Font.PLAIN, 25));
        cal.setText("°C = " + slider.getValue());

        // fahrenheit: F = C * 9/5 + 32
        far.setFont(new Font("Dialog", Font.PLAIN, 25));
        far.setText("°F = " + toFahrenheit(slider.getValue()));

        // kelvin: K = C + 273.15
        kal.setFont(new Font("Dialog", Font.PLAIN, 25));
        kal.setText("K = " + toKelvin(slider.getValue()));

        slider.addChangeListener(this);

        slider.setOrientation(SwingConstants.VERTICAL);
        // slider.setOrientation(SwingConstants.HORIZONTAL);

        panel.add(slider);
        panel.add(cal);
        panel.add(far); // was duplicated cal before, now correctly adds far
        panel.add(kal); // kal was never added before

        frame.add(panel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new FlowLayout());
        frame.getContentPane().setBackground(Color.blue);
        frame.setVisible(true);
    }

    // helper methods so the conversion logic isn't duplicated
    private double toFahrenheit(int celsius) {
        return celsius * 9.0 / 5 + 32;
    }

    private double toKelvin(int celsius) {
        return celsius + 273.15;
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        int value = slider.getValue();
        cal.setText("°C = " + value);
        far.setText("°F = " + toFahrenheit(value));
        kal.setText("K = " + toKelvin(value));
    }

    public static void main(String[] args) {
        //SwingUtilities.invokeLater(SliderDemo::new);
        new SliderDemo();
    }
}

