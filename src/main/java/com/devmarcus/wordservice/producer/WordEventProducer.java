package com.devmarcus.wordservice.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Component
public class WordEventProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${wordservice.rabbitmq.exchange}")
    private String exchange;

    @Value("${wordservice.rabbitmq.routingkey}")
    private String routingKey;


    public void enviarPalavraExcluida(Long idPalavra) {
        Map<String, Object> mensagem = new HashMap<>();
        mensagem.put("idPalavra", idPalavra);
        mensagem.put("timestamp", LocalDateTime.now().toString());

        rabbitTemplate.convertAndSend(exchange, routingKey, mensagem);
        System.out.println("Evento enviado -> palavra.excluida: " + mensagem);
    }

}
