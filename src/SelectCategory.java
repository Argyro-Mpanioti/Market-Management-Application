import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;

public class SelectCategory {
    JFrame frame;
    private String category;
    private String subcategory;
    private SelectSubcategory selectSubcategoryReturn;

    private JPanel panelReturned;

    public SelectCategory(ArrayList<String[]> cat0_subcat,boolean askForSubcategory,boolean makeFrame,boolean askPieces)
    {
        if (makeFrame)
        {
            makeFrame(cat0_subcat, askForSubcategory,askPieces);
        }
        else
        {
            createPanel(cat0_subcat, askForSubcategory,askPieces);
        }
    }
    private void makeFrame(ArrayList<String[]> cat0_subcat,boolean askForSubcategory,boolean askPieces)
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();

        JLabel label=new JLabel("Διάλεξε κατηγορία:");
        panel.add(label);



        JRadioButton radioButton;

        for(int i=0;i<cat0_subcat.size();i++)
        {
            radioButton=new JRadioButton(cat0_subcat.get(i)[0]);

            JRadioButton finalRadioButton = radioButton;
            int j = i;
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    category=finalRadioButton.getText();
                    if(askForSubcategory){
                        SelectSubcategory selectSubcategory=new SelectSubcategory(cat0_subcat.get(j),false,askPieces);
                        subcategory=selectSubcategory.getSubcategory();
                    }
                }
            });

            panel.add(radioButton);
        }

        frame.add(panel);

        frame.setVisible(true);

    }


    private void createPanel(ArrayList<String[]> cat0_subcat,boolean askForSubcategory,boolean askPieces)
    {
        JPanel panel=new JPanel();

        JLabel label=new JLabel("Διάλεξε κατηγορία:");
        panel.add(label);

        panel.setLayout(new GridLayout(0,1));

        ButtonGroup buttonGroup=new ButtonGroup();
        JRadioButton radioButton;

        for(int i=0;i<cat0_subcat.size();i++)
        {
            radioButton=new JRadioButton(cat0_subcat.get(i)[0]);

            JRadioButton finalRadioButton = radioButton;
            int j = i;
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    category=finalRadioButton.getText();
                    if(askForSubcategory){
                        SelectSubcategory selectSubcategory=new SelectSubcategory(cat0_subcat.get(j),false,askPieces);
                        selectSubcategoryReturn=selectSubcategory;
                        subcategory=selectSubcategory.getSubcategory();
                    }
                }
            });
            buttonGroup.add(radioButton);
            panel.add(radioButton);
        }

        panelReturned=panel;

    }

    public String getCategory() {
        return category;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public SelectSubcategory getSelectSubcategoryReturn() {
        return selectSubcategoryReturn;
    }

    public JPanel getPanelReturned() {
        return panelReturned;
    }
}
