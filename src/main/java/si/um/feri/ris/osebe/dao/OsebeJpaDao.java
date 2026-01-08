package si.um.feri.ris.osebe.dao;

import org.springframework.data.repository.CrudRepository;
import si.um.feri.ris.osebe.vao.Oseba;

public interface OsebeJpaDao extends CrudRepository<Oseba, String> {

}
