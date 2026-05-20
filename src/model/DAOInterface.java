package model;
import java.util.List;

public interface DAOInterface {
    void insert(Movie movie);
    void update(Movie movie);
    void delete(String judul);
    List<Movie> getAll();
}

