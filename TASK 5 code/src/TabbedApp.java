import javax.swing.*;
public class TabbedApp {
    public TabbedApp () {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        JTabbedPane pane = new JTabbedPane();
        pane.addTab("Tab 1", createTab1 ());
        pane.addTab("Tab 2", createTab2 ());
        pane.addTab("Tab 3", createTab3 ());
        pane.addTab("Tab 4", createTab4 ());
        pane.addTab("Tab 5", createTab5 ());
        frame.add(pane);
        frame.setVisible(true);
    }
    public  JPanel createTab1(){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Input Field 1"));
        panel.add(new JTextField(15));
        return panel;
    }
    public  JPanel createTab2(){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Input Field 2"));
        panel.add(new JTextField(15));
        return panel;
    }
    public  JPanel createTab3(){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Input Field 3"));
        panel.add(new JTextField(15));
        return panel;
    }
    public  JPanel createTab4(){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Input Field 4"));
        panel.add(new JTextField(15));
        return panel;
    }
    public  JPanel createTab5(){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Input Field 5"));
        panel.add(new JTextField(15));
        return panel;
    }
    }