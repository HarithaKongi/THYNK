package com.thynk.api.challenge;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/challenges")
public class ChallengeController {
    private final ChallengeRepository challenges;
    public ChallengeController(ChallengeRepository challenges) { this.challenges = challenges; }

    public record ChallengeView(Long id, String title, String category, String difficulty,
                                String prompt, List<String> options, Integer points) {
        static ChallengeView from(Challenge c) {
            return new ChallengeView(c.getId(), c.getTitle(), c.getCategory(),
                    c.getDifficulty(), c.getPrompt(), c.getOptions(), c.getPoints());
        }
    }

    @GetMapping
    public List<ChallengeView> list() {
        return challenges.findByActiveTrueOrderByIdAsc().stream().map(ChallengeView::from).toList();
    }

    @GetMapping("/{id}")
    public ChallengeView get(@PathVariable Long id) {
        Challenge c = challenges.findById(id)
                .filter(Challenge::getActive)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Challenge not found"));
        return ChallengeView.from(c);
    }
}
