package si.um.feri.ris.osebe;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import si.um.feri.ris.osebe.dao.OsebeJpaDao;
import si.um.feri.ris.osebe.rest.OsebeRestController;
import si.um.feri.ris.osebe.vao.Oseba;

@SpringBootTest
class OsebeApplicationTests {

	@Autowired
    OsebeJpaDao osebaRepository;

	@Autowired
    OsebeRestController controller;

    @Autowired
    private OsebeRestController osebeController;

	@BeforeEach
	void init() {
		osebaRepository.deleteAll();
	}

	@Test
	void contextLoads() {
		Oseba oseba = new Oseba("Miško","Kranjec","misko@email.si");
		osebaRepository.save(oseba);
		Assertions.assertEquals(1,osebaRepository.count());
	}

	@Test
	void restTest() {
		Assertions.assertEquals(0,osebaRepository.count());
		osebeController.addNew(new Oseba("Ime","Priimek","ime.priimek@mail.com"));
		Assertions.assertEquals(1,osebaRepository.count());
	}

}
