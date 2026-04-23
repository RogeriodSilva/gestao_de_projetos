package una.project1;

import javafx.application.Application;
import javafx.stage.*;
import una.project1.utils.Validator;
import una.project1.utils.oldValidate;

import java.util.Map;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Map<String, String> validate = Validator.validate(
                Map.of(
                        "email", "required|confirm"
                ),
                Map.of(
                        "email", "ro@email.com",
                        "email_confirm", "ro@email.com"
                )
        );

//        System.out.println(validate);
//
//        if(!validate.isEmpty()){
//            validate.forEach((key, error)->{
//                System.out.println("%s -> %s".formatted(key, error));
//            });
//        }

//        Pane root = Render("components/loading");
//        FitScale(root);
//
//        stage.setUserData("app");
//        stage.setTitle(env("app.name"));
//        stage.setScene(new Scene(root, 1280,720));
//        stage.initStyle(StageStyle.TRANSPARENT);
//        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
