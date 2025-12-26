package com.apb.security.configurations.amqp;

public interface RabbitMQService {
    void addNewQueue(String queueName,String exchangeName,String routingKey);
    void addNewExchange(String exchangeName);
    void addQueueToListener(String listenerId,String queueName);
    void removeQueueFromListener(String listenerId,String queueName);
    Boolean checkIfQueueExistsOnListener(String listenerId,String queueName);
}
