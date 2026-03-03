package Handler;





import DAO.TemplateEntity;
import Gupshup.MessageDto;
import Gupshup.TemplateDto;
import Gupshup.WhatsAppRequest;
import Notification.NotificationRequest;

import java.util.List;

    public class AlertWhatsappHandler
            implements WhatsappTemplateHandler {

        @Override
        public Object buildDto(TemplateEntity template,
                               NotificationRequest request) {

            String amount =
                    request.getVariables().get("amount");

            String balance =
                    request.getVariables().get("balance");

            TemplateDto templateDto = new TemplateDto();
            templateDto.setId(template.getTemplateId());
            templateDto.setParams(List.of(amount, balance));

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

