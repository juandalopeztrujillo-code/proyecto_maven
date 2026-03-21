package co.edu.cesde.jd.repository.impl;

import co.edu.cesde.jd.models.Students;
import co.edu.cesde.jd.repository.studentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemory implements studentRepository {

    private List<Students> students;
    private long nextStudentId;
    private Object ArrayList;

    public StudentRepositoryInMemory() {
        this.students = new ArrayList<>();
        this.nextStudentId = 1L;
    }

    @Override
    public Students create(Students students) {
        if (students == null) {
            return null;
        }
        if (findByDocumentNumber(students.getDocumentNumber())) {
            return null;
        }
        students.getStudentId(nextStudentId++);
        students.add(students);
        return students;
    }

    @Override
    public boolean delete(long studentsId) {
        return false;
    }


    @Override
    public boolean delete(Long studentsId) {
        if(studentsId == null){
        return false;
        }

        Students students = findById(studentsId);
        if(students == null) {
            return false;
        }
        return students.remove(students);
    }

    @Override
    public boolean update(Students studentsUpdate) {
        return false;
    }

    @Override
    public Students findById(Long studentsId) {
        return null;
    }

    @Override
    public boolean findById(String documentNUmber) {
        if (documentNUmber == null || documentNUmber.isBlank()) {
            return false;
        }
        for (Students students : students) {
            if (students.getDocumentNumber().equals(documentNUmber)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean findByDocumentNumber(String documentNumber) {
        return false;
    }

    @Override
    public List<Students> findAll() {
        return new  ArrayList<>(students);
    }

    @Override
    public boolean existsById(Long studentsId) {
        if (studentsId == null || studentsId < 0L) {
            return false;
        }
        for (Students students : students){
            if(studentsId.equals(students.getStudentId())){
                return true;
            }
            }
        return false;
    }

    }

