package co.edu.cesde.jd.repository;

import co.edu.cesde.jd.models.Students;

import java.util.List;

public interface StudentRepository {

    Students create(Students students);

    boolean delete (long studentsId);

    boolean delete(Long studentsId);

    boolean update (Students studentsUpdate);

    Students findById(Long studentsId);

    boolean findById(String documentNUmber);

    boolean findByDocumentNumber(String documentNumber);

    List<Students> findAll();

    boolean existsById(Long studentsId);

    default boolean existsByDocumentNumber(String documentNumber) {
        return false;
    }
}
