package Handler;





import DAO.TemplateEntity;
import Gupshup.MessageDto;
import Gupshup.TemplateDto;
import Gupshup.WhatsAppRequest;
import Notification.NotificationRequest;

import java.util.List;

    public class OtpWhatsappHandler
    implements WhatsappTemplateHandler {

        @Override
        public Object buildDto(TemplateEntity template,
                               NotificationRequest request) {

            String otp = request.getVariables().get("otp");

            TemplateDto templateDto = new TemplateDto();
            templateDto.setId(template.getTemplateId());
            templateDto.setParams(List.of(otp, "5"));

            MessageDto message = new MessageDto();
            message.setType("template");
            message.setTemplate(templateDto);

            WhatsAppRequest root = new WhatsAppRequest();
            root.setChannel("whatsapp");
            root.setSource("919999999999");
            root.setdestination(request.getMobile());
            root.setMessage(message);

            return root;
        }
    }

