package co.edu.cesde.jd.service;

import co.edu.cesde.jd.models.Students;

import java.util.List;

public interface StudentService {

    Students create(Students students);

    boolean delete (long studentsId);

    boolean update (Students studentsUpdate);

    Students findById(Long studentsId);

    List<Students> findAll();






}
