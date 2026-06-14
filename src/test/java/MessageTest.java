

import com.mycompany.chatapp.Message01;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {
     private Message01 msg1;
    private Message01 msg2;
    private Message01 msg3;
    private Message01 msg4;
    private Message01 msg5;

   

    @BeforeEach
    public void setUp() {

        // Message 1 - Sent
        msg1 = new Message01(
                "Developer",
                "+27834557896",
                "Did you get the cake?",
                1);
        msg1.sentMessage(1);

        // Message 2 - Stored
        msg2 = new Message01(
                "Developer",
                "+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                2);
        msg2.sentMessage(3);

        // Message 3 - Disregarded
        msg3 = new Message01(
                "Developer",
                "+27834484567",
                "Yohoooo, I am at your gate.",
                3);
        msg3.sentMessage(2);

        // Message 4 - Sent
        msg4 = new Message01(
                "Developer",
                "0838884567",
                "It is dinner time !",
                4);
        msg4.sentMessage(1);

        // Message 5 - Stored
        msg5 = new Message01(
                "Developer",
                "+27838884567",
                "Ok, I am leaving without you.",
                5);
        msg5.sentMessage(3);
    }

    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {

        assertEquals(
                "Did you get the cake?",
                msg1.getUserMessage());

        assertEquals(
                "It is dinner time !",
                msg4.getUserMessage());
    }

    @Test
    public void testDisplayLongestMessage() {

        String expected =
                "Where are you? You are late! I have asked you to be on time.";

        assertEquals(expected, msg2.getUserMessage());
    }

    @Test
    public void testSearchForMessageID() {

        assertEquals(
                "0838884567",
                msg4.getRecipient());

        assertEquals(
                "It is dinner time !",
                msg4.getUserMessage());
    }

    @Test
    public void testSearchMessagesByRecipient() {

        assertEquals(
                "+27838884567",
                msg2.getRecipient());

        assertEquals(
                "+27838884567",
                msg5.getRecipient());

        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                msg2.getUserMessage());

        assertEquals(
                "Ok, I am leaving without you.",
                msg5.getUserMessage());
    }

    @Test
    public void testDeleteMessageUsingHash() {

        String expected =
                "Where are you? You are late! I have asked you to be on time.";

        assertEquals(expected, msg2.getUserMessage());

        assertNotNull(msg2.getMessageHash());
    }

    @Test
    public void testDisplayReport() {

        assertNotNull(msg1.getMessageHash());
        assertNotNull(msg4.getMessageHash());

        assertEquals(
                "+27834557896",
                msg1.getRecipient());

        assertEquals(
                "Did you get the cake?",
                msg1.getUserMessage());

        assertEquals(
                "0838884567",
                msg4.getRecipient());

        assertEquals(
                "It is dinner time !",
                msg4.getUserMessage());
    }
}