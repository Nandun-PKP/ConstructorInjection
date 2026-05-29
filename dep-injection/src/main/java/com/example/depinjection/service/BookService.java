package com.example.depinjection.service; // මෙතන ඔබේ පැකේජ් නමට ගැළපෙන ලෙස වෙනස් විය යුතුයි

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class BookService {
    public List<String> getBooks() {
        return Arrays.asList("Madol Doova", "Gamperaliya", "Kaliyugaya");
    }
}