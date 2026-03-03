package DAO;

public class TemplateService {




        private TemplateDao dao = new TemplateDao();

        public void addTemplate(String eventCode,
                                String channel,
                                String templateId,
                                String templateType) {

            TemplateEntity template = new TemplateEntity();
            template.setEventCode(eventCode);
            template.setChannel(channel);
            template.setTemplateId(templateId);
            template.setTemplateType(templateType);
            template.setActive(true);

            dao.insertTemplate(template);
        }
    }

