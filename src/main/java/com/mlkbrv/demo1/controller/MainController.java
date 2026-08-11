package com.mlkbrv.demo1.controller;

import com.mlkbrv.demo1.entity.Cat;
import com.mlkbrv.demo1.entity.dto.CatDto;
import com.mlkbrv.demo1.repository.CatRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@Slf4j
@Tag(name = "main_methods")
@RequiredArgsConstructor
@RequestMapping("/api")
public class MainController {
    private final ObjectMapper objectMapper;

    private final CatRepository catRepository;

    @PostMapping("/cats")
    public void addCat(@RequestBody CatDto catDto) {

        log.info("New row: " + catRepository.save(
                Cat.builder()
                        .name(catDto.getName())
                        .weight(catDto.getWeight())
                        .age(catDto.getAge())
                        .build()
        ));
    }

    @Operation(
            summary = "Get all cats",
            description = "Returns a list of all cats",
            tags = {"GET"}
    )
    @GetMapping("/cats/all")
    public List<Cat> allCats() {
        return catRepository.findAll();
    }

    @GetMapping("/cats/{id}")
    public Cat getCat(@PathVariable Integer id) {
        return catRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/cats/{id}")
    public void deleteCat(@PathVariable Integer id) {
        catRepository.deleteById(id);
    }

    @PutMapping("/cats/{id}")
    public String updateCat(@PathVariable Integer id, @RequestBody Cat cat) {
        if (catRepository.existsById(id)) {
            return catRepository.save(cat).toString();
        }
        return "Not found";
    }
}
