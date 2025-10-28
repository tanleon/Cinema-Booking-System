package CineplexABC;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import CineplexABC.ShowtimeTest;
import CineplexABC.CinemaHallTest;
import CineplexABC.BookingTest;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.InOrder;
import static junitparams.JUnitParamsRunner.$;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.anyList;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.inOrder;


@RunWith(JUnitParamsRunner.class)
public class CinemaIntegrationTest {

  private CinemaHall cinemaHall;
    private Movie movie;
    private Showtime showtime;
    private Booking booking;

    @Before
    public void setUp() {
        movie = new Movie("Test Movie", "Normal");
        cinemaHall = new CinemaHall(1, 100); // Initialize a cinema hall with 100 seats
        showtime = new Showtime(movie, "2024-09-01", "18:00", cinemaHall); // Set a showtime for the movie
        booking = new Booking(1, null, movie, showtime, 0, 0.0); // Initialize a booking
    }

   
    // Integration Test: Calculate Price Scenarios
    @Test
    @Parameters(method = "calculatePriceParam")
    public void testCalculatePrice(String userCategory, String category, String showtimeCategory, String time, String expectedResult) {
        if (expectedResult.equals("IllegalArgumentException")) {
            assertThrows(IllegalArgumentException.class, () -> booking.calculatePrice(userCategory, showtimeCategory, time, category));
        } else {
            double expectedPrice = Double.parseDouble(expectedResult);
            double actualPrice = booking.calculatePrice(userCategory, showtimeCategory, time, category);
            assertEquals(expectedPrice, actualPrice, 0.01);
        }
    }

    // Integration Test: Showtime Category Determination
    @Test
    @Parameters(method = "determineShowtimeCategoryParams")
    public void testDetermineShowtimeCategory(String date, String time, String expectedCategory) {
        Showtime showtime = new Showtime(movie, date, time, cinemaHall);
        assertEquals(expectedCategory, showtime.getShowtimeCategory());
    }

    @Test
    @Parameters(method = "isPublicHolidayParams")
    public void testIsPublicHoliday(String date, boolean isHoliday) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date parsedDate = sdf.parse(date);
            Showtime showtime = new Showtime(movie, date, "00:00", cinemaHall);
            assertEquals(isHoliday, showtime.isPublicHoliday(parsedDate));
        } catch (ParseException e) {
            fail("Date parsing failed");
        }
    }

    // Helper method: Load data for calculatePrice test
    private static List<Object[]> calculatePriceParam() {
        return readCalculatePriceTestDataFromFile("calculatePriceTestData.txt");
    }

    // Helper method: Load data for showtime category determination
    private List<Object[]> determineShowtimeCategoryParams() throws IOException {
        return loadTestDataFromFile("showtimeCategoryTestData.txt");
    }

    // Helper method: Load data for public holiday determination
    private List<Object[]> isPublicHolidayParams() throws IOException {
        return loadTestDataFromFile("isPublicHolidayTestData.txt");
    }

    // File reading utility methods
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

    private List<Object[]> loadTestDataFromFile(String filename) throws IOException {
        List<Object[]> params = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",\\s*");
            Object[] paramSet = new Object[parts.length];
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].equalsIgnoreCase("true") || parts[i].equalsIgnoreCase("false")) {
                    paramSet[i] = Boolean.parseBoolean(parts[i]);
                } else {
                    paramSet[i] = parts[i];
                }
            }
            params.add(paramSet);
        }
        reader.close();
        return params;
    }
}