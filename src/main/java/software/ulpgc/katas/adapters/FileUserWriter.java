package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserWriter;

import java.io.*;

public class FileUserWriter implements UserWriter {
    private final File file;

    public FileUserWriter(File file) {
        this.file = file;
        this.file.mkdirs();
    }
    @Override
    public void writeUsers(User user){
        try(OutputStream out = new FileOutputStream(new File(file, user.name()+".jpg"))){
            writeUsers(user, out);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void writeUsers(User user, OutputStream out) throws IOException {
        out.write(user.photo().data());
    }

}
