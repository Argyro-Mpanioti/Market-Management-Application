import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class SelectCharacteristics {
    JFrame frame;
    private boolean titleChange,descriptionChange,subcategoryChange,categoryChange,priceChange,piecesChange;

    public SelectCharacteristics()
    {
        makeFrame();
    }
    private void makeFrame()
    {
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label=new JLabel("Διάλεξε τα χαρακτηριστικά που θέλεις να αλλάξουν");

        JPanel panel=new JPanel();
        panel.add(label);

        JCheckBox checkBoxTitle=new JCheckBox("Τίτλος");
        panel.add(checkBoxTitle);
        checkBoxTitle.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e) {

                if (e.getStateChange() == ItemEvent.SELECTED) {
                    titleChange=true;
                } else {
                    titleChange=false;
                }
            }
        });

        JCheckBox checkBoxDescription=new JCheckBox("Περιγραφή");
        panel.add(checkBoxDescription);
        checkBoxDescription.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    descriptionChange=true;
                } else
                {
                    descriptionChange=false;
                }
            }
        });


        JCheckBox checkBoxCategory=new JCheckBox("Κατηγορία");
        panel.add(checkBoxCategory);
        checkBoxCategory.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    categoryChange=true;
                } else
                {
                    categoryChange=false;
                }
            }
        });


        JCheckBox checkBoxSubcategory=new JCheckBox("Υποκατηγορία");
        panel.add(checkBoxSubcategory);
        checkBoxSubcategory.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    subcategoryChange=true;
                } else
                {
                    subcategoryChange=false;
                }
            }
        });

        JCheckBox checkBoxPrice=new JCheckBox("Τιμή");
        panel.add(checkBoxPrice);
        checkBoxPrice.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    priceChange=true;
                } else
                {
                    priceChange=false;
                }
            }
        });

        JCheckBox checkBoxPieces=new JCheckBox("Ποσότητα");
        panel.add(checkBoxPieces);
        checkBoxPieces.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    piecesChange=true;
                } else
                {
                    piecesChange=false;
                }
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    public boolean getTitleChange()
    {
        return titleChange;
    }
    public boolean getDescriptionChange()
    {
        return descriptionChange;
    }
    public boolean getCategoryChange()
    {
        return categoryChange;
    }
    public boolean getSubcategoryChange()
    {
        return subcategoryChange;
    }
    public boolean getPriceChange()
    {
        return priceChange;
    }
    public boolean getPiecesChange()
    {
        return piecesChange;
    }

}
