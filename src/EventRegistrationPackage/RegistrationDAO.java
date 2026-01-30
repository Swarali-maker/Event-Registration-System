package EventRegistrationPackage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class RegistrationDAO {
	PreparedStatement ps =null;
	
	// Register Participant
	public long registerParticipant(int eventId, String name, String email) throws ClassNotFoundException{
		String query = "INSERT INTO REGISTRATION (EVENT_ID, PARTICIPANT_NAME, PARTICIPANT_EMAIL) VALUES (?,?,?) ";
		try (Connection conn = DBconnection.connect()){
			ps = conn.prepareStatement(query, new String[] { "REGISTRATION_ID" });
			
			ps.setInt(1, eventId);
	        ps.setString(2, name);
	        ps.setString(3, email);
	        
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
		catch (SQLException sqle) {
        	System.out.println("Error while creating event");
        	sqle.printStackTrace();
        }
		catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
	}
	
	// View registrations by event
	public void viewRegistrations(int eventId) throws ClassNotFoundException{
		String query = "SELECT REGISTRATION_ID, PARTICIPANT_NAME, PARTICIPANT_EMAIL, ATTENDANCE_STATUS FROM REGISTRATION WHERE EVENT_ID=? AND REGISTRATION_STATUS = 'REGISTERED'";
		try (Connection conn = DBconnection.connect()){
			ps = conn.prepareStatement(query);
			ps.setInt(1, eventId);
			try (ResultSet rs = ps.executeQuery()) {
				boolean found = false;

				while (rs.next()) {
				    found = true;

				    System.out.printf("%-15d %-20s %-30s %-15s%n",
				            rs.getInt("REGISTRATION_ID"),
				            rs.getString("PARTICIPANT_NAME"),
				            rs.getString("PARTICIPANT_EMAIL"),
				            rs.getString("ATTENDANCE_STATUS")
				    );
				    System.out.println("-----------------------------------------------------------------------------------------------");
				}

				if (!found) {
				    System.out.println("No registrations found for this event.");
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		catch (SQLException sqle) {
        	System.out.println("Error while viewing event registrations");
        	sqle.printStackTrace();
        }
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	// Mark one present
	public int markPresent(int id) throws ClassNotFoundException{
		String query = "UPDATE REGISTRATION SET ATTENDANCE_STATUS ='ATTENDED' WHERE REGISTRATION_ID=? AND REGISTRATION_STATUS ='REGISTERED'";
		try (Connection conn = DBconnection.connect()){
			ps = conn.prepareStatement(query);
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();

			return rows;
			
			}
		catch (SQLException sqle) {
	        	System.out.println("Error while marking attendance");
	        	sqle.printStackTrace();
	        }
		catch (Exception e) {
				e.printStackTrace();
			}
		return -1;
		}
	// Mark one absent
		public int markAbsent(int id) throws ClassNotFoundException{
			String query = "UPDATE REGISTRATION SET ATTENDANCE_STATUS ='ABSENT' WHERE REGISTRATION_ID=? AND REGISTRATION_STATUS ='REGISTERED'";
			try (Connection conn = DBconnection.connect()){
				ps = conn.prepareStatement(query);
				ps.setInt(1, id);
					
				int rows = ps.executeUpdate();

				return rows;
					
				}
			catch (SQLException sqle) {
			     System.out.println("Error while marking attendance");
			     sqle.printStackTrace();
			    }
			catch (Exception e) {
				e.printStackTrace();
				}
			return -1;
		}
	// Mark remaining absent
		public int markRemainingAbsent(int id) throws ClassNotFoundException{
			String query = "UPDATE REGISTRATION SET ATTENDANCE_STATUS ='ABSENT' WHERE EVENT_ID=? AND ATTENDANCE_STATUS = 'REGISTERED' AND REGISTRATION_STATUS ='REGISTERED'";
			try (Connection conn = DBconnection.connect()){
				ps = conn.prepareStatement(query);
				ps.setInt(1, id);
					
				int rows = ps.executeUpdate();

				if (rows > 0) {
					return rows;
				}	
				}
			catch (SQLException sqle) {
			     System.out.println("Error while marking attendance");
			     sqle.printStackTrace();
			    }
			catch (Exception e) {
				e.printStackTrace();
				}
			return -1;
		}
				
		public int cancelRegistrations(int registrationId) throws ClassNotFoundException {

		    String selectQuery = "SELECT EVENT_ID FROM REGISTRATION WHERE REGISTRATION_ID = ?";
		    String updateQuery = "UPDATE REGISTRATION SET REGISTRATION_STATUS = 'CANCELLED' WHERE REGISTRATION_ID = ?";

		    try (Connection conn = DBconnection.connect()) {

		        // Get EVENT_ID
		        try (PreparedStatement psSelect = conn.prepareStatement(selectQuery)) {
		            psSelect.setInt(1, registrationId);

		            try (ResultSet rs = psSelect.executeQuery()) {
		                if (!rs.next()) {
		                    System.out.println("Invalid Registration ID. No record found.");
		                    return -1;
		                }

		                int eventId = rs.getInt("EVENT_ID");

		                // Cancel registration
		                try (PreparedStatement psUpdate = conn.prepareStatement(updateQuery)) {
		                    psUpdate.setInt(1, registrationId);
		                    int rows = psUpdate.executeUpdate();

		                    if (rows == 1) {
		                        System.out.println("Registration cancelled successfully.");
		                        return eventId;   // return eventId
		                    }
		                }
		            }
		        }

		    } catch (SQLException e) {
		        System.out.println("Error while cancelling registration");
		        e.printStackTrace();
		    }

		    return -1;
		}
	public int getRegistrationCount(int eventId) throws ClassNotFoundException {
	    String query = "SELECT COUNT(*) FROM REGISTRATION WHERE EVENT_ID = ? AND REGISTRATION_STATUS = 'REGISTERED'";

	    try (Connection conn = DBconnection.connect();
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, eventId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
