import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MessagesTest {
    Messages msg = new Messages();
   
        
    //Test Message ID
    @Test
    public void testMessageLength() {
        
        assertEquals(
                "Message ready to send.",
                msg.checkMessageLength(
                        "Hello"
                )
        );
        
        String longMsg =
                "A".repeat(260);
        
        assertEquals(
                "Message exceeds 250 characters by 10, please reduce the size.",
                msg.checkMessageLength(
                        longMsg
                )
        );
    }
    
    //Test recipient cell number
    @Test
    public void testCheckRecipientCell() {
               
        assertEquals(
                "Cellphone number successfully captured.",
                msg.checkRecipientCell(
                        "+27718693002"
                )
        );
        
        assertEquals(
                "Cellphone number incorrectly formated or does not contain an international code.Please correct the number and try again",
                msg.checkRecipientCell(
                        "0718693002"
                )
        );
        
    }
    
    //Test message hash creation
    @Test
    public void testMessageHash() {
        
        assertEquals(
                "00:0:HITONIGHT",
                msg.createMessageHash(
                        "0012345678",
                        0,
                        "Hi toight"
                )
        );
        
    }
    
    //Test total messages
    @Test
    public void testMessageID() {
        
        assertTrue(
                msg.checkMessageID(
                        "1234567890"
                )
        );
    }
    
    
    public void testMessageSent() {
        
        assertEquals(
                "Message successfully sent.",
                msg.messageSent(1)
        );
        
        assertEquals(
                "Press 0 to delete the message",
                msg.messageSent(2)
        );
        
        assertEquals(
                "Message successfully stored",
                msg.messageSent(3)
        );
    }

    
}