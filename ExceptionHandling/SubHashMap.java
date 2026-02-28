package ExceptionHandling;

import java.util.HashMap;
import java.util.Map;

public class SubHashMap extends HashMap<String, String> {

    @Override
    public String put(String username, String password) {
        if (this.containsKey(username)) {
            throw new UsernameExistsException(
                "Username '" + username + "' already exists!"
            );
        }
        return super.put(username, password);
    }
}
