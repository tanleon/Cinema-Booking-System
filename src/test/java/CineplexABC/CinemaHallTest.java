package CineplexABC;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

@RunWith(JUnitParamsRunner.class)
public class CinemaHallTest {

    // Test for status updates based on available seats statusTestData.txt
    // Method to read test data from a file
    private List<Object[]> readStatusTestDataFromFile(String filename) {
        List<Object[]> params = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int availableSeats = Integer.parseInt(parts[0].trim());
                String expectedStatus = parts[1].trim();
                params.add(new Object[]{availableSeats, expectedStatus});
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read parameters from file: " + filename);
        }
        return params;
    }

    // Method to provide parameters for the status update test
    private List<Object[]> statusUpdateParam() {
        return readStatusTestDataFromFile("statusTestData.txt");
    }

    // Test for status updates based on available seats, using parameters from file
    @Test
    @Parameters(method = "statusUpdateParam")
    public void testStatusUpdates(int availableSeats, String expectedStatus) {
        CinemaHall cinemaHall = new CinemaHall(1, 120);  // Use valid hall number 1, 120 total seats
        cinemaHall.setAvailableSeats(availableSeats);
        cinemaHall.updateStatus();
        assertEquals(expectedStatus, cinemaHall.getStatus());
    }

    // Test for handling invalid available seats (negative value)
    @Test
    public void testNegativeAvailableSeats() {
        CinemaHall cinemaHall = new CinemaHall(1, 120);  // Use valid hall number 1, 120 total seats
        assertThrows(IllegalArgumentException.class, () -> cinemaHall.setAvailableSeats(-1));
    }

    // Method to read test data from a file for booking seats
    private static List<Object[]> readBookingSeatTestDataFromFile(String filename) {
        List<Object[]> params = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int seatsToBook = Integer.parseInt(parts[0].trim());
                int initialAvailableSeats = Integer.parseInt(parts[1].trim());
                boolean expectedResult = Boolean.parseBoolean(parts[2].trim());
                int expectedAvailableSeats = Integer.parseInt(parts[3].trim());
                params.add(new Object[]{seatsToBook, initialAvailableSeats, expectedResult, expectedAvailableSeats});
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read parameters from file: " + filename);
        }
        return params;
    }

    // Method to provide parameters for the booking seat test
    private List<Object[]> bookingSeatParam() {
        return readBookingSeatTestDataFromFile("bookingSeatTestData.txt");
    }

    // Test for booking seats using parameters from file
    @Test
    @Parameters(method = "bookingSeatParam")
    public void testBookingSeat(int seatsToBook, int initialAvailableSeats, boolean expectedResult, int expectedAvailableSeats) {
        CinemaHall cinemaHall = new CinemaHall(1, initialAvailableSeats); // Use valid hall number 1
        if (expectedResult) {
            assertTrue(cinemaHall.bookSeats(seatsToBook));
            assertEquals(expectedAvailableSeats, cinemaHall.getAvailableSeats());
        } else {
            assertThrows(IllegalArgumentException.class, () -> cinemaHall.bookSeats(seatsToBook));
            assertEquals(initialAvailableSeats, cinemaHall.getAvailableSeats());
        }
    }

    // Test for handling invalid seat requests during booking  invalidSeatRequestTestData
    // Method to read test data from a file
    private static List<Object[]> readTestDataFromFile(String filename) {
        List<Object[]> params = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Object[] paramArray = new Object[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    String trimmed = parts[i].trim();
                    if (trimmed.equalsIgnoreCase("true") || trimmed.equalsIgnoreCase("false")) {
                        paramArray[i] = Boolean.parseBoolean(trimmed);
                    } else {
                        try {
                            paramArray[i] = Integer.parseInt(trimmed);
                        } catch (NumberFormatException e) {
                            paramArray[i] = trimmed;
                        }
                    }
                }
                params.add(paramArray);
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read parameters from file: " + filename);
        }
        return params;
    }

    // Test for handling invalid seat requests during booking
    @Test
    @Parameters(method = "invalidSeatRequestParam")
    public void testInvalidSeatRequest(int seatsToBook) {
        CinemaHall cinemaHall = new CinemaHall(1, 120);  // Use valid hall number 1, 120 total seats
        assertThrows(IllegalArgumentException.class, () -> cinemaHall.bookSeats(seatsToBook));
    }

    // Provide parameters from file for testInvalidSeatRequest
    private static List<Object[]> invalidSeatRequestParam() {
        return readTestDataFromFile("invalidSeatRequestTestData.txt");
    }

    // Test for releasing seats with data from file
    @Test
    @Parameters(method = "releaseSeatParam")
    public void testReleaseSeats(int seatsToRelease, int initialBookedSeats, boolean expectedResult, int expectedAvailableSeats) {
        CinemaHall cinemaHall = new CinemaHall(1, 120);  // Use valid hall number 1, 120 total seats
        cinemaHall.bookSeats(initialBookedSeats);  // Book initial seats
        if (expectedResult) {
            cinemaHall.releaseSeats(seatsToRelease);
            assertEquals(expectedAvailableSeats, cinemaHall.getAvailableSeats());
        } else {
            assertThrows(IllegalArgumentException.class, () -> cinemaHall.releaseSeats(seatsToRelease));
            assertEquals(120 - initialBookedSeats, cinemaHall.getAvailableSeats());
        }
    }

    // Provide parameters from file for testReleaseSeats
    private static List<Object[]> releaseSeatParam() {
        return readTestDataFromFile("releaseSeatTestData.txt");
    }

    // Test for handling invalid seat releases with data from file
    @Test
    @Parameters(method = "invalidSeatReleaseParam")
    public void testInvalidSeatRelease(int seatsToRelease) {
        CinemaHall cinemaHall = new CinemaHall(1, 120);  // Use valid hall number 1, 120 total seats
        cinemaHall.bookSeats(60);  // Book 60 seats
        assertThrows(IllegalArgumentException.class, () -> cinemaHall.releaseSeats(seatsToRelease));
    }

    // Provide parameters from file for testInvalidSeatRelease
    private static List<Object[]> invalidSeatReleaseParam() {
        return readTestDataFromFile("invalidSeatReleaseTestData.txt");
    }
}