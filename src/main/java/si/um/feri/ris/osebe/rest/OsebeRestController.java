package si.um.feri.ris.osebe.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import si.um.feri.ris.osebe.dao.OsebeJpaDao;
import si.um.feri.ris.osebe.vao.Oseba;
import java.util.Optional;

@RestController
public class OsebeRestController {

//    OsebeDao dao=new OsebeDao();

    @Autowired
    OsebeJpaDao dao;

    @GetMapping("/osebe")
    public Iterable<Oseba> getAll() {
        return dao.findAll();
    }

    @GetMapping("/osebe/{email}")
    public Optional<Oseba> findById(@PathVariable("email") String id) {
        return dao.findById(id);
    }

    @PostMapping("/oseba")
    public void addNew(Oseba oseba) {
        dao.save(oseba);
    }

}
