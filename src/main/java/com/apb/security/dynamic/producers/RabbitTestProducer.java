package com.apb.security.dynamic.producers;


import com.apb.security.configurations.amqp.RabbitMQServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RabbitTestProducer {

    @Autowired
    private RabbitMQServiceImpl rabbitMQService;


    public void TestQueueProducer(){
        rabbitMQService.addNewQueue("testQueue","testExchange","testRoutingKey");
    }

}
