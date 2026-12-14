package com.asama.agentnetwork.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.asama.agentnetwork.service.EmbeddingBackfillService;

@RestController
@RequestMapping("/api/v1/admin/embeddings")
public class EmbeddingBackfillController {

	private final EmbeddingBackfillService backfillService;

    public EmbeddingBackfillController(
            EmbeddingBackfillService backfillService) {
        this.backfillService = backfillService;
    }

    @PostMapping("/backfill")
    public Map<String, Integer> backfillEmbeddings() {
        return backfillService.generateMissingEmbeddings();
    }
	
}
