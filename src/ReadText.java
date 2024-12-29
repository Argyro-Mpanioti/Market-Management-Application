import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class ReadText {
    private JFrame frame;
    private String text;

    private ArrayList<String> returnArray;

    public ReadText(String str)
    {
        makeFrame(str);
    }

    public ReadText(ArrayList<String> array,ArrayList<String[]> cat0_subcat,ArrayList<Product> products)
    {
        makeFrame(array,cat0_subcat,products);
    }

    private void makeFrame(String str)
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();
        JLabel label=new JLabel("Δώσε "+str+" : ");
        panel.add(label);
        TextField textField=new TextField(10);
        panel.add(textField);

        frame.add(panel);
        frame.setVisible(true);

        text=textField.getText();
    }

    private void makeFrame(ArrayList<String> array,ArrayList<String[]> cat0_subcat,ArrayList<Product> products)
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(0,1));

        JPanel panel=new JPanel();

        returnArray=new ArrayList<>();

        ArrayList<TextField> textFields=new ArrayList<>();

        for(String str:array)
        {
            JLabel label=new JLabel("Δώσε "+str+" : ");
            panel.add(label);
            TextField textField=new TextField(10);
            panel.add(textField);
            textFields.add(textField);
        }



        SelectCategory selectCategory=new SelectCategory(cat0_subcat,true,false);
        panel.add(selectCategory.getPanelReturned());

        returnArray.add(selectCategory.getCategory());
        returnArray.add(selectCategory.getSelectSubcategoryReturn().getSubcategory());




        JButton button=new JButton("Submit");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                frame.dispose();
                try
                {
                    for(int i=0;i<textFields.size();i++)
                    {
                        returnArray.add(textFields.get(i).getText());
                    }

                    String kgOrPieces;


                    if(returnArray.get(4).equals("Φρούτα")||returnArray.get(4).equals("Λαχανικά"))
                    {
                        kgOrPieces="kg";
                    }
                    else
                    {
                        kgOrPieces="τεμάχια";
                    }

                    JLabel label=new JLabel("Δώσε ποσότητα σε " +kgOrPieces+" : ");
                    panel.add(label);
                    TextField textField=new TextField(10);
                    panel.add(textField);

                    returnArray.add(textField.getText());
                    Manager.continueSubmit(returnArray,products);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        panel.add(button);

        frame.add(panel);
        frame.setVisible(true);
    }

    public String getText() {
        return text;
    }

}
