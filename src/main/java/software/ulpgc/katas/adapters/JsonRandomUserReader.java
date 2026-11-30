package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserReader;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class JsonRandomUserReader implements UserReader {

    @Override
    public List<User> readUsers() {
        try{
            return readFrom(new URI("https://randomuser.me/api?results=10&nat=us,gb"));
        } catch (URISyntaxException | IOException e) {
                throw new RuntimeException(e);
        }
    }

    private List<User> readFrom(URI uri) throws IOException {
        return readFrom(HttpRequest.newBuilder().GET().uri(uri).build());
    }

    private List<User> readFrom(HttpRequest request) throws IOException {
        try(HttpClient client = HttpClient.newHttpClient()) {
            return readFrom(client.sendAsync(request, HttpResponse.BodyHandlers.ofString()));

        }
    }

    private <T> List<User> readFrom(CompletableFuture<HttpResponse<String>> future) throws IOException {
        return readFrom(future.join());
    }

    private List<User> readFrom(HttpResponse<String> response) throws IOException {
        return readFrom(response.body());
    }

    private List<User> readFrom(String json) throws IOException {
        return readFrom(new Gson().fromJson(json, JsonObject.class).get("results").getAsJsonArray());
    }

    private List<User> readFrom(JsonArray items) throws IOException {
        List<User> list = new ArrayList<>();
        for (JsonElement element : items) {
            User user = readFrom(element);
            if(user.gender() == Gender.male){
                list.add(user);
            }

        }
        return list;

    }

    private User readFrom(JsonElement item) throws IOException {
        return readFrom(new Gson().fromJson(item, UserDto.class));
    }

    private User readFrom(UserDto dto) throws IOException {
        return new User(
                dto.name.first + " " + dto.name.last,
                Gender.valueOf(dto.gender),
                Instant.parse(dto.dob.date),
                photoIn(dto.picture.large)

        );
    }

    private User.Photo photoIn(String url) throws IOException {
        return photoIn(new URL(url));
    }

    private User.Photo photoIn(URL url) throws IOException {
        try(InputStream inputStream = url.openStream()){
            return photoIn(inputStream);
        }
    }

    private User.Photo photoIn(InputStream inputStream) throws IOException {
        return new User.Photo(inputStream.readAllBytes());
    }
}
