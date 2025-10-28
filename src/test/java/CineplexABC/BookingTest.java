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
import static org.junit.Assert.*;

@RunWith(JUnitParamsRunner.class)
public class BookingTest {

	//Test calculatePriceTestData
	 // Method to read test data from a file
    private static List<Object[]> readCalculatePriceTestDataFromFile(String filename) {
        List<Object[]> params = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String userCategory = parts[0].trim();
                String category = parts[1].trim();
                String showtimeCategory = parts[2].trim();
                String time = parts[3].trim();
                String expectedResult = parts[4].trim();
                params.add(new Object[]{userCategory, category, showtimeCategory, time, expectedResult});
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read parameters from file: " + filename);
        }
        return params;
    }

    // Provide parameters from file for testCalculatePrice
    private static List<Object[]> calculatePriceParam() {
        return readCalculatePriceTestDataFromFile("calculatePriceTestData.txt");
    }

    // Test for calculatePrice method using parameters from file
    @Test
    @Parameters(method = "calculatePriceParam")
    public void testCalculatePrice(String userCategory, String category, String showtimeCategory, String time, String expectedResult) {
        Booking booking = new Booking(1, null, null, null, 0, 0.0);

        if (expectedResult.equals("IllegalArgumentException")) {
            assertThrows(IllegalArgumentException.class, () -> booking.calculatePrice(userCategory, showtimeCategory, time, category));
        } else {
            double expectedPrice = Double.parseDouble(expectedResult);
            double actualPrice = booking.calculatePrice(userCategory, showtimeCategory, time, category);
            assertEquals(expectedPrice, actualPrice, 0.01);
        }
    }

    // Test for calculateTotalPrice method
    // Method to read test data from a file for calculateTotalPrice
    private static List<Object[]> readCalculateTotalPriceTestDataFromFile(String filename) {
        List<Object[]> params = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 9) {
                    continue; // Skip invalid lines
                }
                int adultTickets = Integer.parseInt(parts[0].trim());
                int childrenTickets = Integer.parseInt(parts[1].trim());
                int okuTickets = Integer.parseInt(parts[2].trim());
                int seniorTickets = Integer.parseInt(parts[3].trim());
                int studentTickets = Integer.parseInt(parts[4].trim());
                String showtimeCategory = parts[5].trim();
                String time = parts[6].trim();
                String category = parts[7].trim();
                String expectedResult = parts[8].trim();
                params.add(new Object[]{adultTickets, childrenTickets, okuTickets, seniorTickets, studentTickets, showtimeCategory, time, category, expectedResult});
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read parameters from file: " + filename);
        }
        return params;
    }

    // Provide parameters from file for testCalculateTotalPrice
    private static List<Object[]> calculateTotalPriceParam() {
        return readCalculateTotalPriceTestDataFromFile("calculateTotalPriceTestData.txt");
    }

    // Test for calculateTotalPrice method using parameters from file
    @Test
    @Parameters(method = "calculateTotalPriceParam")
    public void testCalculateTotalPrice(int adultTickets, int childrenTickets, int okuTickets, int seniorTickets, int studentTickets,
                                        String showtimeCategory, String time, String category, String expectedResult) {
        Booking booking = new Booking(1, null, null, null, 0, 0.0);

        if (expectedResult.equals("IllegalArgumentException")) {
            assertThrows(IllegalArgumentException.class, () -> booking.calculateTotalPrice(adultTickets, childrenTickets, okuTickets, seniorTickets, studentTickets, showtimeCategory, time, category));
        } else {
            double expectedTotalPrice = Double.parseDouble(expectedResult);
            double actualTotalPrice = booking.calculateTotalPrice(adultTickets, childrenTickets, okuTickets, seniorTickets, studentTickets, showtimeCategory, time, category);
            assertEquals(expectedTotalPrice, actualTotalPrice, 0.01);
        }
    }
}