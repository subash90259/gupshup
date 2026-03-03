package Gupshup;

public class WhatsAppRequest {

    private String channel;
    private String source;
    private String destination;
    private MessageDto message;

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getdestination() { return destination; }
    public void setdestination(String destination) { this.destination = destination; }

    public MessageDto getMessage() { return message; }
    public void setMessage(MessageDto message) { this.message = message; }

    public String getmobile() {
        return null;
    }
}
