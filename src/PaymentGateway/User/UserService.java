package PaymentGateway.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class UserService {

    static List<User> userList = new ArrayList<>();

    public UserDO addUser(UserDO userDO) {
        //do some validations
        User userObj = new User();
        userObj.setName(userDO.getName());
        userObj.setEmail(userDO.getMail());
        userObj.setUserId((int) new Random().nextInt(100-10)+10);
        userList.add(userObj);
        return convertUserDOToUser(userObj);

    }

    private UserDO convertUserDOToUser(User user) {
        UserDO userDO = new UserDO();
        userDO.setName(user.getName());
        userDO.setMail(user.getEmail());
        userDO.setId(user.getUserId());
        return userDO;

    }

    public UserDO getUser(int userId) {
        for (User user : userList) {
            if(user.getUserId() == userId) {
                return convertUserDOToUser(user);
            }
        }
        return null;
    }
}
