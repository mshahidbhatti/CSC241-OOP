import java.io.Serializable;
import java.util.ArrayList;

public class UserManager implements Serializable {

    ArrayList<NewUser> list=new ArrayList<>();

    public void addUser(NewUser newUser) {
        list.add(newUser);
    }


}
