package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/games")
public class GameController {
    
    @GetMapping
    public List<Model> getAllGames(){
        return List.of(
            new Model(1L,"Elden Ring", "Action RPG"),
            new Model(2L, "Hades", "RogueLike")
        );
    }

    @PostMapping
    public String createGame(@RequestBody Model game){
        return "Juego " + game.title() + " guardado (simulado)";
    }
}
