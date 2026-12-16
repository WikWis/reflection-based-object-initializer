package pl.wisnia.reflection.initializer.user;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class User {

    protected String name;
    protected String surname;
    protected LocalDate birthDay;

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDay(String birthDay) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        this.birthDay = LocalDate.parse(birthDay, formatter);
    }

    @Override
    public String toString() {
        return "User {" +
                "name='" + this.name + '\'' +
                ", surname='" + this.surname + '\'' +
                ", birthDay=" + this.birthDay +
                '}';
    }
}
