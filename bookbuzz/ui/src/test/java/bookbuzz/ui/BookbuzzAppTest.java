package bookbuzz.ui;

import org.junit.jupiter.api.BeforeAll;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.mockito.Mockito;
import org.testfx.framework.junit5.ApplicationTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BookbuzzAppTest extends ApplicationTest {

    @Test
    public void testStart(final Stage stage) throws Exception {
        final Stage mockStage = Mockito.mock(Stage.class);
        final FXMLLoader mockLoader = Mockito.mock(FXMLLoader.class);
        final Parent mockRoot = Mockito.mock(Parent.class);

        when(mockLoader.load()).thenReturn(mockRoot);

        doNothing().when(mockStage).setScene(any(Scene.class));
        doNothing().when(mockStage).show();

        BookbuzzApp app = new BookbuzzApp(); 

        @Override 
        public void start(Stage stage) throws IOException {
            FXMLLoader fxmlLoader = mockLoader; 
            Parent parent = fxmlLoader.load(); 

            stage.setScene(new Scene(parent));
            stage.show();
        }
        
    };
    
    

}
