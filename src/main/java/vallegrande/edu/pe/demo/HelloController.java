package vallegrande.edu.pe.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {


    @GetMapping("/Hola")
    public String hellowordl(){
        return "!Hola, Mundo!";
    }
}


