import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        StackPane root = new StackPane();
        Scene scene = new Scene(root, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.show();

        Controller cont = new Controller(root, scene, primaryStage);
        cont.MainMenu();
    }

    public static void main(String[] args) {
        try{
            launch(args);
    
        } catch (RuntimeException e) {
        System.err.println("JavaFX cannot initialize graphics. Your system may not have a GPU or GUI support.");
        e.printStackTrace();
    }
    }
}