package DAO;

import DBConeection.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TemplateDao {
    public boolean insertTemplate(Template template) {

        String sql = "INSERT INTO notification_templates " +
                "(event_code, channel, template_id, template_type, active) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, template.getEventCode());
            ps.setString(2, template.getChannel());
            ps.setString(3, template.getTemplateId());
            ps.setString(4, template.getTemplateType());
            ps.setBoolean(5, template.isActive());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
