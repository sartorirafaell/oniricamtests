package com.oniricam.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PublicationsModel {
    private String title;
    private String contentUrl;
    private String bannerUrl;

    public PublicationsModel() {}

    public PublicationsModel(String title, String contentUrl, String bannerUrl) {
        this.title = title;
        this.contentUrl = contentUrl;
        this.bannerUrl = bannerUrl;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContentUrl() { return contentUrl; }
    public void setContentUrl(String contentUrl) { this.contentUrl = contentUrl; }
    public String getBannerUrl() { return bannerUrl; }
    public void setBannerUrl(String bannerUrl) { this.bannerUrl = bannerUrl; }
}