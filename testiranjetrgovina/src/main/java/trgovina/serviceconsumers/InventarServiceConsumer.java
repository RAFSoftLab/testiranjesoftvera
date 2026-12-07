package trgovina.serviceconsumers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import trgovina.dtos.ProizvodDTO;

@RestController
public class InventarServiceConsumer {
	
	private final RestClient restClient;
	private final WebClient webClient;
	private final String inventarServiceBaseUrl;
	private final String INVENTAR_URL_PATH = "/inventar";


	public InventarServiceConsumer(String inventarServiceBaseUrl) {
		this.inventarServiceBaseUrl = inventarServiceBaseUrl;
		this.restClient = RestClient.builder()
				.baseUrl(this.inventarServiceBaseUrl+INVENTAR_URL_PATH)
				.build();
		this.webClient = WebClient.builder()
				.baseUrl(this.inventarServiceBaseUrl+INVENTAR_URL_PATH)
				.defaultHeader("Accept", "application/json")
				.build();

	}
	
	public List<ProizvodDTO> vratiSveProizvode() {
		ProizvodDTO[] retVal = restClient.get()
				.uri("/all")
				.retrieve()
				.body(ProizvodDTO[].class);
		return Arrays.asList(retVal);
	}
	
	public ProizvodDTO vratiProizvodePoNazivu(String naziv) {
		ResponseEntity<ProizvodDTO> response = restClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/proizvod")
						.queryParam("naziv", naziv)
						.build())
				.retrieve()
				.toEntity(ProizvodDTO.class);
	    if(response.getStatusCode()==HttpStatus.OK)
	    	  return response.getBody();
	    else return null;  	    		  
		
	}
	
	public void umanjiStanjeInventaraSinh(String nazivProizvoda, int umanjenje) {
			restClient.put()
				.uri(uriBuilder -> uriBuilder
						.path("/umanji")
						.queryParam("naziv", nazivProizvoda)
						.queryParam("umanjenje", umanjenje)
						.build())
				.retrieve()
				.toBodilessEntity();
	}
	
	public void uvecajStanjeInventaraSinh(String nazivProizvoda, int uvecanje) {
			restClient.put()
					.uri(uriBuilder -> uriBuilder
							.path("/uvecaj")
							.queryParam("naziv", nazivProizvoda)
							.queryParam("uvecanje", uvecanje)
							.build())
					.retrieve()
					.toBodilessEntity();
	}
	
	public void umanjiStanjeInventaraAsinh(String nazivProizvda, int umanjenje) {

			Flux<Boolean> fluxUmanjiInventar = webClient.put()
					.uri( uriBuilder -> uriBuilder
							.path("/umanji")
							.queryParam("naziv", nazivProizvda)
							.queryParam("umanjenje", umanjenje)
							.build())
					 .retrieve()
					.bodyToFlux(Boolean.class);

			fluxUmanjiInventar.subscribe(uspesno -> System.out.println("Umanjenje uspesno: " + uspesno));
	}
	
	
	
	

}
