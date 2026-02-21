package co.edu.cesde.jd.models;

public class Person {

    Long userId;
    String code;
    String DocumentNumber;
    String FirstName;
    String LastName;
    Boolean status;

    public Long getUserId() {
        return userId;
    }

    public Person() {
    }

    public Person(Long userId, String code, String documentNumber, String firstName, String lastName, Boolean status) {
        this.userId = userId;
        this.code = code;
        DocumentNumber = documentNumber;
        FirstName = firstName;
        LastName = lastName;
        this.status = status;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDocumentNumber() {
        return DocumentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        DocumentNumber = documentNumber;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
