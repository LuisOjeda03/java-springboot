package com.luis.curso.springboot.webapp.springboot_webapp.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luis.curso.springboot.webapp.springboot_webapp.models.User;
import com.luis.curso.springboot.webapp.springboot_webapp.models.dto.ParamDTO;

@RestController
@RequestMapping("/api/var") 
public class PathVariableController {

    @Value("${config.username}")
    private String username;

    // @Value("${config.message}")
    // private String message;

    @Value("${config.listOfValues}")
    private List<String> listOfValues;

    @Value("${config.code}")
    private Integer code;

    @Value("#{'${config.listOfValues}'.toUpperCase().split(',')}")
    private List<String> valueList;

    @Value("#{'${config.listOfValues}'.toUpperCase()}")
    private String valueString;

    @Value("#{${config.valuesMap}}")
    private Map<String, Object> valuesMap;

    @Value("#{${config.valuesMap}.product}")
    private String product;

    @Value("#{${config.valuesMap}.price}")
    private Long price;

    // Busca algun componente de Spring que esté almacenado en su contenedor
    @Autowired
    private Environment environment;

    @GetMapping("/baz/{message}")
    public ParamDTO baz(@PathVariable String message){
        
        ParamDTO param = new ParamDTO();
        param.setMessage(message);
        return param;
    }

    @GetMapping("/mix/{product}/{id}")
    public Map<String, Object> mixPathVariable(@PathVariable String product, @PathVariable Long id){

        Map<String, Object> json = new HashMap<>();
        json.put("product", product );
        json.put("id", id);

        return json;
    }

    /*
        PostMapping
    */
   @PostMapping("/create")
   public User createUser(@RequestBody User user){
        // Hacer algo con el usuario 
        return user;
   }

   @GetMapping("/values")
    public Map<String, Object> values(@Value("${config.message}") String message){
        Map<String, Object> json = new HashMap<>();
        json.put("username", this.username);
        json.put("code", this.code);
        json.put("code2", Integer.valueOf(environment.getProperty("config.code")));
        json.put("code2", environment.getProperty("config.code", Long.class));
        json.put("message", message);
        json.put("message2", environment.getProperty("config.message"));
        json.put("listOfValues", this.listOfValues);
        json.put("valueList", valueList);
        json.put("valueString", valueString);
        json.put("valueMap", valuesMap);
        json.put("product", product);
        json.put("price", price);
        return json;
    }

}
