package api;

import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;

import java.io.*;
import java.util.ArrayList;

/**
 *  @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class ClientTest extends TestCase {

    @Before
    public void SetUp() throws IOException
    {
        //Αντιγράφω το αρχείο products.txt στο αρχείο products2.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("products.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products2.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }
    }

    Client client;

    // Μέθοδος για να δοκιμαστεί η ολοκλήρωση παραγγελιών πελάτη
    public void testCompleteClientOrder()
    {
        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);

        client.addProductInBasket(product,10);
        client.completeClientOrder();

        // Έλεγχος αν η παραγγελία έχει αποθηκευτεί στο ιστορικό του πελάτη
        assertEquals(1,client.getHistory().size());
        assertEquals(1,client.getHistory().get(0).getProductOrders().size());
        assertEquals(product,client.getHistory().get(0).getProductOrders().get(0).getProduct());

        // Ανάγνωση ιστορικού από το αρχείο
        ArrayList<ClientOrder> history = new ArrayList<>();

        try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/resources/username.txt")))
        {
            Object object;
            object=objectInputStream.readObject();
            history=(ArrayList<ClientOrder>)object;
        } catch (EOFException e)
        {
            history =new ArrayList<>();
        }
        catch(FileNotFoundException e)
        {

        } catch (ClassNotFoundException | IOException e)
        {
            throw new RuntimeException(e);
        }


        // Έλεγχος αν το ιστορικό στο αρχείο είναι σωστό
        assertEquals(1,history.size());
        for(int i = 0; i< history.size(); i++)
        {
            assertEquals(history.get(i).getProductOrders().size(),client.getHistory().get(i).getProductOrders().size());
            for(int j = 0; j< history.get(i).getProductOrders().size(); j++)
            {
                assertEquals(history.get(i).getProductOrders().get(j).getProduct().getTitle(),client.getHistory().get(i).getProductOrders().get(j).getProduct().getTitle());
                assertEquals(history.get(i).getProductOrders().get(j).getQuantity(),client.getHistory().get(i).getProductOrders().get(j).getQuantity());
            }
        }

        // Δεύτερη παραγγελία
        client.addProductInBasket(product,20);
        client.completeClientOrder();

        // Έλεγχος αν υπάρχει δεύτερη παραγγελία στο ιστορικό
        assertEquals(2,client.getHistory().size());
        assertEquals(1,client.getHistory().get(0).getProductOrders().size());
        assertEquals(1,client.getHistory().get(1).getProductOrders().size());
        assertEquals(product,client.getHistory().get(0).getProductOrders().get(0).getProduct());
        assertEquals(product,client.getHistory().get(1).getProductOrders().get(0).getProduct());

        // Επαναλαμβάνεται η ανάγνωση και ο έλεγχος του ιστορικού από το αρχείο
        history = new ArrayList<>();

        try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/resources/username.txt")))
        {
            Object object;
            object=objectInputStream.readObject();
            history=(ArrayList<ClientOrder>)object;
        } catch (EOFException e)
        {
            history =new ArrayList<>();
        }
        catch(FileNotFoundException e)
        {

        } catch (ClassNotFoundException | IOException e)
        {
            throw new RuntimeException(e);
        }



        assertEquals(2, history.size());
        for(int i = 0; i< history.size(); i++)
        {
            assertEquals(history.get(i).getProductOrders().size(),client.getHistory().get(i).getProductOrders().size());
            for(int j = 0; j< history.get(i).getProductOrders().size(); j++)
            {
                assertEquals(history.get(i).getProductOrders().get(j).getProduct().getTitle(),client.getHistory().get(i).getProductOrders().get(j).getProduct().getTitle());
                assertEquals(history.get(i).getProductOrders().get(j).getQuantity(),client.getHistory().get(i).getProductOrders().get(j).getQuantity());
            }
        }

        // Τρίτη παραγγελία με δύο διαφορετικά προϊόντα
        Product product2=new Product("τίτλος2","κατηγορία2","Φρούτα",10,1000);

        client.addProductInBasket(product,5);
        client.addProductInBasket(product2,10);
        client.completeClientOrder();

        // Έλεγχος αν η τρίτη παραγγελία καταχωρήθηκε σωστά
        assertEquals(3,client.getHistory().size());
        assertEquals(1,client.getHistory().get(0).getProductOrders().size());
        assertEquals(1,client.getHistory().get(1).getProductOrders().size());
        assertEquals(2,client.getHistory().get(2).getProductOrders().size());
        assertEquals(product,client.getHistory().get(0).getProductOrders().get(0).getProduct());
        assertEquals(product,client.getHistory().get(1).getProductOrders().get(0).getProduct());
        assertEquals(product,client.getHistory().get(2).getProductOrders().get(0).getProduct());
        assertEquals(product2,client.getHistory().get(2).getProductOrders().get(1).getProduct());

        // Τελική ανάγνωση και έλεγχος ιστορικού από το αρχείο
        history = new ArrayList<>();

        try(ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/resources/username.txt")))
        {
            Object object;
            object=objectInputStream.readObject();
            history =(ArrayList<ClientOrder>)object;
        } catch (EOFException e)
        {
            history =new ArrayList<>();
        }
        catch(FileNotFoundException e)
        {

        } catch (ClassNotFoundException | IOException e)
        {
            throw new RuntimeException(e);
        }


        assertEquals(3,history.size());
        for(int i = 0; i< history.size(); i++)
        {
            assertEquals(history.get(i).getProductOrders().size(),client.getHistory().get(i).getProductOrders().size());
            for(int j = 0; j< history.get(i).getProductOrders().size(); j++)
            {
                assertEquals(history.get(i).getProductOrders().get(j).getProduct().getTitle(),client.getHistory().get(i).getProductOrders().get(j).getProduct().getTitle());
                assertEquals(history.get(i).getProductOrders().get(j).getQuantity(),client.getHistory().get(i).getProductOrders().get(j).getQuantity());
            }
        }

    }

    public void testGetClientOrder()
    {
        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);
        Product product2=new Product("τίτλος2","κατηγορία2","Φρούτα",10,1000);

        ClientOrder clientOrder=new ClientOrder();

        // Έλεγχος αν η αρχική παραγγελία του πελάτη είναι άδεια
        assertEquals(clientOrder,client.getClientOrder());

        client.addProductInBasket(product,10);
        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product,10));

        // Έλεγχος αν η παραγγελία του πελάτη ενημερώθηκε σωστά
        assertEquals(clientOrder,client.getClientOrder());

        client.addProductInBasket(product2,20);
        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product2,20));

        // Έλεγχος αν η παραγγελία του πελάτη ενημερώθηκε σωστά
        assertEquals(clientOrder,client.getClientOrder());

    }

    public void testGetHistory()
    {
        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);
        Product product2=new Product("τίτλος2","κατηγορία2","Φρούτα",10,1000);

        ArrayList<ClientOrder> history=new ArrayList<>();

        // Έλεγχος αν το αρχικό ιστορικό του πελάτη είναι άδειο
        assertEquals(history,client.getHistory());

        client.addProductInBasket(product,10);
        client.completeClientOrder();

        ClientOrder clientOrder=new ClientOrder();

        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product,10));
        history.add(clientOrder);

        // Έλεγχος αν το ιστορικό του πελάτη ενημερώθηκε σωστά
        assertEquals(history,client.getHistory());

        client.addProductInBasket(product2,40);
        client.completeClientOrder();

        clientOrder=new ClientOrder();
        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product2,40));

        history.add(clientOrder);

        // Έλεγχος αν το ιστορικό του πελάτη περιέχει και τις δύο παραγγελίες
        assertEquals(history,client.getHistory());
    }

    public void testAddProductInBasket()
    {
        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);

        client.addProductInBasket(product,10);


        ClientOrder clientOrder=new ClientOrder();
        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product,10));

        // Έλεγχος αν η παραγγελία του πελάτη είναι όπως αναμένεται
        assertEquals(clientOrder,client.getClientOrder());

        // Έλεγχος αν τα αποθέματα του προϊόντος μειώθηκαν σωστά
        assertEquals(990.0,product.getQuantity());
    }

    public void testRemoveBasketItems() throws IOException
    {

        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);

        ArrayList<Product> products=new ArrayList<>();
        products.add(product);

        InitializationsAndUpdates.updateFileProducts(products);

        client.addProductInBasket(product,10);

        // Αφαίρεση προϊόντων από το καλάθι
        client.removeBasketItems();

        products=InitializationsAndUpdates.initializationProducts();
        for(Product product1:products)
        {
            if(product1.equals(product))
            {
                product=product1;
            }
        }

        // Έλεγχος αν τα αποθέματα του προϊόντος επανήλθαν στην αρχική τιμή
        assertEquals(product.getQuantity(),1000.0);

        // Έλεγχος αν η λίστα προϊόντων παραμένει σωστή μετά την αφαίρεση
        assertEquals(products,InitializationsAndUpdates.initializationProducts());

    }

    public void testSetHistory()
    {
        client=new Client("firstName","lastName1","username","password");
        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,1000);

        client.addProductInBasket(product,10);
        client.completeClientOrder();

        ArrayList<ClientOrder> history=new ArrayList<>();
        ClientOrder clientOrder=new ClientOrder();
        clientOrder.addProductOrderInClientOrderList(new ProductOrder(product,10));
        history.add(clientOrder);

        client.setHistory(history);

        // Έλεγχος αν το ιστορικό του πελάτη ενημερώθηκε σωστά
        assertEquals(history,client.getHistory());
    }

    public void testSetAndGetFirstName()
    {
        client=new Client("firstName","lastName1","username","password");
        // Αλλαγή του ονόματος του πελάτη και έλεγχος
        client.setFirstName("firstName2");
        assertEquals("firstName2",client.getFirstName());

        // Επαναπροσδιορισμός του ονόματος του πελάτη και έλεγχος
        client.setFirstName("firstName3");
        assertEquals("firstName3",client.getFirstName());
    }

    public void testSetAndGetLastName()
    {
        client=new Client("firstName","lastName1","username","password");

        // Αλλαγή του επωνύμου του πελάτη και έλεγχος
        client.setLastName("lastName2");
        assertEquals("lastName2",client.getLastName());

        // Επαναπροσδιορισμός του επωνύμου του πελάτη και έλεγχος
        client.setLastName("lastName3");
        assertEquals("lastName3",client.getLastName());
    }

    @After
    public void tearDown() throws IOException
    {
        //Αντιγράφω το αρχείο products2.txt στο αρχείο products.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("products2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

        //Αδειάζω τo αρχείo username.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username.txt")))
        {
            out.flush();
        }
    }
}