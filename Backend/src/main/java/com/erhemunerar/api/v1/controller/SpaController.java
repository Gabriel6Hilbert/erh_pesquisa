package com.erhemunerar.api.v1.controller;

import javax.servlet.http.HttpServletRequest;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Order(Ordered.LOWEST_PRECEDENCE)
public class SpaController {

    private static final String FORWARD_INDEX = "forward:/index.html";

    @GetMapping("/")
    public String index() {
        return FORWARD_INDEX;
    }

    // Encaminha para o React somente caminhos que NÃO começam com api|swagger|v2|webjars|actuator|static|assets
//    @GetMapping(value = {
//            "/{path:^(?!api|swagger|v2|webjars|actuator|static|assets).*$}",
//            "/**/{path:^(?!api|swagger|v2|webjars|actuator|static|assets).*$}"
//    })
    public String any() { return "forward:/index.html"; }

}
