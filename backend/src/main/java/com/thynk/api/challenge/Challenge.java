package com.thynk.api.challenge;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "challenge")
public class Challenge {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    private String difficulty;
    private String prompt;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> options;
    @Column(name = "correct_answer")
    private String correctAnswer;
    private String explanation;
    private Integer points;
    private Boolean active;
    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    protected Challenge() {}
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDifficulty() { return difficulty; }
    public String getPrompt() { return prompt; }
    public List<String> getOptions() { return options; }
    public Integer getPoints() { return points; }
}
