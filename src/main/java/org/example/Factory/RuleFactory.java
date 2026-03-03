package Factory;



import Strategy.SmsStrategy;
import org.example.ChannelType;
import org.example.MessageStrategy;

import java.util.HashMap;
import java.util.Map;

public class RuleFactory {

    private static final Map<ChannelType, MessageStrategy> strategyMap = new HashMap<ChannelType, MessageStrategy>();

    static {
        strategyMap.put(ChannelType.WHATSAPP, new strategy.whatsappStrategy());
        strategyMap.put(ChannelType.SMS,  new SmsStrategy());
    }

    public static MessageStrategy getStrategy(ChannelType channel) {
        return strategyMap.get(channel);
    }
}
