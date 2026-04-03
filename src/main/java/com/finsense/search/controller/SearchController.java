package com.finsense.search.controller;

import com.finsense.search.model.Document;
import com.finsense.search.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping
    public List<Document> search(@RequestParam String query) {
        return searchService.search(query);
    }
}
