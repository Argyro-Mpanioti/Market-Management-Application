import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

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


        ArrayList<Manager> managers=new ArrayList<>();
        managers=Manager.initializationManagers();

        ArrayList<Client> clients=new ArrayList<>();
        clients=Client.initializationClients();

        ArrayList<User> users=new ArrayList<>();

        for(int i=0;i<managers.size();i++)
        {
            users.add(managers.get(i));
        }
        for(int i=0;i<clients.size();i++)
        {
            users.add(clients.get(i));
        }

        ArrayList<Product> products=initializationProducts("products.txt");

        UsernamePasswordFrame upf=new UsernamePasswordFrame(users,products,cat0_subcat);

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
        int pieces;

        String line;

        String[] arrayLine;

        Product p;

        try (BufferedReader in = new BufferedReader(new FileReader(filename)))
        {
            line=in.readLine();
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
            pieces=Integer.parseInt(piecesString);

            p=new Product(title,description,subcategory,price,pieces);
            productList.add(p);

            in.readLine();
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


    public static void ManagerClientMenuActions(ArrayList<User> users, String username, String password, ArrayList<Product> products, ArrayList<String[]> cat0_subcat) throws IOException
    {
        String action;

        boolean existsInSystem=false;
        for(User user:users)
        {
            if(user.getUsername().equals(username) && user.getPassword().equals(password))
            {
                existsInSystem=true;

                //Αν ο χρήστης είναι διαχειριστής
                if(user instanceof Manager)
                {
                    ArrayList<String> actions=new ArrayList<>();
                    actions.add("submit");
                    actions.add("edit");
                    actions.add("search");
                    actions.add("show statistics");


                    UserMenu userMenu =new UserMenu("manager",actions,products,cat0_subcat,user);
                    action=userMenu.getAction();


                    if(action.equals("submit"))
                    {
                        products=((Manager)user).submit(cat0_subcat,products);
                    }
                    else if(action.equals("edit"))
                    {
                        products=((Manager)user).edit(cat0_subcat,products);
                    }
                    else if(action.equals("search"))
                    {
                        user.search(cat0_subcat,products);
                    }
                    else if(action.equals("show statistics"))
                    {
                        ((Manager)user).showStatistics(products);
                    }
                }
                //Αλλιώς, είναι πελάτης
                else
                {
                    ArrayList<String> actions=new ArrayList<>();
                    actions.add("search");
                    actions.add("add product in basket");
                    actions.add("update basket");
                    actions.add("complete order");
                    actions.add("access history");

                    UserMenu userMenu =new UserMenu("client",actions,products,cat0_subcat,user);
                    action=userMenu.getAction();

                    if(action.equals("search"))
                    {
                        user.search(cat0_subcat,products);
                    }
                    else if(action.equals("add product in basket"))
                    {
                        ((Client)user).addProductInBasket(products);
                    }
                    else if(action.equals("update basket"))
                    {
                        ((Client)user).updateBasket(products);
                    }
                    else if(action.equals("complete order"))
                    {
                        products=((Client)user).completeOrder(products);
                    }
                    else if(action.equals("access history"))
                    {
                        Client client=(Client)user;
                        for(ClientOrder clientOrder:client.getHistory())
                        {
                            WriteText writeText=new WriteText("Η ημερομηνία της ολοκλήρωσης της παραγγελίας είναι: "+clientOrder.getDate());

                            for(ProductOrder productOrder:clientOrder.getClientOrderList())
                            {
                                productOrder.getProduct().show();
                                String kgOrPieces;
                                if(productOrder.getProduct().getSubcategory().equals("Φρούτα") || productOrder.getProduct().getSubcategory().equals("Λαχανικά"))
                                {
                                    kgOrPieces="kg";
                                }
                                else
                                {
                                    kgOrPieces=" τεμάχια";
                                }
                                writeText=new WriteText("Παραγγείλατε τόσα : "+productOrder.getPieces()+kgOrPieces);
                            }
                        }
                    }
                }
            }
        }

        if(existsInSystem==false)
        {
            WriteText writeText=new WriteText("Δεν υπάρχει χρήστης με αυτό το username και αυτόν τον κωδικό");
        }
    }

    public static void performAction(String role,String action,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user) throws IOException {
        if(role.equals("manager"))
        {
            if(action.equals("submit"))
            {
                products=((Manager)user).submit(cat0_subcat,products);
            }
            else if(action.equals("edit"))
            {
                products=((Manager)user).edit(cat0_subcat,products);
            }
            else if(action.equals("search"))
            {
                user.search(cat0_subcat,products);
            }
            else if(action.equals("show statistics"))
            {
                ((Manager)user).showStatistics(products);
            }
        }
        else
        {
            if(action.equals("search"))
            {
                user.search(cat0_subcat,products);
            }
            else if(action.equals("add product in basket"))
            {
                ((Client)user).addProductInBasket(products);
            }
            else if(action.equals("update basket"))
            {
                ((Client)user).updateBasket(products);
            }
            else if(action.equals("complete order"))
            {
                products=((Client)user).completeOrder(products);
            }
            else if(action.equals("access history"))
            {
                Client client=(Client)user;
                for(ClientOrder clientOrder:client.getHistory())
                {
                    WriteText writeText=new WriteText("Η ημερομηνία της ολοκλήρωσης της παραγγελίας είναι: "+clientOrder.getDate());

                    for(ProductOrder productOrder:clientOrder.getClientOrderList())
                    {
                        productOrder.getProduct().show();
                        String kgOrPieces;
                        if(productOrder.getProduct().getSubcategory().equals("Φρούτα") || productOrder.getProduct().getSubcategory().equals("Λαχανικά"))
                        {
                            kgOrPieces="kg";
                        }
                        else
                        {
                            kgOrPieces=" τεμάχια";
                        }
                        writeText=new WriteText("Παραγγείλατε τόσα : "+productOrder.getPieces()+kgOrPieces);
                    }
                }
            }
        }
    }

}
