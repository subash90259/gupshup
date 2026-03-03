package Strategy;

import Gupshup.MessageDto;
import Gupshup.TemplateDto;
import Gupshup.WhatsAppRequest;
import org.example.AbstractGupshupStrategy;

import java.util.Arrays;
import java.util.Arrays;

public class whatsappStrategy extends AbstractGupshupStrategy {





        @Override
        public Object buildRequest(String mobile, String otp) {

            TemplateDto template = new TemplateDto();
            template.setId("otp_auth_template");
            template.setParams(Arrays.asList(otp, "5"));

            MessageDto msg = new MessageDto();
            msg.setType("template");
            msg.setTemplate(template);

            WhatsAppRequest req = new WhatsAppRequest();
            req.setChannel("whatsapp");
            req.setSource("919999999999");
            req.setDestination(mobile);
            req.setMessage(msg);

            return req;
        }
    }

