package br.com.assembleias.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ValidadorCPFClient", url = "${client.cpf.validador.url}")
public interface ValidadorCPFClient {

    @GetMapping(path = "/users/{cpf}")
    public Object validar(@PathVariable("cpf") String cpf);
}
