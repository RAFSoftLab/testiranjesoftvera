package trgovina.serviceconsumers;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;


@RestController
public class LojalnostServiceConsumer {

	private final RestClient restClient;
	private final String lojalnostServiceBaseUrl;
	private final String LOJALNOST_URL_PATH = "/lojalnost";
	

	public LojalnostServiceConsumer(String lojalnostServiceBaseUrl) {
		this.lojalnostServiceBaseUrl = lojalnostServiceBaseUrl;
		this.restClient = RestClient.builder()
				.baseUrl(this.lojalnostServiceBaseUrl+LOJALNOST_URL_PATH)
				.build();
	}

	
	public int vratiPopustZaEmailKupca(String email) {
		ResponseEntity<Integer> response = restClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/popust")
						.queryParam("email", email)
						.build())
				.retrieve()
				.toEntity(Integer.class);

		if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
			return response.getBody();
		}
		return 0;
	}

}
