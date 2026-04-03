package com.finsense.search.service;

import com.finsense.search.client.EmbeddingClient;
import com.finsense.search.model.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    @Autowired
    private EmbeddingClient embeddingClient;

    @Autowired
    private VectorStoreService vectorStoreService;

    public List<Document> search(String query) {
        double[] queryVector = embeddingClient.embed(query);
        return vectorStoreService.findTopK(queryVector, 5);
    }
}
