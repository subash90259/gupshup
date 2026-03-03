package ruleEngine;


import DAO.RuleDao;

import java.util.*;
import java.util.stream.Collectors;

public class RuleEngine {



        private RuleRepository repo = new RuleRepository();

        public List<org.example.ChannelType> decide() {

            List<NotificationRule> rules = repo.getActiveRules();

            List<org.example.ChannelType> channels = new ArrayList<>();

            for (NotificationRule rule : rules) {
                channels.add(rule.getChannel());
            }

            return channels;
        }
    }

