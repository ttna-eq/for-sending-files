package com.example.bbltest.repository;

import com.example.bbltest.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final Map<Long, User> users = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public UserRepository() {
        seed(new User(1L, "Leanne Graham", "Bret", "Sincere@april.biz",
                "1-770-736-8031 x56442", "hildegard.org"));
        seed(new User(2L, "Ervin Howell", "Antonette", "Shanna@melissa.tv",
                "010-692-6593 x09125", "anastasia.net"));
        seed(new User(3L, "Clementine Bauch", "Samantha", "Nathan@yesenia.net",
                "1-463-123-4447", "ramiro.info"));
        seed(new User(4L, "Patricia Lebsack", "Karianne", "Julianne.OConner@kory.org",
                "493-170-9623 x156", "kale.biz"));
        seed(new User(5L, "Chelsey Dietrich", "Kamren", "Lucio_Hettinger@annie.ca",
                "(254)954-1289", "demarco.info"));
        seed(new User(6L, "Mrs. Dennis Schulist", "Leopoldo_Corkery", "Karley_Dach@jasper.info",
                "1-477-935-8478 x6430", "ola.org"));
        seed(new User(7L, "Kurtis Weissnat", "Elwyn.Skiles", "Telly.Hoeger@billy.biz",
                "210.067.6132", "elvis.io"));
        seed(new User(8L, "Nicholas Runolfsdottir V", "Maxime_Nienow", "Sherwood@rosamond.me",
                "586.493.6943 x140", "jacynthe.com"));
        seed(new User(9L, "Glenna Reichert", "Delphine", "Chaim_McDermott@dana.io",
                "(775)976-6794 x41206", "conrad.com"));
        seed(new User(10L, "Clementina DuBuque", "Moriah.Stanton", "Rey.Padberg@karina.biz",
                "024-648-3804", "ambrose.net"));
    }

    public synchronized List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public synchronized Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public synchronized User saveNew(User user) {
        Long id = idGenerator.incrementAndGet();
        User savedUser = copyWithId(id, user);
        users.put(id, savedUser);
        return savedUser;
    }

    public synchronized User update(Long id, User user) {
        User updatedUser = copyWithId(id, user);
        users.put(id, updatedUser);
        return updatedUser;
    }

    public synchronized boolean existsById(Long id) {
        return users.containsKey(id);
    }

    public synchronized void deleteById(Long id) {
        users.remove(id);
    }

    private void seed(User user) {
        users.put(user.id(), user);
        idGenerator.updateAndGet(currentId -> Math.max(currentId, user.id()));
    }

    private User copyWithId(Long id, User user) {
        return new User(
                id,
                user.name(),
                user.username(),
                user.email(),
                user.phone(),
                user.website()
        );
    }
}
