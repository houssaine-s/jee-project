package produit.controllers;

import org.springframework.kafka.core.KafkaTemplate;
import produit.eventkafka.ProductEvent;
import produit.externe.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    /*********************************************************
     * *** RestTemplate (synchrone - bloquant -web stater) ***
     *********************************************************/
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/synch/rest-template")
    public String callWithRestTemplateSynch() {
        System.out.println("Starting call MS users ..." + Thread.currentThread());
        String reponseMsUsers = restTemplate.getForObject("http://USER-SERVICE/api/users", String.class);
        System.out.println("End call MS users ..." + Thread.currentThread());
        return "la reponse MS users via RestTemplate: " + reponseMsUsers;
    }

    /*********************************************************
     * ******* II- OpenFeign (synchrone et bloquant) *********
     *********************************************************/
    @Autowired
    private UserClient userClient;

    @GetMapping("/synch/open-feign")
    public String callWithOpenFeignSynch() {
        System.out.println("Starting call MS users via OpenFeign ..." + Thread.currentThread());
        String reponseMsUsers = userClient.callMsUser();
        System.out.println("End call MS users ..." + Thread.currentThread());
        return "la reponse MS users via openFeign : " + reponseMsUsers;
    }

    /**************************************************************
     * ** III- WebClient (synchrone/ bloquant starter web flux) ***
     **************************************************************/
    @Autowired
    private WebClient.Builder webClient;
    @GetMapping("/synch/web-client")
    public String callWithWebClientSynch() {
        Mono<String> mono = webClient.build()
                .get()
                .uri("http://USER-SERVICE/api/users")
                .retrieve()
                .bodyToMono(String.class)
                .doOnSubscribe(s -> System.out.println("la demande est faite par : " + Thread.currentThread()))
                .doOnNext(s -> System.out.println("la réponse est traitée par : " + Thread.currentThread()));
        System.out.println("AVANT .block() → thread MVC va se BLOQUER" + Thread.currentThread());
        String result = mono.block();  // <– ICI le thread HTTP se bloque vraiment
        System.out.println("APRES .block() → thread MVC va se BLOQUER" + Thread.currentThread());
        return "la reponse MS users via web client .block() : " +result;
    }

    /******************************************************************
     * ** III- WebClient (aynchrone/ non bloquant starter web flux) ***
     ******************************************************************/
    @GetMapping("/asynch/web-client")
    public Mono<String> callWithWebClientASynch() {
        System.out.println("AVANT → thread MVC " + Thread.currentThread());
        Mono<String> mono = webClient.build()
                .get()
                .uri("http://USER-SERVICE/api/users")
                .retrieve()
                .bodyToMono(String.class)
                .doOnSubscribe(s -> System.out.println("la demande est faite par : " + Thread.currentThread()))
                .doOnNext(s -> System.out.println("la réponse est traitée par : " + Thread.currentThread()));
        System.out.println("APRES → thread MVC " + Thread.currentThread());
        return mono;
    }

    /*********************************************************
     * *** KAFKA (asynchrone) ***
     *********************************************************/
    @Autowired
    private KafkaTemplate<String, ProductEvent> kafkaTemplate;

    @GetMapping("/asynch/kafka-template")
    public String callWithKafkaTemplateAsynch() {
        kafkaTemplate.send("emsi-topic", "msg2",new ProductEvent(5L,"PC5"));
        return " msg envoyé au broker kafka ";
    }

}
