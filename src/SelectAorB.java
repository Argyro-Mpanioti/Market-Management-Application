import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectAorB {
    private JDialog dialog;
    private boolean searchA,searchB;
    private boolean windowClosedAbruptly;



    public SelectAorB(String text, String textA, String textB)
    {
        makeFrame(text,textA,textB);
    }

    public void makeFrame(String text,String textA,String textB)
    {
        windowClosedAbruptly=false;

        dialog=new JDialog();
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel(new BorderLayout());

        JLabel label=new JLabel(text);

        panel.add(label,BorderLayout.PAGE_START);

        JPanel panelCenter=new JPanel(new GridLayout(2,1,10,10));

        JRadioButton radioButtonA=new JRadioButton(textA);
        panelCenter.add(radioButtonA);
        radioButtonA.addItemListener(new ItemListener()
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

        JRadioButton radioButtonB=new JRadioButton(textB);
        panelCenter.add(radioButtonB);
        radioButtonB.addItemListener(new ItemListener()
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

        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(radioButtonA);
        buttonGroup.add(radioButtonB);

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(searchA || searchB)
                {
                    dialog.dispose();
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Πρέπει να επιλέξεις μία από τις δύο επιλογές","Σφάλμα",JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                windowClosedAbruptly=true;
            }
        });

        panel.add(panelCenter,BorderLayout.CENTER);

        JPanel panelEnd=new JPanel();
        panelEnd.add(button);

        panel.add(panelEnd,BorderLayout.PAGE_END);


        dialog.add(panel);

        dialog.pack();
        dialog.setLocationRelativeTo(null);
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
