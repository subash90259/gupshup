package Gupshup;


    import org.example.MessageStrategy;

    import java.util.Arrays;

    public class WhatsappBuild implements MessageStrategy {

        private GupshupClient client = new GupshupClient();

        @Override
        public boolean send(String mobile, String otp) {


            TemplateDto template = new TemplateDto();
            template.setId("otp_auth_template");
            template.setParams(Arrays.asList(otp, "5"));

            MessageDto msg = new MessageDto();
            msg.setType("template");
            msg.setTemplate(template);

            WhatsAppRequest request = new WhatsAppRequest();
            request.setChannel("whatsapp");
            request.setSource("919999999999");
            request.setdestination(mobile);
            request.setMessage(msg);


            return client.sendWhatsAppMessage(request);
        }
    }

