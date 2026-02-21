package com.demo.stock.model;

public class Game {
    private Integer idGame;
    private String gameName;
    private String des;
    private String iconUrl;
    private String isActive;
    private String imageUrl;

    // Constructor ว่าง (สำคัญสำหรับ JdbcTemplate และ JSON)


    // Constructor เต็ม
    public Game(Integer idGame, String gameName, String des, String iconUrl, String isActive,String imageUrl) {
        this.idGame = idGame;
        this.gameName = gameName;
        this.des = des;
        this.iconUrl = iconUrl;
        this.isActive = isActive;
        this.imageUrl = imageUrl;
    }

    // Getters & Setters
    public Integer getIdGame() { return idGame; }
   
    public String getGameName() { return gameName; }

    public String getDes() { return des; }

    public String getIconUrl() { return iconUrl; }

    public String getIsActive() { return isActive; }

    public String getImageUrl() { return imageUrl; }

   
}