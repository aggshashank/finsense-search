package com.finsense.search.service;

import com.finsense.search.model.Document;
import com.finsense.search.repository.DocumentRepository;
import com.finsense.search.util.CosineSimilarity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class VectorStoreService {

    @Autowired
    private DocumentRepository repository;

    public List<Document> findTopK(double[] queryVector, int k) {

        return repository.findAll().stream()
                .map(doc -> Map.entry(doc, similarity(queryVector, doc)))
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(k)
                .map(Map.Entry::getKey)
                .toList();
    }

    private double similarity(double[] queryVector, Document doc) {
        double[] docVector = parse(doc.getEmbedding());
        return CosineSimilarity.compute(queryVector, docVector);
    }

    private double[] parse(String embedding) {
        return Arrays.stream(embedding.replace("[", "").replace("]", "").split(","))
                .mapToDouble(Double::parseDouble)
                .toArray();
    }
}