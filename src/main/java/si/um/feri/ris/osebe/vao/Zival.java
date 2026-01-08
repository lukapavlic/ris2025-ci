package si.um.feri.ris.osebe.vao;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Zival {

    @Id
    int id;

    String ime;

    @ManyToOne
    Oseba lastnik;

//    String emailLastnika;

}
