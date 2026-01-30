package EventRegistrationPackage;
import java.io.IOException;
import java.util.Scanner;
/*Menu:
 * 1. Create Event
 * 2. Add Registration
 * 3. View Registrations
 * 4. Cancel Registrations
 * 5. Mark Attendance
 * 		1. Mark present
 * 		2. Mark absent
 * 6. View Event
 * 7. Mark Event as Completed
 * 8. Exit*/
public class menu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EventDAO eventDAO = new EventDAO();
		RegistrationDAO regDAO = new RegistrationDAO();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Menu: "
				+ "\n1. Create Event"
				+"\n2. Add Registration"
				+"\n3. View Registrations"
				+"\n4. Cancel Registration"
				+"\n5. Mark Attendance"
				+"\n6. View Event Details"
				+"\n7. Mark Event as Completed"
				+"\n8.Exit");
		int choice;
		
		try {
			while(true) {
				System.out.println("Enter your choice: ");
				if (sc.hasNextInt()) { choice = sc.nextInt();}       // Check input for choice
				else {throw new IOException("Invalid Input type");}
				
				if (choice==1) { // Create Event
					try {
				        sc.nextLine(); // clear buffer

				        // Event Name
				        System.out.print("Enter Event Name: ");
				        String eventName = sc.nextLine().trim();
				        if (eventName.isEmpty()) {
				            throw new IllegalArgumentException("Event name cannot be empty");
				        }

				        // Event Type
				        System.out.print("Enter Event Type (SEMINAR/WORKSHOP/COMPETITION/WEBINAR/MEETUP/TRAINING): ");
				        String eventType = sc.next().toUpperCase();

				        if (!(eventType.equals("SEMINAR") || eventType.equals("WORKSHOP") ||
				              eventType.equals("COMPETITION") || eventType.equals("WEBINAR") ||
				              eventType.equals("MEETUP") || eventType.equals("TRAINING"))) {
				            throw new IllegalArgumentException("Invalid event type");
				        }

				        // Date
				        System.out.print("Enter Event Date (yyyy-mm-dd): ");
				        String dateInput = sc.next();

				        java.sql.Date eventDate;
				        try {
				            eventDate = java.sql.Date.valueOf(dateInput);
				        } catch (IllegalArgumentException e) {
				            throw new IllegalArgumentException("Invalid date format");
				        }

				        // Location
				        sc.nextLine(); // clear buffer
				        System.out.print("Enter Location: ");
				        String location = sc.nextLine().trim();
				        if (location.isEmpty()) {
				            throw new IllegalArgumentException("Location cannot be empty");
				        }

				        // Capacity
				        System.out.print("Enter Capacity: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Capacity must be a number");
				        }
				        int capacity = sc.nextInt();
				        if (capacity <= 0) {
				            throw new IllegalArgumentException("Capacity must be greater than 0");
				        }

				        // Fees
				        System.out.print("Enter Fees: ");
				        if (!sc.hasNextDouble()) {
				            throw new IllegalArgumentException("Fees must be a number");
				        }
				        double fees = sc.nextDouble();
				        if (fees < 0) {
				            throw new IllegalArgumentException("Fees cannot be negative");
				        }

				        // Create event call
				        long eventId = eventDAO.createEvent(
				                eventName,
				                eventType,
				                eventDate,
				                location,
				                capacity,
				                fees
				        );

				        if (eventId > 0) {
				            System.out.println("Event created successfully!");
				            System.out.println("Generated Event ID: " + eventId);
				        } else {
				            System.out.println("Failed to create event");
				        }
				        

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine(); // recover scanner state
				    }
				

						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
					
					
				}
				else if(choice==2) {  // Add Registration
					try {
				        System.out.print("Enter Event ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Event ID must be a number");
				        }
				        int eventId = sc.nextInt();

				        if (!eventDAO.checkEventID(eventId)) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }

				        sc.nextLine(); // clear buffer
				        int capacity = eventDAO.getEventCapacityById(eventId);

				        int currentCount = regDAO.getRegistrationCount(eventId);

				        if (capacity == -1) {
				            System.out.println("Invalid Event ID.");
				            continue;
				        }

				        if (currentCount >= capacity) {
				            System.out.println("Registration closed! Event is already full.");
				            continue;
				        }

				        // Proceed with registration
				        System.out.println("Seats available: " + (capacity - currentCount));

				        System.out.print("Enter Participant Name: ");
				        String name = sc.nextLine().trim();
				        if (name.isEmpty()) {
				            throw new IllegalArgumentException("Name cannot be empty");
				        }

				        System.out.print("Enter Participant Email: ");
				        String email = sc.nextLine().trim();
				        if (email.isEmpty()) {
				            throw new IllegalArgumentException("Email cannot be empty");
				        }
				        if (!email.contains("@") || !email.contains(".")) {
				            throw new IllegalArgumentException("Invalid email format");
				        }

				        long regId = regDAO.registerParticipant(eventId, name, email);

				        if (regId > 0) {
				            System.out.println("Registration successful!");
				            System.out.println("Registration ID: " + regId);
				        } else {
				            System.out.println("Failed to register participant.");
				        }

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }

						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
					
				}
				else if (choice==3) {  // View Registrations
					try {
				        System.out.print("Enter Event ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Event ID must be a number");
				        }
				        int eventId = sc.nextInt();

				        if (!eventDAO.checkEventID(eventId)) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }
				        String eventName = eventDAO.getEventNameById(eventId);

				        if (eventName == null) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }

				        System.out.println("Selected Event: " + eventName);

				        System.out.println("\n-----------------------------------------------------------------------------------------------");
				        System.out.printf("%-15s %-20s %-30s %-15s%n",
				                "REG_ID", "NAME", "EMAIL", "ATTENDANCE");
				        System.out.println("-----------------------------------------------------------------------------------------------");


				        regDAO.viewRegistrations(eventId);

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }

						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
					
				}
				else if (choice==4) {  // Cancel Registration
					try {
				        System.out.print("Enter Registration ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Registration ID must be a number");
				        }
				        int regId = sc.nextInt();

				        int eventId = regDAO.cancelRegistrations(regId);
				        if (eventId != -1) {
				            System.out.println("Cancellation processed successfully.");
				        }


				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }
						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
					
				}
				else if (choice==5) {  // Mark Attendance
					try {
				        System.out.println("1. Mark Present");
				        System.out.println("2. Mark Absent");
				        System.out.print("Enter choice: ");

				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Invalid input");
				        }
				        int attChoice = sc.nextInt();

				        System.out.print("Enter Registration ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Registration ID must be a number");
				        }
				        int regId = sc.nextInt();

				        int rows = -1;

				        if (attChoice == 1) {
				            rows = regDAO.markPresent(regId);
				        } else if (attChoice == 2) {
				            rows = regDAO.markAbsent(regId);
				        } else {
				            System.out.println("Invalid attendance choice");
				            continue;
				        }

				        if (rows > 0) {
				            System.out.println("Attendance updated successfully.");
				        } else {
				            System.out.println("Failed to update attendance.");
				        }

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }

						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
				}
				else if(choice == 6) {
					try {
				        System.out.print("Enter Event ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Event ID must be a number");
				        }
				        int eventId = sc.nextInt();

				        if (!eventDAO.checkEventID(eventId)) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }
				        String eventName = eventDAO.getEventNameById(eventId);

				        if (eventName == null) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }

				        System.out.println("Selected Event: " + eventName);

				        System.out.println("\n------------------------------------------------------------------------------------------------------------------------------------");
				        System.out.printf("%-10s %-25s %-20s %-12s %-25s %-10s %-10s %-15s%n",
				        		"EVENT_ID", "EVENT_NAME", "EVENT_TYPE", "EVENT_DATE", "LOCATION", "CAPACITY", "FEES", "EVENT_STATUS");
				        System.out.println("------------------------------------------------------------------------------------------------------------------------------------");


				        eventDAO.getEventDetailsById(eventId);
				        System.out.println("------------------------------------------------------------------------------------------------------------------------------------\n");
				        int capacity = eventDAO.getEventCapacityById(eventId);
				        int currentCount = regDAO.getRegistrationCount(eventId);
				        int availableSeats = capacity - currentCount;
				        System.out.println("\nAvailable Seats: "+availableSeats);
				        System.out.println("------------------------------------------------------------------------------------------------------------------------------------");
				        

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }

						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
					
				}
				else if (choice ==7) {  // Mark Event as Completed
					try {
				        System.out.print("Enter Event ID: ");
				        if (!sc.hasNextInt()) {
				            throw new IllegalArgumentException("Event ID must be a number");
				        }
				        int eventId = sc.nextInt();

				        if (!eventDAO.checkEventID(eventId)) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }
				        String eventName = eventDAO.getEventNameById(eventId);

				        if (eventName == null) {
				            System.out.println("Invalid Event ID. Event does not exist.");
				            continue;
				        }

				        System.out.println("Selected Event: " + eventName);


				        int rows = eventDAO.markCompleted(eventId);

				        if (rows > 0) {
				            regDAO.markRemainingAbsent(eventId);
				            System.out.println("Event marked as COMPLETED.");
				            System.out.println("Remaining participants marked ABSENT.");
				        } else {
				            System.out.println("Failed to mark event as completed.");
				        }

				    } catch (Exception e) {
				        System.out.println("Error: " + e.getMessage());
				        sc.nextLine();
				    }
						System.out.println("Menu: "
								+ "\n1. Create Event"
								+"\n2. Add Registration"
								+"\n3. View Registrations"
								+"\n4. Cancel Registration"
								+"\n5. Mark Attendance"
								+"\n6. View Event Details"
								+"\n7. Mark Event as Completed"
								+"\n8.Exit");
				}
				else if (choice == 8) {
					System.out.println("Exiting the program....");
					break;
				}
				else {
					System.out.println("Please enter a valid input");
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			sc.close();
			System.out.println("Program has ended.");
		}
		

	}

}
