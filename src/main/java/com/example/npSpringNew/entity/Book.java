package com.example.npSpringNew.entity;

import javax.persistence.*;

@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private long id;

    @Column(name = "name",nullable = false)
    private String _name;

    @Column(name = "genre",nullable = true)
    private String _genre;

    @Column(name = "image",nullable = true)
    private String _image;

    @Column(name = "summary_ban",nullable = true, length = 400)
    private String _summary_ban;

    public String get_mediaLink() {
        return _mediaLink;
    }

    public void set_mediaLink(String _mediaLink) {
        this._mediaLink = _mediaLink;
    }

    @Column(name = "media_link",nullable = true)
    private String _mediaLink;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String get_name() {
        return _name;
    }

    public void set_name(String _name) {
        this._name = _name;
    }

    public String get_genre() {
        return _genre;
    }

    public void set_genre(String _genre) {
        this._genre = _genre;
    }

    public String get_image() {
        return _image;
    }

    public void set_image(String _image) {
        this._image = _image;
    }

    public String get_summary_ban() {
        return _summary_ban;
    }

    public void set_summary_ban(String _summary_ban) {
        this._summary_ban = _summary_ban;
    }

    public String get_summary_eng() {
        return _summary_eng;
    }

    public void set_summary_eng(String _summary_eng) {
        this._summary_eng = _summary_eng;
    }

    @Column(name = "summary_eng",nullable = true,length = 400)
    private String _summary_eng;
}
