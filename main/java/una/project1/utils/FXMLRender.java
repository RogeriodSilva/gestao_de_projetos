package una.project1.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

import java.net.URL;
import java.util.Map;

public class FXMLRender {

    protected static Object isNull(Object obj, Object def){
        return obj == null ? def : obj;
    }

    public static Pane Render(String fxmlPath){

        try {
            URL path = FXMLRender.class.getResource("/views/%s.fxml".formatted(fxmlPath));
            if(path == null){
                throw new RuntimeException("[FXMLRender Error]Path no found..");
            }
            return FXMLLoader.load(path);

        }catch (Exception e){e.printStackTrace();}

        return null;
    }

    public static Stage Window(String userdata){
        for(Window w : Window.getWindows()){
            if(w instanceof Stage){
                Stage stage = (Stage) w;

                if(stage.getUserData() != null && stage.getUserData().equals(userdata)){
                    return stage;
                }
            }
        }
        return null;
    }

    public static void FitScale(Node element){
        AnchorPane.setBottomAnchor(element, 0.0);
        AnchorPane.setLeftAnchor(element, 0.0);
        AnchorPane.setRightAnchor(element, 0.0);
        AnchorPane.setTopAnchor(element, 0.0);
    }

    public static Stage Create(Map<String, Object> setting){
        Stage stage = new Stage();
        stage.setTitle((String) isNull(setting.get("title"), ""));
        stage.setUserData((String) isNull(setting.get("userdata"), null));
        stage.setResizable((boolean) isNull(setting.get("resize"), false));
        stage.initModality((Modality) isNull(setting.get("modality"), Modality.WINDOW_MODAL));
        stage.initStyle((StageStyle) isNull(setting.get("style"),StageStyle.UNIFIED));
        stage.initOwner((Window) isNull(setting.get("owner"), null));
        stage.setScene((Scene) setting.get("scene"));

        return stage;
    }
}
