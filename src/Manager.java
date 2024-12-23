import java.io.*;
import java.util.ArrayList;

public class Manager extends User{

    public Manager(String username, String password){
        super(username, password);
    }

    public static void submit(ArrayList<String []> cat0_subcat,ArrayList<Product> products) throws IOException {
        String title;
        String description;
        String category="";
        String subCategory;
        double price;
        String priceString;
        int pieces;
        read(title, description, subCategory, price, pieces);

        for(int i=0; i<cat0_subcat.size(); i++)
        {
            for(int j=1; j<cat0_subcat.get(i).length; j++)
            {
                if (cat0_subcat.get(i)[j].equals(subCategory))
                {
                    category=cat0_subcat.get(i)[0];

                }
            }
        }

        boolean productExists=false;
        for(int i=0; i< products.size(); i++)
        {
            if(title.equals(products.get(i).getTitle()))
            {
                productExists=true;
            }
        }

        if(productExists==false)
        {
            Product newProduct = new Product(title, description, subCategory, price, pieces);
            products.add(newProduct);
            try(BufferedWriter out =new BufferedWriter(new FileWriter("products.txt", true)))
            {
                out.write("Τίτλος: "+title+"\n");
                out.write("Περιγραφή: "+description+"\n");
                out.write("Κατηγορία: "+category+"\n");
                out.write("Υποκατηγορία: "+subCategory+"\n");
                priceString=price+"";
                priceString=priceString.replace('.', ',');
                out.write("Τιμή: "+priceString+"€\n");

            }
        }

        else
        {
            write("Αυτό το προϊόν υπάρχει ήδη. Μπορείς αν θέλεις να το επεξεργαστείς.");
        }
    }

    public static void edit(ArrayList<Product> products) throws FileNotFoundException {
        String oldTitle, newTitle;
        String oldDescription, newDescription;
        String oldSubCategory, newSubCategory;
        double oldPrice, newPrice;
        int oldPieces, newPieces;
        read(oldTitle, oldDescription, oldSubCategory, oldPrice, oldPieces);
        Product oldProduct = new Product(oldTitle, oldDescription, oldSubCategory, oldPrice, oldPieces);

        boolean productExists=false;
        for(int i=0; i< products.size(); i++)
        {
            if(oldTitle.equals(products.get(i).getTitle()))
            {
                productExists=true;
            }
        }

        String title;
        String description;
        String category;
        String subcategory;
        double price;
        String priceString;
        int pieces;
        String piecesString;

        if(productExists==true) {
            for (Product product : products) {
                if (oldTitle.equals(product.getTitle())) {
                    product.change(newTitle, newDescription, newSubCategory, newPrice, newPieces);


                }
            }

            try (BufferedReader in = new BufferedReader(new FileReader("products.txt"));
                 BufferedWriter out = new BufferedWriter(new FileWriter("products.txt"))) {
                String line2;
                while ((line2 = in.readLine()) != null) {
                    if (line2.startsWith("Τίτλος:")) {
                        title = line2.substring(8);
                        if (title.equals(oldTitle)) {
                            line2 = in.readLine();
                            description = line2.substring(11);
                            line2 = in.readLine();
                            category = line2.substring(11);
                            line2 = in.readLine();
                            subcategory = line2.substring(14);
                            line2 = in.readLine();
                            priceString = line2.substring(6);
                            priceString = priceString.replace(',', '.');
                            price = Double.parseDouble(priceString);
                            line2 = in.readLine();
                            piecesString = line2.substring(10);
                            pieces = Integer.parseInt(piecesString);

                            if (description.equals(oldDescription) && subcategory.equals(oldSubCategory) && price == oldPrice && pieces == oldPieces) {
                                out.write("Τίτλος: " + newTitle + "\n");
                                out.write("Περιγραφή: " + newDescription + "\n");
                                out.write("Κατηγορία: " + category + "\n");
                                out.write("Υποκατηγορία: " + newSubCategory + "\n");
                                out.write("Τιμή: " + newPrice + "€\n");
                                out.write("Ποσότητα: " + newPieces + "\n");
                                if (subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά")) {
                                    out.write("kg\n");
                                } else {
                                    out.write(" τεμάχια\n");
                                }
                                out.write("\n");
                            } else {
                                out.write("Τίτλος: " + title + "\n");
                                out.write("Περιγραφή: " + description + "\n");
                                out.write("Κατηγορία: " + category + "\n");
                                out.write("Υποκατηγορία: " + subcategory + "\n");
                                out.write("Τιμή: " + priceString + "€\n");
                                out.write("Ποσότητα: " + piecesString + "\n");
                            }

                        }

                    } else {
                        out.write(in.readLine());

                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else
        {
            write("Το προϊόν δεν υπάρχει.");
        }

    }

    public static void showStatistics(ArrayList<Product> products)
    {
        write("Τα προϊόντα που έχουν εξαντληθεί είναι: ");
        for (Product product: products){
            if(product.getPieces()==0){
                product.show();
            }
        }
        int maxOrderCounter=0;
        for(Product product: products){
            if(product.getOrderCounter()>maxOrderCounter){
                maxOrderCounter=product.getOrderCounter();

            }
        }



        write("Τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες είναι: ");
        for(Product product: products){
            if(product.getOrderCounter()==maxOrderCounter){
                product.show();
            }
        }
    }

}

