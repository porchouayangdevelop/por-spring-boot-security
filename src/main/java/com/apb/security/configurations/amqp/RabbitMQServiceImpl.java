package com.apb.security.configurations.amqp;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.listener.AbstractMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.RabbitListenerEndpointRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RabbitMQServiceImpl implements RabbitMQService {
  @Autowired
  private RabbitAdmin rabbitAdmin;

  @Autowired
  private RabbitListenerEndpointRegistry rabbitListenerEndpointRegistry;

  /**
   * @param queueName
   * @param exchangeName
   * @param routingKey
   */
  @Override
  public void addNewQueue(String queueName, String exchangeName, String routingKey) {
    Queue queue = new Queue(queueName, true, false, false);
    Binding binding = new Binding(queueName, Binding.DestinationType.QUEUE, exchangeName, routingKey, null);

    rabbitAdmin.declareQueue(queue);
    rabbitAdmin.declareBinding(binding);
    this.addQueueToListener(exchangeName, queueName);
  }

  /**
   * @param exchangeName
   */
  @Override
  public void addNewExchange(String exchangeName) {

  }

  /**
   * @param listenerId
   * @param queueName
   */
  @Override
  public void addQueueToListener(String listenerId, String queueName) {
    log.info("Adding queue {} to listener {}", queueName, listenerId);
    if (!this.checkIfQueueExistsOnListener(listenerId, queueName)) {
      this.getListenerContainer(listenerId).addQueueNames(queueName);
      log.info("Added queue {} to listener {}", queueName, listenerId);
    } else {
      log.info("Queue {} already exists on listener {}", queueName, listenerId);
    }
  }

  /**
   * @param listenerId
   * @param queueName
   */
  @Override
  public void removeQueueFromListener(String listenerId, String queueName) {
    log.info("Removing queue {} from listener {}", queueName, listenerId);
    if (this.checkIfQueueExistsOnListener(listenerId, queueName)) {
      this.getListenerContainer(listenerId).removeQueueNames(queueName);
      log.info("Removed queue {} from listener {}", queueName, listenerId);
    } else {
      log.info("Queue {} does not exist on listener {}", queueName, listenerId);
    }
  }

  /**
   * @param listenerId
   * @param queueName
   * @return
   */
  @Override
  public Boolean checkIfQueueExistsOnListener(String listenerId, String queueName) {
    try {
      log.info("Checking if queue {} exists on listener {}", queueName, listenerId);
      String[] queueNames = this.getListenerContainer(listenerId).getQueueNames();
      ObjectMapper mapper = new ObjectMapper();
      log.info(mapper.writeValueAsString(queueNames));
      if (queueNames != null && queueNames.length > 0) {
        for (String queueName1 : queueNames) {
          if (queueName1.equals(queueName)) {
            return true;
          }
        }
      } else {
        log.info("Queue {} does not exist on listener {}", queueName, listenerId);
      }
      return false;

    } catch (Exception e) {
      log.error("Error checking if queue {} exists on listener {}", queueName, listenerId, e);
      return false;
    }
  }


  private AbstractMessageListenerContainer getListenerContainer(String listenerId) {
    return ((AbstractMessageListenerContainer) this.rabbitListenerEndpointRegistry.getListenerContainer(listenerId));
  }

}
