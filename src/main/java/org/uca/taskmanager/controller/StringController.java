package org.uca.taskmanager.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/strings")
public class StringController {

    @GetMapping("/reverse")
    public String reverse(@RequestParam("input") String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input parameter is required");
        }
        return new StringBuilder(input).reverse().toString();
    }

    @GetMapping("/count-vowels")
    public Map<String, Integer> countVowels(@RequestParam("input") String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input parameter is required");
        }
        int vowels = 0;
        String lower = input.toLowerCase();
        for (char c : lower.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                vowels++;
            }
        }
        return Map.of("vowels", vowels);
    }

    @GetMapping("/to-upper")
    public String toUpper(@RequestParam("input") String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input parameter is required");
        }
        return input.toUpperCase();
    }
}