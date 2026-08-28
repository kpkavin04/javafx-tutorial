package duke;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DukeTest {

    @Test
    void getResponse_returnsInputWithDukePrefix() {
        Duke duke = new Duke();

        assertEquals("Duke heard: Hello!", duke.getResponse("Hello!"));
    }
}
