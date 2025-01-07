package api;

import java.io.*;
import java.util.ArrayList;

/**
 * Η κλάση SignUp χρησιμοποιείται για την εγγραφή νέων πελατών στην εφαρμογή
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class SignUp
{
    /**
     * Η μέθοδος SignUpClient δημιουργεί έναν νέο πελάτη με βάση τις παραμέτρους που δέχεται και ενημερώνει τα κατάλληλα αρχεία για να αποθηκευτούν
     * το όνομα, το επίθετο, το username και το password του νέου πελάτη.
     *
     * @param firstName το όνομα του πελάτη
     * @param lastName το επίθετο του πελάτη
     * @param username το username του πελάτη
     * @param password ο κωδικός του πελάτη
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου client_details.txt
     */
    public static void SignUpClient(String firstName, String lastName, String username, String password) throws IOException
    {
        //Δημιουργούμε έναν νέο πελάτη με τα στοιχεία που δίνονται ως παράμετροι
        Client newClient=new Client(firstName,lastName,username,password);


        //Γράφουμε στο αρχείο client_details.txt το username και το password του χρήστη
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("src/resources/client_details.txt",true)))){
            out.write(newClient.toString());
        }

        //Δημιουργούμε ένα νέο αρχείο με τίτλο username_details.txt με username να είναι το συγκεκριμένο username του κάθε πελάτη
        //στο οποίο γράφουμε το όνομα και το επίθετό του για να τα έχουμε αποθηκευμένα σε περίπτωση που τα χρειαστούμε σε κάποια
        //επέκταση της εφαρμογής
        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/"+username+"_details.txt",true)))
        {
            out.writeObject(firstName);
            out.writeObject(lastName);
        }
    }

    /**
     * Η μέθοδος usernameExists δέχεται ένα String και επιστρέφει αν υπάρχει χρήστης με αυτό το String ως username
     *
     * @param username Το String που ελέγχουμε αν υπάρχει ως username κάποιου χρήστη
     * @return true αν υπάρχει χρήστης με αυτό το username, false αν δεν υπάρχει χρήστης με αυτό το username
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων manager_details.txt και client_details.txt
     */
    public static boolean usernameExists(String username) throws IOException
    {
        //Αρχικοποιούμε την ArrayList με τους χρήστες με βάση τα αρχεία manager_details.txt και client_details.txt
        ArrayList<User> users=InitializationsAndUpdates.initializationUsers();

        //Για κάθε χρήστη της ArrayList users
        for (User user:users)
        {
            //Γίνεται έλεγχος αν το username του είναι ίδιο με το username που δίνεται
            if (user.getUsername().equals(username))
            {
                //Αν ναι τότε επιστρέφεται η τιμή true
                return true;
            }
        }
        //Αφού κανένας από τους χρήστες δεν έχει ίδιο username με το username που δίνεται ως παράμετρος, επιστρέφεται η τιμή false
        return false;
    }
}
