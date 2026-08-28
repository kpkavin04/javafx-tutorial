package duke;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

    @Test
    void fxmlResources_linkToAvailableStylesheets() throws Exception {
        Document mainWindow = parseResource("/view/MainWindow.fxml");
        Document dialogBox = parseResource("/view/DialogBox.fxml");

        assertEquals("@../css/main.css", findElement(mainWindow, "URL").getAttribute("value"));
        assertEquals("@../css/dialog-box.css", findElement(dialogBox, "URL").getAttribute("value"));
        assertNotNull(getClass().getResource("/css/main.css"));
        assertNotNull(getClass().getResource("/css/dialog-box.css"));
    }

    @Test
    void views_includeTheConfiguredPersonalizationTweaks() throws Exception {
        Document mainWindow = parseResource("/view/MainWindow.fxml");
        Document dialogBox = parseResource("/view/DialogBox.fxml");

        assertEquals("Type here...", findElement(mainWindow, "TextField").getAttribute("promptText"));
        Element circle = findElement(dialogBox, "Circle");
        assertEquals("49.5", circle.getAttribute("radius"));
        assertEquals("49.5", circle.getAttribute("centerX"));
        assertEquals("49.5", circle.getAttribute("centerY"));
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
