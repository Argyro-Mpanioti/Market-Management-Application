package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Η κλάση SelectCharacteristics δημιουργεί το παράθυρο με το οποίο ο διαχειριστής μπορεί να επιλέξει ποια από τα χαρακτηριστικά του προϊόντος
 * θέλει να αλλάξει.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class SelectCharacteristics
{
    private JDialog dialog; //Το παράθυρο με το οποίο ο διαχειριστής μπορεί να επιλέξει ποια από τα χαρακτηριστικά του προϊόντος θέλει να αλλάξει.
    private boolean titleChange,descriptionChange,subcategoryChange,categoryChange,priceChange,quantityChanges; //Αυτές είναι boolean μεταβλητές
    //που παίρνουν την τιμή true αν και μόνο αν ο διαχειριστής επιλέξει να αλλάξει το αντίστοιχο στοιχείο του προϊόντος
    private boolean windowClosedAbruptly; //Το boolean πεδίο που καθορίζει αν το dialog έκλεισε απότομα, δηλαδή αν το έκλεισε ο χρήστης χωρίς
    //να πατήσει το κουμπί που γράφει "Enter"

    /**
     * O κατασκευαστής της SelectCharacteristics δημιουργεί το παράθυρο με το οποίο ο διαχειριστής μπορεί να επιλέξει ποια από τα
     * χαρακτηριστικά του προϊόντος θέλει να αλλάξει
     */
    public SelectCharacteristics()
    {
        dialog =new JDialog();
        dialog.setModal(true);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        windowClosedAbruptly=false;

        JLabel label=new JLabel("Διάλεξε τα χαρακτηριστικά που θέλεις να αλλάξουν");


        JPanel panelPageStart =new JPanel();
        panelPageStart.add(label);

        JPanel panelCenter =new JPanel();
        panelCenter.setLayout(new GridLayout(0,1));

        JCheckBox checkBoxTitle=new JCheckBox("Τίτλος");
        panelCenter.add(checkBoxTitle);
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
        panelCenter.add(checkBoxDescription);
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
        panelCenter.add(checkBoxCategory);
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
        panelCenter.add(checkBoxSubcategory);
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
        panelCenter.add(checkBoxPrice);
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

        JCheckBox checkBoxQuantity =new JCheckBox("Ποσότητα");
        panelCenter.add(checkBoxQuantity);
        checkBoxQuantity.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    quantityChanges =true;
                } else
                {
                    quantityChanges =false;
                }
            }
        });

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if(!titleChange && !descriptionChange && !subcategoryChange && !categoryChange && !priceChange && !quantityChanges)
                {
                    JOptionPane.showMessageDialog(null,"Δεν επέλεξες καμία κατηγορία","Προσοχή",JOptionPane.WARNING_MESSAGE);
                }
                else
                {
                    dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    dialog.dispose();
                }
            }
        });

        JPanel panelPageEnd=new JPanel();
        panelPageEnd.add(button);

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int answer;
                answer=JOptionPane.showConfirmDialog(null,"Θέλεις να επιστρέψεις στο μενού επιλογής δράσης;","Κλείσιμο μενού",JOptionPane.YES_NO_OPTION);
                if(answer==JOptionPane.YES_OPTION)
                {
                    windowClosedAbruptly=true;
                    dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    dialog.dispose();
                }
            }
        });

        dialog.setLayout(new BorderLayout());

        dialog.add(panelPageStart,BorderLayout.PAGE_START);
        dialog.add(panelCenter,BorderLayout.CENTER);
        dialog.add(panelPageEnd,BorderLayout.PAGE_END);

        dialog.setTitle("Μενού επιλογής χαρακτηριστικών");
        dialog.setVisible(true);
    }

    /**
     * Getter για το titleChange
     *
     * @return true αν αλλάζει ο τίτλος του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getTitleChange()
    {
        return titleChange;
    }

    /**
     * Getter για το descriptionChange
     *
     * @return true αν αλλάζει η περιγραφή του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getDescriptionChange()
    {
        return descriptionChange;
    }

    /**
     * Getter για το categoryChange
     *
     * @return true αν αλλάζει η κατηγορία του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getCategoryChange()
    {
        return categoryChange;
    }

    /**
     * Getter για το subcategoryChange
     *
     * @return true αν αλλάζει η υποκατηγορία του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getSubcategoryChange()
    {
        return subcategoryChange;
    }

    /**
     * Getter για το priceChange
     *
     * @return true αν αλλάζει η τιμή του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getPriceChange()
    {
        return priceChange;
    }

    /**
     * Getter για το quantityChanges
     *
     * @return true αν αλλάζει η ποσότητα του προϊόντος, false αν δεν αλλάζει
     */
    public boolean getQuantityChanges()
    {
        return quantityChanges;
    }

    /**
     * Getter για το windowClosedAbruptly
     *
     * @return true αν ο χρήστησς κλείνει απότομα το dialog επιλογής των χαρακτηριστικών χωρίς να πατήσει το κουμπί που γράφει "Enter", false
     * αν δεν πατήσει το κουμπί "Enter"
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
