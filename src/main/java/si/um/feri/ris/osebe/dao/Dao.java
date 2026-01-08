package si.um.feri.ris.osebe.dao;

import si.um.feri.ris.osebe.vao.Oseba;

public interface Dao {

    void save(Oseba oseba);

    Iterable<Oseba> getAll();

    Oseba findById(String email);

}
