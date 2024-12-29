import javax.swing.*;

public class WriteText {
    JFrame frame;
    public WriteText(String text)
    {
        makeFrame(text);
    }
    private void makeFrame(String text)
    {
        frame=new JFrame();
        frame.setTitle("Μήνυμα");
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label=new JLabel(text);

        JPanel panel=new JPanel();

        panel.add(label);
        frame.add(panel);

        frame.setVisible(true);
    }
}
