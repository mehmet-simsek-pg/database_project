package dao;

import util.SqlLoader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalariesDao {

    private final Connection connection;

    private final String TC_04 = "sql/TC_04.sql";

    public SalariesDao(Connection connection) {
        this.connection = connection;
    }

    public double getSalaryByGender(String gender) {

        String sql = SqlLoader.loadSql(TC_04);

        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, gender);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    return rs.getDouble("average_salary");
                } else {
                    throw new RuntimeException("Bu cinsiyetten kimsenin ortalama maas bilgisi yok");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
