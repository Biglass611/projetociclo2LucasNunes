package com.prova.provaciclo_2.service;

import com.prova.provaciclo_2.config.MQConfig;
import com.prova.provaciclo_2.dto.ProvaDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ProvaService {

    @RabbitListener(queues = MQConfig.NOME_FILA)
    public void contarPalavras(ProvaDto provaDTO) {
        String texto = provaDTO.getTexto();

        if (texto != null) {
            // Lógica de contagem
            String[] palavras = texto.trim().split("\\s+");
            int total = (texto.trim().isEmpty()) ? 0 : palavras.length;

            System.out.println("----------------------------------------");
            System.out.println("📥 Recebido: " + texto);
            System.out.println("🔢 Total de palavras: " + total);
            System.out.println("----------------------------------------");
        }
    }
}