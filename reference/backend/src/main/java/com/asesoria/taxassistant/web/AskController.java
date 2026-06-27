package com.asesoria.taxassistant.web;

import com.asesoria.taxassistant.service.ClaudeService;
import com.asesoria.taxassistant.web.dto.AskRequest;
import com.asesoria.taxassistant.web.dto.AskResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AskController {

    private final ClaudeService claude;

    public AskController(ClaudeService claude) {
        this.claude = claude;
    }

    @PostMapping("/ask")
    public AskResponse ask(@RequestBody AskRequest request) {
        try {
            String answer = claude.ask(request.question(), request.language());
            return new AskResponse(answer, null);
        } catch (IllegalStateException e) {
            return new AskResponse(null, "AI no configurada: falta ANTHROPIC_API_KEY en el servidor.");
        } catch (Exception e) {
            return new AskResponse(null, "Error: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
