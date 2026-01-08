package si.um.feri.ris.osebe.dao;

import si.um.feri.ris.osebe.vao.Oseba;
import java.util.ArrayList;
import java.util.List;

public class OsebeDao implements Dao {

    private List<Oseba> all;
    public OsebeDao() {
        all = new ArrayList<Oseba>();
    }

    @Override
    public void save(Oseba oseba) {
        all.add(oseba);
    }

    @Override
    public Iterable<Oseba> getAll() {
        return all;
    }

    @Override
    public Oseba findById(String email) {
        for (Oseba oseba : all) {
            if (oseba.getEmail().equals(email)) {
                return oseba;
            }
        }
        return null;
    }

}
