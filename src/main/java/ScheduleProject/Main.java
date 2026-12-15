
package ScheduleProject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainView extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("MainView.fxml") //need to add name here for scenebuilder
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Schedule LTU");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(MainView.class, args);
    }
}
