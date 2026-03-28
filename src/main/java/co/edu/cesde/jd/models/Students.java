package co.edu.cesde.jd.models;

public class Students extends Person{

    private long StudentId;



    private String birthDay;
    public Students(long l, String number, String id, String maria, String londoño, boolean b){
        super();
    }

    public Students(Long userId, String code, String documentNumber, String firstName, String lastName, Boolean status, String birthDay) {
        super(userId, code, documentNumber, firstName, lastName, status);
        this.birthDay = birthDay;
    }

    public String getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }
    @Override
    public String toString(){
        return "Student= " + super.toString() +
                "StudentBirthDate= " + birthDay + '\'';
    }

    public void getStudentId(long l) {
    }

    public void add(Students students) {
    }

    public boolean remove(Students students) {
        return false;
    }

    public Long getStudentId() {
        return 0L;
    }

}
