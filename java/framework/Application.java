import org.springframework.boot.*;import org.springframework.boot.autoconfigure.*;import org.springframework.web.bind.annotation.*;
import java.util.*;
@SpringBootApplication @RestController
public class Application {
  public static void main(String[] a){SpringApplication.run(Application.class,a);}
  @GetMapping("/todos") List<Map<String,Object>> todos(){return List.of(Map.of("id",1,"title","Learn Spring"));}
}
