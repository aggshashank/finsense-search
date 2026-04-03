package com.finsense.search.component;

import com.finsense.search.client.EmbeddingClient;
import com.finsense.search.model.Document;
import com.finsense.search.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Profile("!test")
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private EmbeddingClient embeddingClient;

    @Override
    public void run(String... args) throws Exception {
        if (documentRepository.count() == 0) {
            List<String> docs = List.of(
                    "Loan approval requires income verification",
                    "Credit score above 750 is preferred",
                    "KYC documents are mandatory",
                    "High risk applicants require manual review");

            for (String content : docs) {
                double[] embedding = embeddingClient.embed(content);
                Document doc = new Document();
                doc.setContent(content);
                doc.setEmbedding(Arrays.toString(embedding));
                documentRepository.save(doc);
            }

            System.out.println("Seeded " + docs.size() + " documents into the database.");
        } else {
            System.out.println("Database already seeded.");
        }
    }
}
