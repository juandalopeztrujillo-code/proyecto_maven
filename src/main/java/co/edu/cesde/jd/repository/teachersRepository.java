package co.edu.cesde.jd.repository;

import co.edu.cesde.jd.models.Students;
import co.edu.cesde.jd.models.Teachers;

import java.util.List;

public interface teachersRepository {

    Teachers create(Teachers teachers);

    boolean delete (long teachersId);

    boolean update (Teachers teachersUpdate);

    boolean findById(Long teachersId);

    boolean findByDocumentNumber(String documentNumber);

    List<Teachers> findAll();

    boolean existsByDocumentNumber(String documentNumber);
}
