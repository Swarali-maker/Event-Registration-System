package EventRegistrationPackage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/*createEvent()
 * check event Id()

*/

public class EventDAO {
	PreparedStatement ps =null;
	
	// Create event
	public long createEvent(String eventName,
            String eventType,
            java.sql.Date eventDate,
            String location,
            int capacity,
            double fees) throws ClassNotFoundException{
		// Insert query
		String query = "INSERT INTO EVENT (EVENT_NAME, EVENT_TYPE, EVENT_DATE, LOCATION, CAPACITY, FEES) VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection conn = DBconnection.connect()){
			ps = conn.prepareStatement(query,  new String[] { "EVENT_ID" });
			
			ps.setString(1, eventName);
	        ps.setString(2, eventType);
	        ps.setDate(3, eventDate);
	        ps.setString(4, location);
	        ps.setInt(5, capacity);
	        ps.setDouble(6, fees);
	        
	        ps.executeUpdate();
	        
	        try (ResultSet rs = ps.getGeneratedKeys()){
	        	if(rs.next()) {
	        		return rs.getLong(1);
	        	}
	        }
	        catch (SQLException sqle) {
	        	System.out.println("Error while creating event");
	        	sqle.printStackTrace();
	        }
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
		}
	
	// Check event Id
	public boolean checkEventID(int eventId) throws ClassNotFoundException{
		String query = "SELECT 1 FROM EVENT WHERE EVENT_ID = ?";

	    try (Connection conn = DBconnection.connect();
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, eventId);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return true;   // event exists
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    catch (Exception e) {
			e.printStackTrace();
		}

	    return false; // event does not exist
	}
	// Event name
	public String getEventNameById(int eventId) throws ClassNotFoundException {
	    String query = "SELECT EVENT_NAME FROM EVENT WHERE EVENT_ID = ?";
	    
	    try (Connection conn = DBconnection.connect();
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, eventId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getString("EVENT_NAME"); // event exists
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null; // event does not exist
	}
	
	//Event capacity
	public int getEventCapacityById(int eventId) throws ClassNotFoundException {
	    String query = "SELECT CAPACITY FROM EVENT WHERE EVENT_ID = ?";

	    try (Connection conn = DBconnection.connect();
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, eventId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt("CAPACITY"); // event exists
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return -1; // event does not exist
	}
	// View Event
	public void getEventDetailsById() throws ClassNotFoundException {
	    String query = "SELECT * FROM EVENT WHERE EVENT_ID = ?";

	    try (Connection conn = DBconnection.connect();
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, eventId);
	        try (ResultSet rs = ps.executeQuery()) {

	            boolean found = false;

	            while (rs.next()) {
	                found = true;
	                System.out.printf("%-10d %-25s %-20s %-12s %-25s %-10d %-10.2f %-15s%n",
	                        rs.getInt("EVENT_ID"),
	                        rs.getString("EVENT_NAME"),
	                        rs.getString("EVENT_TYPE"),
	                        rs.getDate("EVENT_DATE").toString(),
	                        rs.getString("LOCATION"),
	                        rs.getInt("CAPACITY"),
	                        rs.getDouble("FEES"),
	                        rs.getString("EVENT_STATUS")
	                );
	            }

	            if (!found) {
	                System.out.println("No event found with this ID.");
	            }
	        }

	    } catch (SQLException e) {
	        System.out.println("Error while retrieving event details");
	        e.printStackTrace();
	    }
	}

	
	// Update event to completed
	public int markCompleted(int id) throws ClassNotFoundException{
		String query = "UPDATE EVENT SET EVENT_STATUS ='COMPLETED' WHERE EVENT_ID =?";
		try (Connection conn = DBconnection.connect()){
			ps = conn.prepareStatement(query);
			ps.setInt(1, id);
				
			int rows = ps.executeUpdate();

			return rows;
				
			}
		catch (SQLException sqle) {
		     System.out.println("Error while updating event");
		     sqle.printStackTrace();
		    }
		catch (Exception e) {
			e.printStackTrace();
			}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
