package tn.fss.jms;

import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*;

public class JMSProducer {
    public static void main(String[] args) throws JMSException {// 1. ConnectionFactory (URL du broker : protocole, IP, port)
        ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");

        Connection connection = factory.createConnection();
        connection.start();

        Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

        Topic topic = session.createTopic("TP7.TOPIC");

        MessageProducer producer = session.createProducer(topic);
        producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);


        TextMessage message = session.createTextMessage("Hello World! From: VotreNom");
        producer.send(message);
        System.out.println("Message envoyé : " + message.getText());

        session.commit();

        session.close();
        connection.close();
    }
}