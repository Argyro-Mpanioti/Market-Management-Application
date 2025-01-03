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
