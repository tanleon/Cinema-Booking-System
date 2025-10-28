package CineplexABC;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.*;

@RunWith(JUnitParamsRunner.class)
public class ShowtimeTest {
    private Movie movie;
    private CinemaHall hall;

    @Before
    public void setUp() {
        movie = new Movie("Test Movie", "Normal");
        hall = new CinemaHall(1, 100);
    }

    @Test
    @Parameters(method = "determineShowtimeCategoryParams")
    public void testDetermineShowtimeCategory(String date, String time, String expectedCategory) {
        Showtime showtime = new Showtime(movie, date, time, hall);
        assertEquals(expectedCategory, showtime.getShowtimeCategory());
    }

    @Test
    @Parameters(method = "isPublicHolidayParams")
    public void testIsPublicHoliday(String date, boolean isHoliday) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date parsedDate = sdf.parse(date);
            Showtime showtime = new Showtime(movie, date, "00:00", hall);
            assertEquals(isHoliday, showtime.isPublicHoliday(parsedDate));
        } catch (ParseException e) {
            fail("Date parsing failed");
        }
    }

    @Test
    @Parameters(method = "invalidDetermineShowtimeCategoryParams")
    public void testDetermineShowtimeCategory_InvalidDateFormat(String date, String time) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Showtime(movie, date, time, hall);
        });
    }

    private List<Object[]> determineShowtimeCategoryParams() throws IOException {
        return loadTestDataFromFile("showtimeCategoryTestData.txt");
    }

    private List<Object[]> isPublicHolidayParams() throws IOException {
        return loadTestDataFromFile("isPublicHolidayTestData.txt");
    }

    private List<Object[]> invalidDetermineShowtimeCategoryParams() throws IOException {
        return loadTestDataFromFile("invalidShowtimeCategoryTestData.txt");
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
