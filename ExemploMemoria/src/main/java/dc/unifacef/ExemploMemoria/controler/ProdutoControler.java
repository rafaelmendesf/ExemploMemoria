package dc.unifacef.ExemploMemoria.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produto")

public class ProdutoControler {
    @GetMapping
    public String mensagem(){
        return "Hello World!";
    }
}
