package DAO;

public class TemplateEntity {




        private String eventCode;
        private String channel;
        private String templateId;
        private String templateType;
        private boolean active;

        public String getEventCode() { return eventCode; }
        public void setEventCode(String eventCode) { this.eventCode = eventCode; }

        public String getChannel() { return channel; }
        public void setChannel(String channel) { this.channel = channel; }

        public String getTemplateId() { return templateId; }
        public void setTemplateId(String templateId) { this.templateId = templateId; }

        public String getTemplateType() { return templateType; }
        public void setTemplateType(String templateType) { this.templateType = templateType; }

        public boolean isActive() { return active; }
        public void setActive(boolean active) { this.active = active; }
    }

