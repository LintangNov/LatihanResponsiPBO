package main;


import controller.MovieController;
import view.MovieView;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            MovieView view = new MovieView();
            controller.MovieController controller = new controller.MovieController(view);
            view.setVisible(true);
            view.setLocationRelativeTo(null);
        });
    }
}
