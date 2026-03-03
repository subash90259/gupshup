package org.example;
import Gupshup.GupshupClient;
import Gupshup.WhatsAppRequest;
import Strategy.whatsappStrategy;


public class AbstractGupshupStrategy implements MessageStrategy {


    protected GupshupClient client = new GupshupClient();

    @Override
    public boolean send(String mobile, String otp) {

        try {

            // 1️⃣ Subclass builds DTO
            Object requestDto = buildRequest(mobile, otp);

            // 2️⃣ Common API call
            return client.send(requestDto);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Only this differs per channel
    protected Object buildRequest(String mobile, String otp) {
        whatsappStrategy WhatsappStrategy = new whatsappStrategy();
        WhatsappStrategy.buildRequest(String mobile, String otp);
    }
}
