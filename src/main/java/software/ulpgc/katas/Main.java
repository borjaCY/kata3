package software.ulpgc.katas;


import software.ulpgc.katas.adapters.FileUserWriter;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.domain.model.User;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        List<User> users = new JsonRandomUserReader().readUsers();
        FileUserWriter writer = new FileUserWriter(new File("users"));
        for (User user : users) {
            writer.writeUsers(user);
        }
    }
}
