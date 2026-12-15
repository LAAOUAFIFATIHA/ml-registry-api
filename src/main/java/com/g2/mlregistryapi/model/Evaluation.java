package com.g2.mlregistryapi.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    private String id;

    @Column(nullable = false)
    private String metric;

    @Column(name = "metric_value", nullable = false)
    private double value;

    @Column(length = 100)
    private String datasetName;

    @Column(length = 500)
    private String comment;

    private LocalDateTime publishDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "author_id")
    private User author;

    @ManyToOne(optional = false)
    @JoinColumn(name = "model_id")
    private MlModel model;

    @PrePersist
    public void onCreate() {
        this.id = UUID.randomUUID().toString();
        this.publishDate = LocalDateTime.now();
    }

    public Evaluation() {}

    // ----- Getters et setters -----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMetric() { return metric; }
    public void setMetric(String metric) { this.metric = metric; }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public String getDatasetName() { return datasetName; }
    public void setDatasetName(String datasetName) { this.datasetName = datasetName; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDateTime getPublishDate() { return publishDate; }
    public void setPublishDate(LocalDateTime publishDate) { this.publishDate = publishDate; }

    public User getAuthor() { return author; }
    public void setAuthor(User author) { this.author = author; }

    public MlModel getModel() { return model; }
    public void setModel(MlModel model) { this.model = model; }
}