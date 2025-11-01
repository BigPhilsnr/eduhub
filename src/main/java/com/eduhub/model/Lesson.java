package com.eduhub.model;

import jakarta.persistence.*;

@Entity
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String content;

    private String videoUrl;

    @Column(name = "order_in_course")
    private Integer orderInCourse;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public Lesson() {}

    public Lesson(String title, String content, String videoUrl, Integer orderInCourse, Course course) {
        this.title = title;
        this.content = content;
        this.videoUrl = videoUrl;
        this.orderInCourse = orderInCourse;
        this.course = course;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public Integer getOrderInCourse() { return orderInCourse; }
    public void setOrderInCourse(Integer orderInCourse) { this.orderInCourse = orderInCourse; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}