package trgovina.serviceconsumers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;


import trgovina.dtos.*;

@RestController
public class KupacServiceConsumer {

	private final RestClient restClient;
	private final String kupacServiceBaseUrl;
	private final String KUPAC_URL_PATH = "/kupac";


	public KupacServiceConsumer(String kupacServiceBaseUrl) {
		this.kupacServiceBaseUrl = kupacServiceBaseUrl;
		this.restClient = RestClient.builder()
				.baseUrl(this.kupacServiceBaseUrl+KUPAC_URL_PATH)
				.build();
	}

	public KupacDTO vratiKupcaZaId(Long id) {
		return restClient.get()
				.uri("/"+String.valueOf(id))
				.retrieve()
				.body(KupacDTO.class);
	}
	
	public List<KupovinaDTO> vratiKupovineZaIdKupca(Long id) {
		return restClient.get()
				.uri("/kupovine")
				.retrieve()
				.body(new ParameterizedTypeReference<List<KupovinaDTO>>() {});
	}
	
	
	public void obrisiKupovinu(Long idKupovine) {
		restClient.delete()
				.uri("kupovine/" + idKupovine)
				.retrieve()
				.toBodilessEntity();
	}
	
	public String vratiTekuciRacunZaIdKupca(Long id) {
		return restClient.get()
				.uri("/"+id + "/tekuciracun")
				.retrieve()
				.body(String.class);
	}
	
	public List<UplataDTO> vratiStrukturuUplate(Long idKupca, double iznosZaUplatu){
		ResponseEntity<UplataDTO[]> response = restClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/strukturauplate")
						.queryParam("idKupca", idKupca)
						.queryParam("iznosZaUplatu", iznosZaUplatu)
						.build())
				.retrieve()
				.toEntity(UplataDTO[].class);

		if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
			return Arrays.asList(response.getBody());
		}
		return null;
	}
	
	public void smanjiStanjeNaRacunu(String tekuciRacun, double umanjenje) {
		restClient.put()
				.uri(uriBuilder -> uriBuilder
						.path("/smanjistanje")
						.queryParam("tekuciRacun", tekuciRacun)
						.queryParam("umanjenje", umanjenje)
						.build())
				.retrieve()
				.toBodilessEntity();
	}
	
	public void povecajStanjeNaRacunu(String tekuciRacun, double uvecanje) {
		restClient.put()
				.uri(uriBuilder -> uriBuilder
						.path("/povecajstanje")
						.queryParam("tekuciRacun", tekuciRacun)
						.queryParam("uvecanje", uvecanje)
						.build())
				.retrieve()
				.toBodilessEntity();
	}
	
	public void dodajRezervisanoZaKupca(Long kupacId, double iznosZaRezervisanje) {
		restClient.put()
				.uri(uriBuilder -> uriBuilder
						.path("/dodajrezervisano")
						.queryParam("kupacId", kupacId)
						.queryParam("iznosZaRezervisanje", iznosZaRezervisanje)
						.build())
				.retrieve()
				.toBodilessEntity();
	}
	
	public void sacuvajKupovinu(KupovinaDTO kupovina) {
		restClient.post()
				.uri("/sacuvajkupovinu")
				.body(kupovina)
				.retrieve()
				.toBodilessEntity();
	}
	
	public KupovinaDTO vratiKupovinuZaRacunId(String racunId) {
		ResponseEntity<KupovinaDTO> response = restClient.get()
				.uri("/kupovina/" + racunId)
				.retrieve()
				.toEntity(KupovinaDTO.class);

		if (response.getStatusCode() == HttpStatus.OK) {
			return response.getBody();
		} else {
			return null;
		}
		
	}

	public String vratiRacunSaDovoljnoSredstava(Long kupacId, double iznosZaUplatu) {
		String rez = restClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/racunzauplatu")
						.queryParam("idKupca", kupacId)
						.queryParam("iznosZaUplatu", iznosZaUplatu)
						.build())
				.retrieve()
				.body(String.class);

		if (rez == null || rez.isEmpty()) {
			return null;
		}
		return rez;
	}


	public void dodajRezervaciju(RezervacijaDTO rezervacijaDTO){
		restClient.post()
				.uri("/dodajrezervaciju")
				.body(rezervacijaDTO)
				.retrieve()
				.toBodilessEntity();
	}


	public void obrisiRezervaciju(Long idRezervacija){
		restClient.delete()
				.uri(uriBuilder -> uriBuilder
						.path("/obrisirezervaciju")
						.queryParam("idRezervacija", idRezervacija)
						.build())
				.retrieve()
				.toBodilessEntity();
	}

	public RezervacijaDTO vratiRezervacijuZaId(Long id) {
		return restClient.get()
				.uri("/rezervacija/" + id)
				.retrieve()
				.body(RezervacijaDTO.class);
	}



}
