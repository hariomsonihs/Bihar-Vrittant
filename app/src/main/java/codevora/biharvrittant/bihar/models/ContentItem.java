package codevora.biharvrittant.bihar.models;

import java.io.Serializable;

public class ContentItem implements Serializable {
    private String id;
    private String title;
    private String description;
    private String url;
    private String emoji;
    private boolean isActive;
    private long createdAt;
    private long updatedAt;
    
    public ContentItem() {
        this.isActive = true;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    
    public ContentItem(String title, String description, String url) {
        this();
        this.title = title;
        this.description = description;
        this.url = url;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    
    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
    
    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
    
    public String getDisplayTitle() {
        return (emoji != null ? emoji + " " : "") + title;
    }
}