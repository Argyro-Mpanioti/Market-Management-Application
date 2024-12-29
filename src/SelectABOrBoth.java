import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class SelectABOrBoth {
    private JFrame frame;
    private boolean searchA,searchB;
    public SelectABOrBoth(String text,String textA,String textB)
    {
        makeFrame(text,textA,textB);
    }

    public void makeFrame(String text,String textA,String textB)
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label=new JLabel(text);

        JPanel panel=new JPanel();
        panel.add(label);

        JCheckBox checkBoxA=new JCheckBox(textA);
        panel.add(checkBoxA);
        checkBoxA.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e) {

                if (e.getStateChange() == ItemEvent.SELECTED) {
                    searchA=true;
                } else {
                    searchA=false;
                }
            }
        });

        JCheckBox checkBoxB=new JCheckBox(textB);
        panel.add(checkBoxB);
        checkBoxB.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    searchB=true;
                } else
                {
                    searchB=false;
                }
            }
        });

        frame.setVisible(true);
    }
    public boolean getSearchA()
    {
        return searchA;
    }
    public boolean getSearchB()
    {
        return searchB;
    }
}
