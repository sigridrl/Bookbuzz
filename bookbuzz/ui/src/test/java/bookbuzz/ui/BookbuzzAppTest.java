// package bookbuzz.ui;

// import static org.junit.jupiter.api.Assertions.assertNotNull;

// import org.junit.jupiter.api.Test;
// import org.testfx.framework.junit5.ApplicationTest;

// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.stage.Stage;

// public class BookbuzzAppTest extends ApplicationTest {

//     private FXMLLoader loader;
//     private Parent root;

//     @Override
//     public void start(final Stage stage) throws Exception {

//         loader = new FXMLLoader(getClass().getResource("Bookbuzz.fxml"));
//         root = loader.load();

//         stage.setScene(new Scene(root));
//         stage.show();
        
//     }

//     @Test
//     public void testStart() throws Exception {

//         assertNotNull(root, "Root should not be null.");
//         assertNotNull(loader.getController(), "Controller should not be null");

//     }

//     @Test
//     public void testSaveButton() throws Exception {

//         // Test that saveButton exists and can be interacted with
//         Button saveButton = (Button) root.lookup("#saveButton");
//         // System.out.println("The button is found");
//         assertNotNull(saveButton, "Save button should not be null.");

//         // Test that save button can be clicked
//         clickOn(saveButton);

//     }

// }
