package ruleEngine;

import org.example.ChannelType;

public class NotificationRule {

    private ChannelType channel;
    private int priority;
    private boolean active;

    public ChannelType getChannel() { return channel; }
    public void setChannel(ChannelType channel) { this.channel = channel; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }


}
