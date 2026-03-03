package strategy;

import DAO.TemplateEntity;
import DAO.TemplateDao;

import Handler.AlertWhatsappHandler;
import Handler.OtpWhatsappHandler;
import Handler.WhatsappTemplateHandler;
import Notification.NotificationRequest;
import org.example.AbstractGupshupStrategy;



public class whatsappStrategy
        extends AbstractGupshupStrategy {

    private TemplateDao templateDao = new TemplateDao();

    @Override
    protected Object buildRequest(
            NotificationRequest request) {


        TemplateEntity template =
                templateDao.fetchTemplate(
                        request.getEventCode());


        WhatsappTemplateHandler handler;

        if ("OTP".equals(template.getTemplateType())) {
            handler = new OtpWhatsappHandler();
        } else {
            handler = new AlertWhatsappHandler();
        }


        return handler.buildDto(template, request);
    }
}