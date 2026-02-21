package com.demo.stock.controller;


import com.demo.stock.model.Game;
import com.demo.stock.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/games")  // แยก path ชัดเจนจาก /users
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    // GET /games - ดึงข้อมูลเกมทั้งหมด
    @GetMapping
    public List<Game> findAll() {
        return service.findAll();
    }

    // GET /games/{idGame} - ดึงข้อมูลเกมตาม id
    @GetMapping("/{idGame}")
    public Game getGame(@PathVariable Integer idGame) {

        return service.findById(idGame);
    }

    // POST /games - สร้างเกมใหม่
    @PostMapping
    public ResponseEntity<Void> createGame(@RequestBody Game request) {
        service.createGame(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}