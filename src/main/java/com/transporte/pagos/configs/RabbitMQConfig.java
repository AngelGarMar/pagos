package com.transporte.pagos.configs;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig { //1 se crea para recibir el evento desde el micro de viajes
    public static final String EXCHANGE_NAME = "evento-pago";

    @Bean
    public MessageConverter messageConverter() { //1
        return new JacksonJsonMessageConverter();
    } //1

    @Bean
    public Queue viajeQueue() { //1
        return new Queue("viaje-queue", true); //recibe el mensaje desde el micro de viajes
    }

    @Bean
    public TopicExchange viajeEventExchange() { //1
        return new TopicExchange(EXCHANGE_NAME);
    } //1

    @Bean
    public Binding binding(Queue viajeQueue, TopicExchange viajeEventExchange) { //1
        return BindingBuilder.bind(viajeQueue).to(viajeEventExchange).with("viaje.creado");
    }
}
