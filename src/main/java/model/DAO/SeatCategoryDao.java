package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import model.SeatCategory;

public class SeatCategoryDao implements IDAO<SeatCategory> {
  public SeatCategoryDao() {
  }

  @Override
  public void save(SeatCategory seatCategory) throws Exception {
    String category = seatCategory.getCategory();
    String sql = "{CALL create_seat_category(?)}";
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall(sql);
      stmt.setString(1, category);
      stmt.execute();
    }
    catch(SQLException e) {
      throw new SQLException(e.getMessage());
    }
  }

  @Override
  public void update(SeatCategory seatCategory) throws Exception {

  }

  @Override
  public void delete(SeatCategory seatCategory) throws Exception {

  }


}
