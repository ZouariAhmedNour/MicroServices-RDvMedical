package com.app.rdv.config;

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String RDVS_EXCHANGE = "rdvs.exchange";
    public static final String ROUTING_KEY_RDV_CREATED = "rdv.created";

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter("com.app.rdv.event");
    }
}
