package org.example;
import Gupshup.GupshupClient;
import Gupshup.WhatsAppRequest;
import Notification.NotificationRequest;



public abstract class AbstractGupshupStrategy implements MessageStrategy {


    protected GupshupClient client = new GupshupClient();

    @Override
    public boolean send(String mobile, String otp) {

        try {


            Object requestDto = buildRequest(mobile, otp);


            return client.send(requestDto);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Only this differs per channel
    protected Object buildRequest(String mobile, String otp) {
        strategy.whatsappStrategy WhatsappStrategy = new strategy.whatsappStrategy();
        WhatsappStrategy.buildRequest(String mobile, String otp);
    }

    protected abstract Object buildRequest(
            NotificationRequest request);
}
