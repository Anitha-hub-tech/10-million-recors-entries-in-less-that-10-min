import java.sql.Date;

public class Person {
    private String firstName;
    private String lastName;
    private Date dob;
    private String email;

    public Person(String firstName, String lastName, Date dob, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.email = email;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Date getDob() { return dob; }
    public String getEmail() { return email; }
}
