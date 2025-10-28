package CineplexABC;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Showtime {
    private Movie movie;
    private String date; // Raw date string for reference
    private String time;
    private CinemaHall hall;
    private String showtimeCategory; 

    // Set of public holidays for reference
    private static final Set<Date> PUBLIC_HOLIDAYS = new HashSet<>();

    static {
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.AUGUST, 31); // Merdeka Day (Public Holiday & Weekend)
        PUBLIC_HOLIDAYS.add(cal.getTime());
        cal.set(2024, Calendar.SEPTEMBER, 16); // Malaysia Day (Public Holiday & Weekday)
        PUBLIC_HOLIDAYS.add(cal.getTime());
        cal.set(2024, Calendar.DECEMBER, 25); // Christmas Day (Public Holiday & Wednesday)
        PUBLIC_HOLIDAYS.add(cal.getTime());
    }

    public Showtime(Movie movie, String date, String time, CinemaHall hall) {
        this.movie = movie;
        this.time = time;
        this.hall = hall;

        // Validate date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);
        try {
            this.date = date; // Assigning the raw string for later use
            dateFormat.parse(date); // Parse to validate
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format: " + date);
        }

        this.showtimeCategory = determineShowtimeCategory(); // Initialize showtimeCategory
    }

    public Movie getMovie() {
        return movie;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public CinemaHall getHall() {
        return hall;
    }

    public String getShowtimeCategory() {
        return showtimeCategory;
    }

    public Date getShowtimeDate() {
        // Parse the date string to a Date object
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return dateFormat.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String determineShowtimeCategory() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getShowtimeDate());
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

        boolean isPublicHoliday = isPublicHoliday(getShowtimeDate());
        boolean isWeekend = (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY);
        boolean isWednesday = (dayOfWeek == Calendar.WEDNESDAY);

        // Determine the showtime category based on the day of the week
        if (isPublicHoliday) {
            if (isWednesday) {
                return "Public Holiday & Wednesday";
            }
            if (isWeekend) {
                return "Public Holiday & Weekend";
            }
            return "Public Holiday & Weekday";
        }
        
        if (isWednesday) {
            return "Wednesday";
        }

        if (isWeekend) {
            return "Weekend";
        }

        return "Weekday (excluding Wednesday)"; //
    }

    boolean isPublicHoliday(Date date) {
        Calendar cal1 = Calendar.getInstance();
        for (Date holiday : PUBLIC_HOLIDAYS) {
            Calendar cal2 = Calendar.getInstance();
            cal1.setTime(date);
            cal2.setTime(holiday);
            if (cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH) &&
                cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH) &&
                cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)) {
                return true;
            }
        }
        return false;
    }

}
