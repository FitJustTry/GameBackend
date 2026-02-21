package com.demo.stock.repository;

import com.demo.stock.model.Game;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GameRepository {

    private final JdbcTemplate jdbcTemplate;

    public GameRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Game> findAll() {
        String sql = "SELECT idgame, gamename, des, iconurl, isactive,imageUrl FROM game";
        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> new Game(
                rs.getInt("idgame"),
                rs.getString("gamename"),
                rs.getString("des"),
                rs.getString("iconurl"),
                rs.getString("isactive"),
                rs.getString("imageUrl")
            )
        );
    }
        
    public Game findById(Integer idGame) {
        String sql = "SELECT idgame, gamename, des, iconurl, isactive,imageUrl   FROM game WHERE idgame = ?";

        return jdbcTemplate.queryForObject(
            sql,
            (rs, rowNum) -> new Game(
                rs.getInt("idgame"),
                rs.getString("gamename"),
                rs.getString("des"),
                rs.getString("iconurl"),
                rs.getString("isactive")    ,
                rs.getString("imageUrl")
            ),
            idGame
        );
    }



    public int createGame(Integer idGame, String gameName, String description, String iconUrl, String isActive,String imageUrl) {
        String sql = "INSERT INTO game (idgame, gamename, des, iconurl, isactive,imageUrl) VALUES (?, ?, ?, ?, ?,?)";
        return jdbcTemplate.update(sql, idGame, gameName, description, iconUrl, isActive,imageUrl);
    }
}