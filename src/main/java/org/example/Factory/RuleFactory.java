package Factory;

import Strategy.SmsStrategy;
import Strategy.whatsappStrategy;
import org.example.ChannelType;
import org.example.MessageStrategy;

import java.util.HashMap;
import java.util.Map;

public class RuleFactory {

    private static final Map<ChannelType, MessageStrategy> strategyMap = new HashMap<ChannelType, MessageStrategy>();

    static {
        strategyMap.put(ChannelType.WHATSAPP, new whatsappStrategy());
        strategyMap.put(ChannelType.SMS,  new SmsStrategy());
    }

    public static MessageStrategy getStrategy(org.example.ChannelType channel) {
        return strategyMap.get(channel);
    }
}
