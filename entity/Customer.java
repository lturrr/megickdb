package megickdb.shop.entity;

import java.time.LocalDate;

public class Customer {
    private Integer id;
    private String  fullName;
    private LocalDate birthDate;
    private String  faculty;
    private String  wizardParams;
    private String  licenseNumber;

    public Customer() {}

    public Customer(String fullName, String faculty) {
        this.fullName = fullName;
        this.faculty  = faculty;
    }

    public Integer   getId()            { return id; }
    public void      setId(Integer id)  { this.id = id; }

    public String    getFullName()                  { return fullName; }
    public void      setFullName(String fullName)   { this.fullName = fullName; }

    public LocalDate getBirthDate()                 { return birthDate; }
    public void      setBirthDate(LocalDate d)      { this.birthDate = d; }

    public String    getFaculty()                   { return faculty; }
    public void      setFaculty(String faculty)     { this.faculty = faculty; }

    public String    getWizardParams()              { return wizardParams; }
    public void      setWizardParams(String p)      { this.wizardParams = p; }

    public String    getLicenseNumber()             { return licenseNumber; }
    public void      setLicenseNumber(String ln)    { this.licenseNumber = ln; }

    @Override
    public String toString() {
        return String.format("Customer{id=%d, name='%s', faculty='%s', licence=%s}",
                id, fullName, faculty, licenseNumber);
    }
}
