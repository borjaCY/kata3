package software.ulpgc.katas;

import software.ulpgc.katas.adapters.FileUserWriter;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.domain.model.User;

import java.io.File;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List<User> users = new JsonRandomUserReader().readUsers();
        FileUserWriter writer = new FileUserWriter(new File("users"));
        for (User user : users) {
            writer.write(user);
        }
    }
}
