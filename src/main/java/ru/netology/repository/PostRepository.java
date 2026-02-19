package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.model.Post;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {
    private final List<Post> posts = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Post> all() {
        return posts;
    }

    public Post getById(long id) {
        return posts.stream()
                .filter(post -> post.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            post.setId(nextId.getAndIncrement());
            posts.add(post);
        } else {
            posts.removeIf(p -> p.getId() == post.getId());
            posts.add(post);
        }
        return post;
    }

    public void removeById(long id) {
        posts.removeIf(p -> p.getId() == id);
    }
}
