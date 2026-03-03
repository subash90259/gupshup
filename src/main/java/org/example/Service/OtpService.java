package Service;


import Factory.RuleFactory;
import org.example.ChannelType;
import org.example.MessageStrategy;
import org.example.OtpRepo;
import ruleEngine.RuleEngine;

import java.util.List;
import java.util.Random;

public class OtpService {

   private OtpRepo otpRepo = new OtpRepo();
    private RuleEngine ruleEngine = new RuleEngine();

    public void sendOtp(String mobile) {


        String otp = generateOtp();


        otpRepo.save(mobile, otp);

        System.out.println("OTP Generated: " + otp);


        List<org.example.ChannelType> channels = ruleEngine.decide();


        for (ChannelType channel : channels) {

            MessageStrategy strategy =
                    RuleFactory.getStrategy(channel);

            boolean success =
                    strategy.send(mobile, otp);

            if (success) {
                System.out.println("OTP delivered via " + channel);
                break;
            } else {
                System.out.println(channel + " failed, trying next...");
            }
        }
    }

    private String generateOtp() {
        return String.valueOf(
                100000 + new Random().nextInt(900000));
    }
}
