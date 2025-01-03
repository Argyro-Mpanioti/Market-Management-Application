import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SelectSubcategory {
    JFrame frame;
    JDialog dialog;
    private String subcategory;
    private String pieces;
    private JPanel panelReturned;
    public SelectSubcategory(String[] subcat,boolean makeFrame,boolean askPieces)
    {
        if(makeFrame)
        {
            makeFrame(subcat);
        }
        else
        {
            createPanel(subcat,askPieces);
        }
    }

    private void makeFrame(String[] subcat)
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();

        panel.setLayout(new BorderLayout());

        JLabel label=new JLabel("Διάλεξε υποκατηγορία:");
        panel.add(label);



        for(int i=1;i<subcat.length;i++)
        {

            JRadioButton radioButton=new JRadioButton(subcat[i]);
            panel.add(radioButton);

            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    subcategory=radioButton.getText();
                    panel.add(radioButton);
                }
            });


        }

        frame.add(panel);
        frame.setVisible(true);

    }

    private void createPanel(String[] subcat,boolean askPieces)
    {
        JPanel panel=new JPanel();

        JLabel label=new JLabel("Διάλεξε υποκατηγορία:");
        panel.add(label);

        dialog=new JDialog();

        dialog.add(panel);


        dialog.setSize(100,200);

        panelReturned=new JPanel();
        panelReturned.setLayout(new BorderLayout());

        panel.setLayout(new GridLayout(0,1));

        ButtonGroup buttonGroup=new ButtonGroup();
        JRadioButton radioButton;


        for(int i=1;i<subcat.length;i++)
        {
            radioButton=new JRadioButton();
            radioButton.setText(subcat[i]);

            JRadioButton finalRadioButton = radioButton;
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {


                    subcategory=finalRadioButton.getText();

                    if(askPieces)
                    {
                        SelectPieces selectPieces=new SelectPieces(subcategory);
                        pieces=selectPieces.getPieces();
                        dialog.dispose();
                    }
                    else
                    {
                        dialog.dispose();
                    }


                }
            });

            buttonGroup.add(radioButton);
            panel.add(radioButton);

        }
        dialog.setModal(true);
        dialog.setVisible(true);

    }

    public String getSubcategory() {
        return subcategory;
    }

    public JPanel getPanelReturned() {
        return panelReturned;
    }

    public String getPieces() {
        return pieces;
    }

}
