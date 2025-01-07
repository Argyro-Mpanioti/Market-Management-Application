package api;

/**
 * Η κλάση User αντιπροσωπεύει έναν χρήστη.
 * <br>
 * Αυτή η κλάση έχει ως υποκλάσεις της τις κλάσεις του διαχειριστή (κλάση Manager) και του πελάτη (κλάση Client).
 * <br>
 * Ο διαχειριστής έχει ως πεδία μόνο το username και το password του, τα οποία κληρονομεί από την κλάση User.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 *
 */
public class User
{
    private String username; //Το username του χρήστη
    private String password; //Το password του χρήστη

    /**
     * Κατασκευαστής του User που δέχεται ως παράμετρο το username και το password του χρήστη που δημιουργείται
     *
     * @param username το username του χρήστη που δημιουργείται
     * @param password το password του χρήστη που δημιουργείται
     *
     */
    public User(String username, String password)
    {
        this.username=username;
        this.password=password;
    }



    /**
     * Μέθοδος που μετατρέπει μία αναπαράσταση του αντικειμένου της User σε String με βάση το username και το password του
     * @return Η αναπαράσταση του αντικειμένου της User σε String
     */
    @Override
    public String toString()
    {
        return "Username: "+username+", password: "+password+"\n";
    }

    /**
     * Συνάρτηση που δέχεται ένα αντικείμενο και καθορίζει αν είναι ίδιο με το αντικείμενο της User
     * Η αναπαράσταση αυτή γίνεται σύμφωνα με το πως εμφανίζονται τα χαρακτηριστικά του κάθε διαχειριστή και του κάθε πελάτη στα αρχεία
     * manager_details.txt και client_details.txt
     *
     * @param obj Το αντικείμενο που θέλουμε να ελέγξουμε αν είναι ίδιο με το συγκεκριμένο αντικείμενο της User (το this)
     * @return true αν είναι ίσα τα αντικείμενα και false αν δεν είναι ίσα
     */
    @Override
    public boolean equals(Object obj)
    {
        if(obj==this)
        {
            return true;
        }
        if(!(obj instanceof User))
        {
            return false;
        }
        User user=(User) obj;
        return user.getUsername().equals(this.username) && user.getPassword().equals(this.password);
    }

    /**
     * Getter για το username του χρήστη
     * @return το username του χρήστη
     */
    public String getUsername() {
        return username;
    }

    /**
     * Getter για τον κωδικό του χρήστη
     * @return τον κωδικό του χρήστη
     */
    public String getPassword() {
        return password;
    }
}
