import java.io.IOException;
import java.util.ArrayList;

public class User{

    private String username;
    private String password;

    public User(String username, String password)
    {
        this.username=username;
        this.password=password;
    }

    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }


    public void search(ArrayList<String[]> cat0_subcat, ArrayList<Product> products) throws IOException
    {
        boolean searchTitle,searchCategory;
        SelectABOrBoth selectABOrBoth =new SelectABOrBoth("Κάνεις αναζήτηση με βάση τον τίτλο, την κατηγορία ή και τα δύο;","Τίτλος","Κατηγορία");

        if(!selectABOrBoth.isWindowClosedAbruptly())
        {
            searchTitle = selectABOrBoth.getSearchA();
            searchCategory = selectABOrBoth.getSearchB();

            if (this instanceof Manager) {
                Manager.edit(cat0_subcat, products, searchTitle, searchCategory);
            } else {
                Client.addProductInBasket(cat0_subcat, products, searchTitle, searchCategory);
            }
        }
    }


    @Override
    public String toString() {
        return "Username: "+username+", password: "+password+"\n";
    }
}
