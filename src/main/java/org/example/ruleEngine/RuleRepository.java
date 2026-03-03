package ruleEngine;

import DAO.RuleDao;
import org.example.ChannelType;

import java.util.*;

public class RuleRepository {



        private RuleDao dao = new RuleDao();

        private List<NotificationRule> cache;

        public List<NotificationRule> getActiveRules() {

            if (cache == null) {
                cache = dao.fetchActiveRules();
            }

            return cache;
        }
    }

