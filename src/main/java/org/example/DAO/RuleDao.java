package DAO;

import DBConeection.DbConnection;
import org.example.ChannelType;
import ruleEngine.NotificationRule;

import java.sql.*;
import java.util.*;

public class RuleDao {

    public List<NotificationRule> fetchActiveRules() {

        List<NotificationRule> rules = new ArrayList<>();

        String sql =
                "SELECT * FROM notification_rules WHERE active=1 ORDER BY priority";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                NotificationRule rule = new NotificationRule();

              rule.setChannel(ChannelType.valueOf(rs.getString("channel")));

                rule.setPriority(rs.getInt("priority"));
                rule.setActive(rs.getBoolean("active"));

                rules.add(rule);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rules;
    }
}
