package trgovina.main;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import trgovina.model.Racun;
import trgovina.services.PlacanjeService;
import trgovina.services.ProdavnicaInventarService;
import trgovina.services.ProdavnicaKupacService;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

@SpringBootTest
class RacunTest {

    @MockitoBean
    private ProdavnicaInventarService inventarService;

    @MockitoBean
    private ProdavnicaKupacService kupacService;

    @MockitoBean
    private ProdavnicaKupacService lojalnostService;


    @MockitoBean
    private PlacanjeService placanjeService;

    @Autowired
    private Prodavnica prodavnica;


    @Test
    void testRacun_nijeZatvoren(){
        Racun racun = new Racun("12345", LocalDate.of(2026,5,6));
        racun.setKupacId(5); // nije zatvoren

        assertNull(prodavnica.izdajRacun(racun));

        verifyNoInteractions(inventarService, kupacService, lojalnostService);
    }


	

	
	

	


}
