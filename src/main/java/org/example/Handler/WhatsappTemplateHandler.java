package Handler;

import DAO.TemplateEntity;
import Notification.NotificationRequest;






    public interface WhatsappTemplateHandler {

        Object buildDto(TemplateEntity template,
                        NotificationRequest request);
    }

