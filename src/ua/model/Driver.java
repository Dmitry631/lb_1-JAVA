package ua.model;

import ua.util.Utils;

import java.util.Objects;

//public record Driver(String firstName, String lastName, String licenseNumber){ }
public class Driver {
    private String firstName;
    private String lastName;
    private String licenseNumber;

    public Driver(String firstName, String lastName, String licenseNumber){
        setFirstName(firstName);
        setLastName(lastName);
        setLicenseNumber(licenseNumber);
    }

    public static Driver createDriver(String firstName, String lastName, String licenseNumber){
        return new Driver(firstName, lastName, licenseNumber);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setFirstName(String firstName) {
        if(!Utils.checkNamedData(firstName))
            throw new IllegalArgumentException("Incorrect name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if(!Utils.checkNamedData(lastName))
            throw new IllegalArgumentException("Incorrect surname");
        this.lastName = lastName;
    }

    public void setLicenseNumber(String licenseNumber) {
        if(!Utils.checkString(licenseNumber))
            throw new IllegalArgumentException("Empty licenseNumber");
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Driver driver = (Driver) o;
        return Objects.equals(licenseNumber, driver.licenseNumber);
//        return Objects.equals(firstName, driver.firstName) && Objects.equals(lastName, driver.lastName) && Objects.equals(licenseNumber, driver.licenseNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, licenseNumber);
    }


}
