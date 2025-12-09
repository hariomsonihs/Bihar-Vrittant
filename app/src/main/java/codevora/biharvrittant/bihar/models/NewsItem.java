package codevora.biharvrittant.bihar.models;

public class NewsItem {
    private String title;
    private String description;
    private String date;
    private String source;
    
    public NewsItem(String title, String description, String date, String source) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.source = source;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source;
    }
}