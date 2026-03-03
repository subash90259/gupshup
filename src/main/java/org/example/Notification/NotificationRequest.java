package Notification;

import java.util.Map;

    public class NotificationRequest {


        private String eventCode;


        private String mobile;

        private Map<String, String> variables;
        public NotificationRequest() {}

        public NotificationRequest(String eventCode,
                                   String mobile,
                                   Map<String, String> variables) {
            this.eventCode = eventCode;
            this.mobile = mobile;
            this.variables = variables;
        }



        public String getEventCode() {
            return eventCode;
        }

        public void setEventCode(String eventCode) {
            this.eventCode = eventCode;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public Map<String, String> getVariables() {
            return variables;
        }

        public void setVariables(Map<String, String> variables) {
            this.variables = variables;
        }


    }

