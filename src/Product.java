import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

public class Product implements Serializable {
    private String title;
    private String description;
    private String subcategory;
    private double price;
    private double pieces;

    private int orderCounter;

    public Product(String title, String description,String subcategory, double price, double pieces)
    {
        this.title=title;
        this.description=description;
        this.subcategory=subcategory;
        this.price=price;
        this.pieces=pieces;
        orderCounter=0;
    }

    public Product() {

    }


    public double getPrice() {
        return price;
    }

    public double getPieces() {
        return pieces;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }
    public int getOrderCounter() {
        return orderCounter;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }


    public void setPieces(double pieces) {
        this.pieces = pieces;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void change(String title, String description, String subcategory, double price, double pieces)
    {
        this.title=title;
        this.description=description;
        this.subcategory=subcategory;
        this.price=price;
        this.pieces=pieces;
    }

    public JPanel show(ArrayList<String[]> cat0_subcat)
    {
        JPanel panelProduct=new JPanel();

        Border border= BorderFactory.createBevelBorder(BevelBorder.RAISED);
        panelProduct.setBorder(border);

        panelProduct.setSize(500,500);
        panelProduct.setLayout(new GridLayout(6,1));

        panelProduct.add(new JLabel("Τίτλος: "+title));
        panelProduct.add(new JLabel("Περιγραφή: "+description));
        panelProduct.add(new JLabel("Κατηγορία: "+Main.getCategory(subcategory,cat0_subcat)));
        panelProduct.add(new JLabel("Υποκατηγορία: "+subcategory));
        panelProduct.add(new JLabel("Τιμή: "+price+"€"));

        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            panelProduct.add(new JLabel("Ποσότητα: "+pieces+" κιλά"));
        }
        else
        {
            panelProduct.add(new JLabel("Ποσότητα: "+(int)pieces+" κομμάτια"));
        }



        panelProduct.setVisible(true);
        return panelProduct;
    }

    public JPanel show(double piecesOrdered)
    {
        JPanel panelProduct=new JPanel();

        Border border= BorderFactory.createBevelBorder(BevelBorder.RAISED);
        panelProduct.setBorder(border);

        panelProduct.setSize(500,500);

        panelProduct.setLayout(new BoxLayout(panelProduct,BoxLayout.Y_AXIS));

        panelProduct.add(new JLabel("Όνομα: "+title),BorderLayout.PAGE_START);


        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            panelProduct.add(new JLabel("Ποσότητα: "+piecesOrdered+" κιλά"),BorderLayout.CENTER);
        }
        else
        {
            panelProduct.add(new JLabel("Ποσότητα: "+(int)piecesOrdered+" κομμάτια"),BorderLayout.CENTER);
        }


        double totalPrice=price*piecesOrdered;
        panelProduct.add(new JLabel("Συνολικό Κόστος: "+totalPrice+"€"),BorderLayout.PAGE_END);

        panelProduct.setVisible(true);
        return panelProduct;
    }


    public void increaseOrderCounter()
    {
        orderCounter++;
    }


    public String toString(ArrayList<String[]> cat0_subcat)
    {
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.append("Τίτλος: "+title+"\n");
        stringBuilder.append("Περιγραφή: "+description+"\n");
        stringBuilder.append("Κατηγορία: "+Main.getCategory(subcategory,cat0_subcat)+"\n");
        stringBuilder.append("Υποκατηγορία: "+subcategory+"\n");
        stringBuilder.append("Τιμή: "+price+"€"+"\n");
        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            stringBuilder.append("Ποσότητα: "+pieces+" κιλά\n");
        }
        else
        {
            stringBuilder.append("Ποσότητα: "+pieces+" τεμάχια\n");
        }
        return String.valueOf(stringBuilder);
    }
}
