package com.carental.models;

public class Customer {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String licenseNumber;
    private long licenseExpiry;
    private String licenseCountry;
    private int age;
    private String status; // active, inactive, blocked
    private long registrationDate;

    public Customer() {}

    public Customer(String firstName, String lastName, String email, String phone, 
                   String address, String licenseNumber, long licenseExpiry, String licenseCountry, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.licenseNumber = licenseNumber;
        this.licenseExpiry = licenseExpiry;
        this.licenseCountry = licenseCountry;
        this.age = age;
        this.status = "active";
        this.registrationDate = System.currentTimeMillis();
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return firstName + " " + lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public long getLicenseExpiry() { return licenseExpiry; }
    public void setLicenseExpiry(long licenseExpiry) { this.licenseExpiry = licenseExpiry; }

    public String getLicenseCountry() { return licenseCountry; }
    public void setLicenseCountry(String licenseCountry) { this.licenseCountry = licenseCountry; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public long getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(long registrationDate) { this.registrationDate = registrationDate; }

    public boolean isLicenseValid() {
        return licenseExpiry > System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return getFullName() + " (" + phone + ")";
    }
}
