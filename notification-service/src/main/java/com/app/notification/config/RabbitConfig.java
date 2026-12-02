package com.app.notification.config;

import com.app.notification.event.RdvEvent;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    public static final String RDVS_EXCHANGE = "rdvs.exchange";
    public static final String RDV_CREATED_QUEUE = "rdv.created.notification.queue";
    public static final String ROUTING_KEY_RDV_CREATED = "rdv.created";

    // 1. Exchange de type topic
    @Bean
    public TopicExchange rdvsExchange() {
        return new TopicExchange(RDVS_EXCHANGE);
    }

    // 2. File d'attente durable
    @Bean
    public Queue rdvCreatedQueue() {
        return QueueBuilder.durable(RDV_CREATED_QUEUE).build();
    }

    // 3. Routage : les messages "rdv.created" de l'exchange vont dans la queue
    @Bean
    public Binding rdvCreatedBinding(Queue rdvCreatedQueue, TopicExchange rdvsExchange) {
        return BindingBuilder.bind(rdvCreatedQueue).to(rdvsExchange).with(ROUTING_KEY_RDV_CREATED);
    }

    // 4. Conversion JSON -> RdvEvent (le type envoyé par rdv-service est com.app.rdv.event.RdvEvent)
    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("com.app.rdv.event");
        classMapper.setIdClassMapping(
                Map.of("com.app.rdv.event.RdvEvent", RdvEvent.class)
        );
        converter.setClassMapper(classMapper);
        return converter;
    }
}
