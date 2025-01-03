import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
public class Main  {
    public static void main (String[] args) throws IOException {

        // ADD YOUR CODE HERE

        ArrayList<String []> cat0_subcat=new ArrayList<>();
        String line;

        String[] category_subcategories;

        try(BufferedReader in=new BufferedReader(new FileReader("categories_subcategories.txt")))
        {
            while((line=in.readLine())!=null)
            {
                category_subcategories=line.split("[(\\@\\)]");
                category_subcategories[0]=category_subcategories[0].substring(0,category_subcategories[0].length()-1);
                cat0_subcat.add(category_subcategories);
            }
        }


        ArrayList<Product> products=initializationProducts("products.txt");

        InitializationUsers initializationUsers=new InitializationUsers();
        ArrayList<User> users=initializationUsers.getUsers();

        new LogInOrSignUpMenu(users,products,cat0_subcat);

    }


    public static ArrayList<Product> initializationProducts(String filename) throws IOException
    {
        ArrayList<Product> productList=new ArrayList<>();

        String title;
        String description;
        String subcategory;
        String priceString;
        double price;
        String piecesString;
        double pieces;

        String line;

        String[] arrayLine;

        Product p;



        try (BufferedReader in = new BufferedReader(new FileReader(filename)))
        {
            while((line=in.readLine())!=null)
            {
                arrayLine=line.split("[:]");
                title=arrayLine[1].substring(1);

                line=in.readLine();
                arrayLine=line.split("[:]");
                description=arrayLine[1].substring(1);

                in.readLine();

                line=in.readLine();
                arrayLine=line.split("[:]");
                subcategory=arrayLine[1].substring(1);

                line=in.readLine();
                arrayLine=line.split("[:\\€]");
                priceString=arrayLine[1].substring(1);
                priceString=priceString.replace(',','.');
                price=Double.parseDouble(priceString);

                line=in.readLine();
                arrayLine=line.split("[:\\s]");
                piecesString=arrayLine[2];
                if(piecesString.contains("kg"))
                {
                    piecesString=piecesString.substring(0,piecesString.length()-2);
                }
                pieces=Double.parseDouble(piecesString);

                p=new Product(title,description,subcategory,price,pieces);
                productList.add(p);

                in.readLine();
            }
        }
        return productList;
    }

    public static String getCategory(String subcategory,ArrayList<String[]> cat0_subcat)
    {
        String productCategory="";
        for (int i = 0; i < cat0_subcat.size(); i++) {
            for (int k = 1; k < cat0_subcat.get(i).length; k++) {
                if (cat0_subcat.get(i)[k].equals(subcategory)) {
                    productCategory = cat0_subcat.get(i)[0];
                }
            }
        }
        return productCategory;
    }



}
