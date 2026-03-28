package co.edu.cesde.jd.service.impl;

import co.edu.cesde.jd.models.Students;
import co.edu.cesde.jd.repository.StudentRepository;
import co.edu.cesde.jd.service.StudentService;


import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository StudentRepository;


    public StudentServiceImpl(StudentRepository studentRepository) {
        this.StudentRepository = studentRepository;
    }


    @Override
    public Students create(Students students) {
        if (isInvalidStudent(students) || StudentRepository.existsByDocumentNumber(students.getDocumentNumber()));

        return StudentRepository.create(students);
    }


    private boolean isInvalidStudent(Students students) {
        return students == null

                || !isNotBlank(students.getCode())
                || !isNotBlank(students.getDocumentNumber())
                || !isNotBlank(students.getFirstName())
                || !isNotBlank(students.getLastName())
                || students.getStatus() == null;
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }



    @Override
    public boolean delete(long studentsId) {
        return false;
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
    public List<Students> findAll() {
        return List.of();
    }


    }

