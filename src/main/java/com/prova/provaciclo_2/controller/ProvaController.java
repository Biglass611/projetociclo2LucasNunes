package com.prova.provaciclo_2.controller;

import com.prova.provaciclo_2.config.MQConfig;
import com.prova.provaciclo_2.dto.ProvaDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/prova")
public class ProvaController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/enviar")
    public String enviarTexto(@RequestBody ProvaDto dto) {
        rabbitTemplate.convertAndSend(MQConfig.NOME_FILA, dto);
        return "📤 Texto enviado pelo PROJETO A para a fila: " + MQConfig.NOME_FILA;
    }
}