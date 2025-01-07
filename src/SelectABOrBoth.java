import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectABOrBoth {
    private JDialog dialog;
    private boolean searchA,searchB;
    private boolean windowClosedAbruptly;
    public SelectABOrBoth(String text,String textA,String textB)
    {
        makeFrame(text,textA,textB);
    }

    public void makeFrame(String text,String textA,String textB)
    {
        windowClosedAbruptly=false;

        dialog=new JDialog();
        dialog.setSize(800, 300);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        JLabel label=new JLabel(text);

        JPanel panel=new JPanel();

        panel.setLayout(new GridLayout(4,1,10,10));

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

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                windowClosedAbruptly=true;
            }
        });

        panel.add(button);

        dialog.add(panel);

        dialog.pack();

        dialog.setModal(true);
        dialog.setVisible(true);
    }
    public boolean getSearchA()
    {
        return searchA;
    }
    public boolean getSearchB()
    {
        return searchB;
    }

    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
