package duke;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.InputStream;
import java.util.Objects;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;

class FxmlResourceTest {

    @Test
    void fxmlResources_areWellFormedXml() {
        assertDoesNotThrow(() -> parseResource("/view/MainWindow.fxml"));
        assertDoesNotThrow(() -> parseResource("/view/DialogBox.fxml"));
    }

    private void parseResource(String resourcePath) throws Exception {
        try (InputStream resourceStream = Objects.requireNonNull(
                getClass().getResourceAsStream(resourcePath))) {
            DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(resourceStream);
        }
    }
}
