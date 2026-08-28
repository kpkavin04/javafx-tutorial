package duke;

/**
 * Provides chat responses for the Duke application.
 */
public class Duke {

    /**
     * Prints the original greeting.
     *
     * @param args command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        System.out.println("Hello!");
    }

    /**
     * Generates a response for the user's chat message.
     *
     * @param input the user's chat message.
     * @return Duke's response to the message.
     */
    public String getResponse(String input) {
        return "Duke heard: " + input;
    }
}
