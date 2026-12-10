package com.kiya.zara.repo;

import com.kiya.zara.model.Zara;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ZaraRepo {
    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void add(Zara zara){

        String sql = "INSERT INTO zara " +
                "(zaraId, category, location, rating, phoneNo) " +
                "VALUES (?, ?, ?, ?, ?)";
        int rows= jdbcTemplate.update(sql,zara.getZaraId(),zara.getCategory(),zara.getLocation(),zara.getRating(),zara.getPhoneNo());
        System.out.println("Showroom details added: "+rows);
    }

    public List<Zara> findAll() {
      String sql="select * from zara";
      RowMapper<Zara> rowMapper = (resultSet, rowNo) -> {
        Zara zara = new Zara();
        zara.setZaraId(resultSet.getInt("zaraId"));
        zara.setCategory(resultSet.getString("category"));
        zara.setLocation(resultSet.getString("location"));
        zara.setRating(resultSet.getString("rating"));
        zara.setPhoneNo(resultSet.getString("phoneNo"));
        return zara;
      };
      return jdbcTemplate.query(sql,rowMapper);

    }
}
