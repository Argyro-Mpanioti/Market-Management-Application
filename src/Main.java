import java.io.*;
import java.util.ArrayList;

/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
public class Main {
    public static void main(String[] args) throws IOException{

        // ADD YOUR CODE HERE
        ArrayList<String []> cat0_subcat=new ArrayList<>();
        String line;
        String[] category_subcategories;

        try(BufferedReader in = new BufferedReader(new FileReader("categories_subcategories.txt")))
            {
                while((line=in.readLine())!=null)
                {
                    category_subcategories=line.split("[(\\@\\)]");
                    category_subcategories[0]=category_subcategories[0].substring(0, category_subcategories[0].length()-1);
                    cat0_subcat.add(category_subcategories);
                }
            }


       ArrayList<Manager> managers=new ArrayList<>();
       managers=initializationManagers("managers_details.txt");

       ArrayList<Client> clients=new ArrayList<>();
       clients=initializationClients("clients_details.txt");

       ArrayList<User> users=new ArrayList<>();

       for(int i=0; i<managers.size(); i++)
       {
           users.add(managers.get(i));
       }

       for(int i=0; i<clients.size(); i++)
       {
           users.add(clients.get(i));
       }

       ArrayList<Product> products=initializationProducts("products.txt");


        String username;
        String password;
        read(username, password);

        for (User user:users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){

                if(user instanceof Manager){
                    String action;
                    read(action);
                    if (action.equals("submit"))
                    {
                        Manager.submit(cat0_subcat,products);
                    }

                    else if(action.equals("edit"))
                    {
                        Manager.edit(products);

                    }

                    else if(action.equals("search"))
                    {
                        User.search(products,cat0_subcat);

                    }

                    else if (action.equals("show statistics"))
                    {
                        Manager.showStatistics(products);
                    }
                    else {
                        show("Σφάλμα");
                    }

                }
                //Αλλιώς είναι πελάτης
                else
                {
                    if (action.equals("search"))
                    {
                        User.search(products,cat0_subcat);

                    }
                    else if (action.equals("add product in basket"))
                    {
                        Client.addProductInBasket(products);
                    }

                    else if (action.equals("update basket"))
                    {
                        Client.updateBasket(products);
                    }

                    else if(action.equals("complete order")){
                        Client.completeClientOrder(products);
                    }


                    else if(action.equals("access history")){
                        Client.accessHistory();
                    }

                    else{
                        show("Σφάλμα");
                    }


                }
            }
        }




    }


    public static ArrayList<Manager> initializationManagers(String filename) throws IOException{
        ArrayList<Manager> managerList=new ArrayList<>();

        String username="";
        String password="";

        String line;
        String[] arrayLine;

        Manager manager;

        try(BufferedReader in = new BufferedReader(new FileReader(filename)))
        {
              line=in.readLine();

            arrayLine=line.split("[:\\s\\,]");
            for(int i=1; i<arrayLine.length; i++){
                if(arrayLine[i-1].equals("Username")){
                    username=arrayLine[i];
                }
                else if(arrayLine[i-1].equals("Password")){
                    password=arrayLine[i];
                }

            }

            manager=new Manager(username, password);
            managerList.add(manager);
        }
        return managerList;

    }

    public static ArrayList<Client> initializationClients(String filename) throws IOException{
        ArrayList<Client> clientList=new ArrayList<>();

        String username="";
        String password="";

        String line;
        String[] arrayLine;

        Client client;

        try(BufferedReader in = new BufferedReader(new FileReader(filename)))
        {
              line=in.readLine();

            arrayLine=line.split("[:\\s\\,]");
            for(int i=1; i<arrayLine.length; i++){
                if(arrayLine[i-1].equals("Username")){
                    username=arrayLine[i];
                }
                else if(arrayLine[i-1].equals("Password")){
                    password=arrayLine[i];
                }

            }

            client=new Client("firstName", "lastName", username, password);
            clientList.add(client);
        }
        return clientList;

    }

    public static ArrayList<Product> initializationProducts(String filename) throws IOException{
        ArrayList<Product> productList = new ArrayList<>();

        String title;
        String description;
        String subCategory;
        String priceString;
        double price;
        String piecesString;
        int pieces;

        String line;

        String[] arrayLine;

        Product p;

        try(BufferedReader in = new BufferedReader(new FileReader(filename)))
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
            subCategory=arrayLine[1].substring(1);

            line=in.readLine();
            arrayLine=line.split("[:\\€]");
            priceString=arrayLine[1].substring(1);
            priceString=priceString.replace(',', '.');
            price=Double.parseDouble(priceString);

            line=in.readLine();
            arrayLine=line.split("[:\\s]");
            piecesString=arrayLine[2];
            if(piecesString.contains("kg"))
            {
                piecesString=piecesString.substring(0, piecesString.length()-2);

            }
            pieces=Integer.parseInt(piecesString);

            p=new Product(title, description, subCategory, price, pieces);
            productList.add(p);

            in.readLine();



        }
        return productList;




    }

    public static String getCategory(String subcategory, ArrayList<String[]> cat0_subcat){
        String productCategory="";
        for(int i=0; i<cat0_subcat.size(); i++){
            for(int k=1; k<cat0_subcat.get(i).length; k++){
                if(cat0_subcat.get(i)[k].equals(subcategory)){
                    productCategory=cat0_subcat.get(i)[0];
                }
            }
        }
        return productCategory;
    }
}
