package api;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.util.ArrayList;

import static org.junit.Assert.*;

/**
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 */
public class SignUpTest
{
    @Before
    public void SetUp() throws IOException
    {
        //Αντιγράφω το αρχείο client_details.txt στο αρχείο client_details2.txt
        String line;

        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/client_details.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/client_details2.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

        //Αδειάζω τo αρχείo client_details.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/client_details.txt")))
        {
            out.flush();
        }

    }

    @Test
    public void testSignUpClient() throws IOException
    {
        //Ένα ArrayList με τους πελάτες που περιμένουμε έχουν εγγραφεί
        ArrayList<Client> expectedClients =new ArrayList<>();
        //Ένα ArrayList με τους πελάτες που έχουν εγγραφεί
        ArrayList<Client> actualClients =InitializationsAndUpdates.initializationClients();

        //Στην αρχή πρέπει να μην υπάρχουν πελάτες λόγω του SetUp
        assertEquals(0,actualClients.size());

        //Πέλατης κάνει εγγραφή
        SignUp.SignUpClient("firstName","lastName","username","password");
        //Άρα, ο πελάτης προστίθεται στους  πελάτες που περιμένουμε έχουν εγγραφεί
        expectedClients.add(new Client("firstName","lastName","username","password"));

        //Ενημερώνουμε το ArrayList με τους πελάτες που έχουν εγγραφεί
        actualClients=InitializationsAndUpdates.initializationClients();

        //Ελέγχουμε αν οι πελάτες που περιμένουμε έχουν εγγραφεί είναι ίδιοι με τους πελάτες που έχουν εγγραφεί
        assertEquals(expectedClients,actualClients);


        //Επαναλαμβάνουμε την διαδικασία για έναν δεύτερο πελάτη

        SignUp.SignUpClient("clientFirstName2","clientLastName2","clientUsername","clientPassword");
        expectedClients.add(new Client("clientFirstName2","clientLastName2","clientUsername","clientPassword"));
        actualClients=InitializationsAndUpdates.initializationClients();

        assertEquals(expectedClients,actualClients);


        //Επαναλαμβάνουμε την διαδικασία για έναν τρίτο πελάτη

        SignUp.SignUpClient("firstName3","lastName3","username3","password3");
        expectedClients.add(new Client("firstName3","lastName3","username3","password3"));
        actualClients=InitializationsAndUpdates.initializationClients();

        assertEquals(expectedClients,actualClients);
    }

    @Test
    public void testUsernameExists() throws IOException
    {
        SignUp.SignUpClient("firstName1","lastName1","username1","password1");
        SignUp.SignUpClient("firstName2","lastName2","username2","password2");
        SignUp.SignUpClient("firstName3","lastName3","username3","password3");
        SignUp.SignUpClient("firstName4","lastName4","username4","password4");

        assertTrue(SignUp.usernameExists("username1"));
        assertTrue(SignUp.usernameExists("username2"));
        assertTrue(SignUp.usernameExists("username3"));
        assertTrue(SignUp.usernameExists("username4"));
        assertFalse(SignUp.usernameExists("username5"));
        assertFalse(SignUp.usernameExists("username"));
    }

    @After
    public void tearDown() throws IOException
    {
        //Αντιγράφω το αρχείο client_details2.txt στο αρχείο client_details.txt
        String line;


        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/client_details2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/client_details.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

        //Αδειάζω τo αρχείo username.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username_details.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username1.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username1_details.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username2.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username2_details.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username3.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username3_details.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username4.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username4_details.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo clientUsername_details.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/clientUsername_details.txt")))
        {
            out.flush();
        }

    }

}