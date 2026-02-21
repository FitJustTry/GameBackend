package com.demo.stock.service;

import com.demo.stock.model.Game;
import com.demo.stock.model.User;
import com.demo.stock.repository.GameRepository;
import com.demo.stock.repository.UserRepository;
import com.demo.stock.error.MissingParameterException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public List<Game> findAll() {
        return repository.findAll();
    }

    public Game findById(Integer idGame) {
        return repository.findById(idGame);
    }

 public void createGame(Game game) {

    if (game == null) {
        throw new MissingParameterException("Game object is required");
    }

    repository.createGame(
            game.getIdGame(),
            game.getGameName(),
            game.getDes(),
            game.getIconUrl(),
            game.getIsActive(),
            game.getImageUrl()
    );
}
}
