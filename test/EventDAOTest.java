import dao.EventDAO;
import org.junit.Test;
import static org.junit.Assert.*;

public class EventDAOTest {

    @Test
    public void testAddEvent() {
        EventDAO eventDAO = new EventDAO();

        eventDAO.addEvent("Test Event", "Test Location", 99.0);

        String events = eventDAO.getAllEvents();

        assertTrue(events.contains("Test Event"));
    }

    @Test
    public void testGetAllEvents() {
        EventDAO eventDAO = new EventDAO();

        String events = eventDAO.getAllEvents();

        assertNotNull(events);
    }

    @Test
public void testUpdateEventPrice() {
    EventDAO eventDAO = new EventDAO();

    eventDAO.updateEventPrice(101, 200.0);

    String events = eventDAO.getAllEvents();

    assertTrue(events.contains("200.0"));
}
}