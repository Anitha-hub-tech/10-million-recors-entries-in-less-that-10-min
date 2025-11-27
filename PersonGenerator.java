import com.github.javafaker.Faker;
import java.sql.Date;
import java.time.ZoneId;
import java.util.Locale;

public class PersonGenerator {
    private static final Faker faker = new Faker(new Locale("en-US"));

    public static Person generatePerson() {
        java.util.Date birthday = faker.date().birthday(18, 70);
        Date dob = new Date(birthday.toInstant().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        return new Person(firstName, lastName, dob, email);
    }
}
