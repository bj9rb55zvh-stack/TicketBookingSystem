package service;

import dao.EventDAO;
import javax.swing.table.DefaultTableModel;

public class EventService {

    private EventDAO eventDAO;

    public EventService() {
        eventDAO = new EventDAO();
    }

    public void addEvent(String name, String location, double price) {
    eventDAO.addEvent(name, location, price);
}

    public String getAllEvents() {
        return eventDAO.getAllEvents();
    }

    public void removeEvent(int id) {
        eventDAO.removeEvent(id);
    }

    public void updateEventPrice(int id, double newPrice) {
        eventDAO.updateEventPrice(id, newPrice);
    }
    
    public DefaultTableModel getEventTableModel() {
    return eventDAO.getEventTableModel();
    
    
}
    public String getEventDetails(int id) {
    return eventDAO.getEventDetails(id);
}
}