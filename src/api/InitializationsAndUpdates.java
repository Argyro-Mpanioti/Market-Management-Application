package api;

import java.io.*;
import java.util.ArrayList;

/**
 * Η κλάση InitializationAndUpdates φροντίζει τις αρχικοποιήσεις των ArrayList που περιέχουν τους χρήστες της εφαρμογής, πελάτες και διαχειριστές,
 * είτε ξεχωριστά είτε σε κοινό ArrayList. Η κλάση επίσης έχει μεθόδους για την αρχικοποίηση ArrayList με τα προϊόντα του καταστήματος και τις
 * κατηγορίες και τις υποκατηγορίες των προϊόντων. Επίσης η κλάση περιέχει μία μέθοδο για την ενημέρωση του αρχείου που περιέχει τα προϊόντα του
 * καταστήματος
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *  @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class InitializationsAndUpdates
{


    /**
     * Επιστρέφει ένα ArrayList που περιέχει τους χρήστες του καταστήματος
     *
     * @return Το ArrayList που περιέχει τους χρήστες του καταστήματος
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων manager_details.txt και client_details.txt
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public static ArrayList<User> initializationUsers() throws IOException
    {
        //Έχουμε μία ArrayList με τους διαχειριστές του καταστήματος
        ArrayList<Manager> managers;
        managers=initializationManagers();

        //Έχουμε μία ArrayList με τους πελάτες του καταστήματος
        ArrayList<Client> clients;
        clients=initializationClients();

        //Το ArrayList στο οποίο θα τοποθετήσουμε τους χρήστες του καταστήματος
        ArrayList<User> users;
        users=new ArrayList<>();

        //Προσθέτουμε κάθε διαχειριστή του καταστήματος στο ArrayList με τους χρήστες του καταστήματος
        for(Manager manager:managers)
        {
            users.add(manager);
        }
        //Προσθέτουμε κάθε πελάτη του καταστήματος στο ArrayList με τους χρήστες του καταστήματος
        for (Client client:clients)
        {
            users.add(client);
        }

        //Επιστρέφουμε το ArrayList με τους χρήστες του καταστήματος
        return users;
    }


    /**
     * Επιστρέφει ένα ArrayList που περιέχει τους διαχειριστές των οποίων διάβασε στο αρχείο manager_details.txt
     *
     * @return Το ArrayList που περιέχει τους διαχειριστές των οποίων διάβασε στο αρχείο manager_details.txt
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου manager_details.txt
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public static ArrayList<Manager> initializationManagers() throws IOException
    {
        //Το ArrayList στο οποίο προσθέτουμε τους διαχειριστές που διαβάζουμε από το manager_details.txt
        ArrayList<Manager> managers = new ArrayList<>();

        //Αυτές οι αρχικοποιήσεις γίνονται για να μην μας βγάζει error ο compiler αφού δεν αναγνωρίζει ότι πάντα γίνεται αρχικοποίηση των τιμών
        //πριν κληθεί ο κατασκευαστής της Manager
        String username;
        String password;

        String line;

        String[] arrayLine;

        Manager manager;

        //Ανοίγουμε το αρχείο manager_details.txt
        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/manager_details.txt")))
        {
            //Αποθηκεύουμε κάθε γραμμή που διαβάζουμε στο String line
            while ((line = in.readLine()) != null)
            {
                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":", το κενό και το ","
                arrayLine = line.split("[:\\s\\,]");

                //Το username του διαχειριστή είναι το 3ο στοιχείο του arrayLine
                username=arrayLine[2];
                //Το password του διαχειριστή είναι το 7ο στοιχείο του arrayLine
                password=arrayLine[6];

                //Δημιουργούμε έναν νέο διαχειριστή με αυτά τα στοιχεία
                manager = new Manager(username, password);
                //Προσθέοτυμε αυτόν τον διαχειριστή στο ArrayList mε τους διαχειριστές του καταστήματος
                managers.add(manager);
            }
        }

        //Επιστρέφουμε το ArrayList mε τους διαχειριστές του καταστήματος
        return managers;
    }




/**
 * Αρχικοποιεί τη λίστα των πελατών διαβάζοντας τα δεδομένα από τα αρχεία.
 * Διαβάζει το αρχείο "client_details.txt" για να εξάγει τα στοιχεία των πελατών,
 * φορτώνει το ιστορικό παραγγελιών και τα προσωπικά δεδομένα τους από τα αντίστοιχα αρχεία
 * και τα αποθηκεύει σε μία λίστα Client.
 *
 * @return μια λίστα με όλα τα αντικείμενα Client
 * @throws IOException αν προκύψει πρόβλημα κατά την ανάγνωση των αρχείων
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
    public static ArrayList<Client> initializationClients() throws IOException {
        ArrayList<Client> clientList = new ArrayList<>();

        String username = "";
        String password = "";
        String firstName;
        String lastName;

        String line;

        String[] arrayLine;

        Client client;


        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/client_details.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                arrayLine = line.split("[:\\s\\,]");
                for (int i = 2; i < arrayLine.length; i++) {
                    if (arrayLine[i - 2].equals("Username")) {
                        username = arrayLine[i];
                    } else if (arrayLine[i - 2].equals("password")) {
                        password = arrayLine[i];
                    }
                }
                client=new Client("firstName", "lastName", username, password);

                ArrayList<ClientOrder> history;

                try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/resources/"+username+".txt")))
                {
                    Object object;
                    object=objectInputStream.readObject();
                    history=(ArrayList<ClientOrder>)object;
                    client.setHistory(history);
                }
                catch (ClassNotFoundException e)
                {
                    throw new RuntimeException(e);
                }
                catch (EOFException e)
                {
                    history=new ArrayList<>();
                    client.setHistory(history);
                }
                catch(FileNotFoundException e)
                {

                }


                try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("src/resources/"+username+"_details.txt")))
                {
                    firstName=(String) objectInputStream.readObject();
                    lastName=(String) objectInputStream.readObject();
                    client.setFirstName(firstName);
                    client.setLastName(lastName);
                }
                catch (ClassNotFoundException e)
                {
                    throw new RuntimeException(e);
                }
                catch (FileNotFoundException | EOFException e)
                {
                }

                clientList.add(client);
            }
        }

        return clientList;
    }


    /**
     * Διαβάζει το αρχείο categories_subcategories.txt που περιέχει τις κατηγορίες και τις υποκατηγορίες που μπορεί να έχει ένα προϊόν και
     * επιστρέφει ένα ArrayList από πίνακες String. Κάθε πίνακας αυτού του ArrayList περιέχει στην πρώτη θέση μία κατηγορία και στις επόμενες τις
     * υποκατηγορίες της.
     *
     * @return Ένα ArrayList από πίνακες String. Κάθε πίνακας του ArrayList περιέχει στην πρώτη θέση μία κατηγορία και στις
     *         επόμενες τις υποκατηγορίες της.
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public static ArrayList<String []> initialization_cat0_subcat() throws IOException
    {
        //Το ArrayList με τους πίνακες που περιέχουν στην πρώτη θέση μία κατηγορία και στις επόμενες τις υποκατηγορίες της.
        ArrayList<String []> cat0_subcat=new ArrayList<>();
        String line;

        //Πίνακας στον οποίο αποθηκεύουμε από την κάθε γραμμή την κατηγροία και τις υποκατηγορίες της
        String[] category_subcategories;

        //Ανοίγουμε το αρχείο categories_subcategories.txt
        try(BufferedReader in=new BufferedReader(new FileReader("categories_subcategories.txt")))
        {
            //Αποθηκεύουμε την κάθε γραμμή του categories_subcategories.txt στο line
            while((line=in.readLine())!=null)
            {
                //Αποθηκεύουμε στον πίνακα category_subcategories όλα τα στοιχεία της γραμμής στον πίνακα category_subcategories χωρίζοντάς τα με βάση
                //τις παρενθέσεις και τα @
                category_subcategories=line.split("[(@)]");
                //Το πρώτο στοιχείο έχει ένα κενό στο τέλος οπότε το αφαιρούμε
                category_subcategories[0]=category_subcategories[0].substring(0,category_subcategories[0].length()-1);
                //Προσθέτουμε στο ArrayList τον πίνακα category_subcategories
                cat0_subcat.add(category_subcategories);
            }
        }

        //Επιστρέφουμε το ArrayList με τους πίνακες που περιέχουν στην πρώτη θέση μία κατηγορία και στις επόμενες τις υποκατηγορίες της.
        return cat0_subcat;
    }


    /**
     * Διαβάζει το αρχείο products.txt που περιέχει τα προϊόντα του καταστήματος και επιστρέφει μία ArrayList που περιέχει αυτά τα προϊόντα
     *
     * @return Το ArrayList με τα προϊόντα του καταστήματος
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     */
    public static ArrayList<Product> initializationProducts() throws IOException
    {
        //Το ArrayList στο οποίο τοποθετούμε τα προϊόντα του καταστήματος
        ArrayList<Product> products =new ArrayList<>();

        //Τα στοιχεία κάθε προϊόντος
        String title;
        String description;
        String subcategory;
        String priceString;
        double price;
        String quantityString;
        double quantity;

        String line;

        String[] arrayLine;

        Product product;


        //Ανοίγουμε το αρχείο products.txt
        try (BufferedReader in = new BufferedReader(new FileReader("products.txt")))
        {
            //Η μία επανάληψη της παρακάτω while διαβάζει και αποθηκεύει ένα προϊόν

            //Διαβάζουμε σε κάθε επανάληψη μία γραμμή του products.txt και την αποθηκεύουμε στο String line
            while((line=in.readLine())!=null)
            {
                //Στην 1η γραμμή υπάρχει ο τίτλος

                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":"
                arrayLine=line.split(":");
                //Ο τίτλος είναι το 2ο στοιχείο του πίνακα
                title=arrayLine[1].substring(1);

                //Στην 2η γραμμή υπάρχει η περιγραφή

                //Διαβάζουμε το περιεχόμενο της επόμενης γραμμής
                line=in.readLine();
                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":"
                arrayLine=line.split(":");
                //Η περιγραφή είναι το 2ο στοιχείο του πίνακα
                description=arrayLine[1].substring(1);

                //Αγνοούμε την επόμενη γραμμή γιατί αυτή περιέχει την κατηγορία του προϊόντος την οποία δεν χρειαζόμαστε για να το δημιουργήσουμε
                in.readLine();

                //Στην 4η γραμμή υπάρχει η υποκατηγορία

                //Διαβάζουμε το περιεχόμενο της επόμενης γραμμής
                line=in.readLine();
                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":"
                arrayLine=line.split(":");
                //Η περιγραφή είναι το 2ο στοιχείο του πίνακα
                subcategory=arrayLine[1].substring(1);

                //Στην 5η γραμμή υπάρχει η τιμή

                //Διαβάζουμε το περιεχόμενο της επόμενης γραμμής
                line=in.readLine();
                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":" και το "€"
                arrayLine=line.split("[:€]");
                //Η τιμή είναι το 2ο στοιχείο του πίνακα
                priceString=arrayLine[1].substring(1);
                //Αντικαθιστούμε το κόμμα της τιμής με την τελεία έτσι ώστε να μπορούμε να την μετατρέψουμε σε μεταβλητή τύπου double
                priceString=priceString.replace(',','.');
                //Μετατρέπουμε το String που διαβάσαμε σε double μεταβλητή
                price=Double.parseDouble(priceString);


                //Στην 6η γραμμή υπάρχει η ποσότητα


                //Διαβάζουμε το περιεχόμενο της επόμενης γραμμής
                line=in.readLine();
                //Αποθηκεύουμε στον πίνακα arrayLine τα περιεχόμενα της γραμμής χωρισμένα από το ":" και το κενό
                arrayLine=line.split("[:\\s]");
                //Η ποσότητα είναι το 3ο στοιχείο του πίνακα
                quantityString =arrayLine[2];

                //Αν η ποσότητα είναι σε κιλά
                if(quantityString.contains("kg"))
                {
                    //Κόβουμε τα κιλά από το String της ποσότητας
                    quantityString = quantityString.substring(0, quantityString.length()-2);
                }

                //Μετατρέπουμε το String σε double μεταβλητή
                quantity =Double.parseDouble(quantityString);

                //Δημιουργούμε ένα νέο προϊόν με παραμέτρους τα στοιχεία που βρήκαμε παραπάνω
                product=new Product(title,description,subcategory,price, quantity);
                //Προσθέτουμε το προϊόν στη λίστα με τα προϊόντα του καταστήματος
                products.add(product);

                //Αγνοούμε την κενή γραμμή που χωρίζει τα προϊόντα
                in.readLine();
            }
        }

        //Επιστρέφουμε το ArrayList με τα προϊόντα που σχηματίστηκε
        return products;
    }



    /**
     * Ενημερώνει το αρχείο products.txt με βάση τo ArrayList με προϊόντα που δίνεται ως παράμετρος
     *
     * @param products Το ArrayList με τα πρϊόντα του καταστήματος, τα οποία θέλουμε να γράψουμε στο αρχείο products.txt
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     */
    public static void updateFileProducts(ArrayList<Product> products) throws IOException
    {
        //Ανοίγει το αρχείο products.txt
        try (BufferedWriter out = new BufferedWriter(new FileWriter("products.txt")))
        {
            //Για κάθε αντικείμενο του ArrayList products το γράφει στο αρχείο products.txt και αφηνει μία κενή γραμμή
            for(Product product:products)
            {
                out.write(product.toString());
                out.write("\n");
            }
        }
    }

}
