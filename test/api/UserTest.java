package api;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *  @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class UserTest
{
    private User user1;
    private User user2;
    private User user3;

    @Before
    public void setUp()
    {
        user1=new User("username1","password1");
        user2=new User("2ndUsername","2ndPassword");
        user3=new User("   username3    ","   password3   ");
    }

    @Test
    public void testTestToString()
    {
        assertEquals("Username: username1, password: password1\n",user1.toString());
        assertEquals("Username: 2ndUsername, password: 2ndPassword\n",user2.toString());
        assertEquals("Username:    username3    , password:    password3   \n",user3.toString());
    }

    @Test
    public void testTestEquals()
    {
        User user1Equals=new User("username1","password1");
        assertEquals(user1Equals,user1);

        User user1NotEquals=new User("username2","password1");
        assertNotEquals(user1NotEquals,user1);

        User user1NotEquals2=new User("username1","password2");
        assertNotEquals(user1NotEquals2,user1);

        User user1NotEquals3=new User("username2","password2");
        assertNotEquals(user1NotEquals3,user1);
    }

    @Test
    public void testGetUsername()
    {
        assertEquals("username1",user1.getUsername());
        assertEquals("2ndUsername",user2.getUsername());
        assertEquals("   username3    ",user3.getUsername());
    }

    @Test
    public void testGetPassword()
    {
        assertEquals("password1",user1.getPassword());
        assertEquals("2ndPassword",user2.getPassword());
        assertEquals("   password3   ",user3.getPassword());
    }
}