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


	

	
	

	
	/*

	@Test
	void testRacunBezTipaKupca() {
	
		String racunId = kupacService.zatvoriRacun(kupac);
		
		
		RacunDTO racun = prodavnica.izdajRacun(kupac, racunId);
		
		assertEquals(1220, racun.getUkupnaCenaBezPdv());
		assertEquals(1464, racun.getUkupnaCenaSaPdv());
		assertEquals(1464, racun.getUkupnaCenaSaPopustom());		
	}
	
	// za vezbu uraditi sa nekim tipom kupca koji ima popust
	
	@Test
	void testSlanjeRacuna() {	
		EmailService emailService = mock(EmailService.class);
		kupacService.setEmailService(emailService);
		when(emailService.sendEmail(any(), any(), any())).thenReturn(true);
		
		String racunId = kupacService.zatvoriRacun(kupac);
		
		boolean ok = kupacService.posaljiRacun(kupac, racunId);
		
		assertTrue(ok);
		verify(emailService).sendEmail(eq(kupac.getEmail()), any(), any());  // proveravamo samo prvi argument, druga dva zanemarujemo		
	}
	
	// ovo mogu student sami da probaju
	// ako racun nije zatvoren ne moze da se kreira racun i posalje
	// proveriti da nije pozvano slanje
	@Test
	void testSlanjeRacunaNijeZatvorenRacun() {	
		EmailService emailService = mock(EmailService.class);
		kupacService.setEmailService(emailService);
		when(emailService.sendEmail(any(), any(), any())).thenReturn(true);
	
	
		boolean ok = kupacService.posaljiRacun(kupac, kupacService.getAktivniRacuni().get(kupac).getRacunId());
		
		assertFalse(ok);		
		verify(emailService, never()).sendEmail(eq(kupac.getEmail()), any(), any());  // proveravamo samo prvi argument, druga dva zanemarujemo		
	}
	
	
	// ilustracija za Argument capture
	
	@Test
	void testSlanjeRacunaArgumenti() {	
		EmailService emailService = mock(EmailService.class);
		kupacService.setEmailService(emailService);
		when(emailService.sendEmail(any(), any(), any())).thenReturn(true);
		String racunId = kupacService.zatvoriRacun(kupac);
		ArgumentCaptor<String> acString = ArgumentCaptor.forClass(String.class);  
		
		
		kupacService.posaljiRacun(kupac, racunId);
		
		verify(emailService).sendEmail(eq(kupac.getEmail()), acString.capture(), any());  // hvatamo vrednost argumenta 
		assertEquals("Racun "+racunId,acString.getValue());
	}
	*/

}
