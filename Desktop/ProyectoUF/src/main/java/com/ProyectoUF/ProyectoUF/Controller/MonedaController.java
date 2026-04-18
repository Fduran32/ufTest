package com.ProyectoUF.ProyectoUF.Controller;

import com.ProyectoUF.ProyectoUF.model.UfResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/moneda")
public class MonedaController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/uf")
    public String obtenerUF() {

        String url = "https://mindicador.cl/api/uf";

        UfResponse response = restTemplate.getForObject(url, UfResponse.class);

        if (response == null || response.getSerie() == null) {
            return "Error al obtener UF";
        }

        double valorUF = response.getSerie().get(0).getValor();

        return "UF actual: " + valorUF;
    }
}