import java.io.*;
import java.util.ArrayList;

public class InitializationUsers {

    ArrayList<User> users;
    ArrayList<Client> clients;
    ArrayList<Manager> managers;

    public InitializationUsers() throws IOException {
        managers = new ArrayList<>();
        managers=initializationManagers();

        clients = new ArrayList<>();
        clients=initializationClients();


        users=new ArrayList<>();
        for(int i=0;i<managers.size();i++)
        {
            users.add(managers.get(i));
        }
        for(int i=0;i<clients.size(); i++)
        {
            users.add(clients.get(i));
        }

    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public static ArrayList<Manager> initializationManagers() throws IOException {
        ArrayList<Manager> managerList = new ArrayList<>();

        String username = "";
        String password = "";

        String line;

        String[] arrayLine;

        Manager manager;

        InputStream f;
        f = Main.class.getResourceAsStream("/resources/manager_details.txt");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(f))) {
            while ((line = in.readLine()) != null) {
                arrayLine = line.split("[:\\s\\,]");
                for (int i = 2; i < arrayLine.length; i++) {
                    if (arrayLine[i - 2].equals("Username")) {
                        username = arrayLine[i];
                    } else if (arrayLine[i - 2].equals("password")) {
                        password = arrayLine[i];
                    }
                }
                manager = new Manager(username, password);
                managerList.add(manager);
            }
        }

        return managerList;
    }

    public static ArrayList<Client> initializationClients() throws IOException {
        ArrayList<Client> clientList = new ArrayList<>();

        String username = "";
        String password = "";

        String line;

        String[] arrayLine;

        Client client;


        InputStream f;
        f = Main.class.getResourceAsStream("/resources/client_details.txt");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(f))) {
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
                client = new Client("firstName", "lastName", username, password);

                ArrayList<ClientOrder> history;
                try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("src/resources/"+username+".txt")))
                {
                    history=(ArrayList<ClientOrder>) objectInputStream.readObject();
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

                clientList.add(client);
            }
        }

        return clientList;
    }

}
