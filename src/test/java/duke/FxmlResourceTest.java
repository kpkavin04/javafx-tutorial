package duke;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.InputStream;
import java.util.Objects;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

class FxmlResourceTest {

    @Test
    void fxmlResources_areWellFormedXml() {
        assertDoesNotThrow(() -> parseResource("/view/MainWindow.fxml"));
        assertDoesNotThrow(() -> parseResource("/view/DialogBox.fxml"));
    }

    @Test
    void mainWindow_anchorsResizableControls() throws Exception {
        Document mainWindow = parseResource("/view/MainWindow.fxml");

        assertAnchor(findElement(mainWindow, "TextField"), "bottom", "1.0");
        assertAnchor(findElement(mainWindow, "TextField"), "left", "0.0");
        assertAnchor(findElement(mainWindow, "TextField"), "right", "76.0");
        assertAnchor(findElement(mainWindow, "Button"), "bottom", "1.0");
        assertAnchor(findElement(mainWindow, "Button"), "right", "0.0");
        assertAnchor(findElement(mainWindow, "ScrollPane"), "bottom", "43.0");
        assertAnchor(findElement(mainWindow, "ScrollPane"), "left", "0.0");
        assertAnchor(findElement(mainWindow, "ScrollPane"), "right", "0.0");
        assertAnchor(findElement(mainWindow, "ScrollPane"), "top", "0.0");
    }

    private Document parseResource(String resourcePath) throws Exception {
        try (InputStream resourceStream = Objects.requireNonNull(
                getClass().getResourceAsStream(resourcePath))) {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(resourceStream);
        }
    }

    private Element findElement(Document document, String tagName) {
        NodeList elements = document.getElementsByTagName(tagName);
        return (Element) elements.item(0);
    }

    private void assertAnchor(Element element, String anchorName, String expectedValue) {
        assertEquals(expectedValue, element.getAttribute("AnchorPane." + anchorName + "Anchor"));
    }
}
