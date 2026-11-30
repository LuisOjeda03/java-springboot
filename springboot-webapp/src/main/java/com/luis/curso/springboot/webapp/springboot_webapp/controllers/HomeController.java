package com.luis.curso.springboot.webapp.springboot_webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller 
public class HomeController {

    /*
        Este metodo es utilizado para hacer un redirect / forward

        ### REDIRECT vs FORWARD ###

        * Forward se mantiene dentro de la misma petición HTTP y no se pierden los parametros
        se tiene dentro del request, tampoco cambia la ruta url, ya que no hace un refresh,
        solo despacha a otra accion del controlador pero sin recargar la pagina.

        * Redirect cambia la ruta url, reinicia el request y refresca el navegador, ademas que 
        todos los parametros del request que se tenia antes del redirect se pierden en el nuevo
        request.
    */
    @GetMapping({"", "/", "/home"})
    public String home(){
        // return "redirect:/list"
        return "forward:/details";
    }
}
