package CineplexABC;

import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Period;

public class Member {
    private String email;
    private Date birthdate;
    private String category;

    public Member(String email, Date birthdate, String category) {
        this.email = email;
        this.birthdate = birthdate;
        this.category = category;
    }

    public int getAge() {
        // Convert birthdate (Date) to LocalDate
        LocalDate birthDate = birthdate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        // Get the current date
        LocalDate currentDate = LocalDate.now();
        // Calculate age using Period
        int age = Period.between(birthDate, currentDate).getYears();
        return age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
