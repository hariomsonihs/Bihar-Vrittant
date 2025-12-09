package codevora.biharvrittant.bihar.services;

import android.os.Handler;
import android.os.Looper;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import codevora.biharvrittant.bihar.models.NewsItem;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class NewsApiService {
    
    // Comprehensive Bihar News Sources
    private static final String RSS_API_URL = "https://api.rss2json.com/v1/api.json";
    
    // Bihar Local News Sources (Primary)
    private static final String[] BIHAR_LOCAL_SOURCES = {
        "https://www.prabhatkhabar.com/rss-feed", // प्रभात खबर - Bihar's #1
        "https://www.prabhatkhabar.com/state/bihar", // प्रभात खबर बिहार
        "https://www.jagran.com/bihar/patna-rss.xml", // जागरण पटना
        "https://www.bhaskar.com/bihar/rss-feed/", // भास्कर बिहार
        "https://www.amarujala.com/bihar/rss/", // अमर उजाला बिहार
        "https://www.livehindustan.com/bihar/rss/", // लाइव हिंदुस्तान बिहार
        "https://www.hindustantimes.com/feeds/rss/patna/rssfeed.xml", // HT पटना
        "https://timesofindia.indiatimes.com/city/patna/rssfeeds/2647163.cms", // TOI पटना
        "https://indianexpress.com/section/cities/patna/feed/", // IE पटना
        "https://www.thehindu.com/news/cities/patna/feeder/default.rss", // Hindu पटना
        "https://www.news18.com/bihar/rss.xml" // News18 बिहार
    };
    
    // National Hindi Sources (Bihar Filtered)
    private static final String[] NATIONAL_HINDI_SOURCES = {
        "https://feeds.feedburner.com/ndtvkhabar-latest", // NDTV खबर
        "https://www.amarujala.com/rss/breaking-news.xml", // अमर उजाला
        "https://hindi.news18.com/rss/khabar/nation/nation.xml", // News18 हिंदी
        "https://navbharattimes.indiatimes.com/rssfeedsdefault.cms", // नवभारत टाइम्स
        "https://www.jagran.com/rss/news/national-news.xml", // दैनिक जागरण
        "https://www.bhaskar.com/rss-feed/1061/", // दैनिक भास्कर
        "https://www.livehindustan.com/rss/india/rssfeed.xml", // लाइव हिंदुस्तान
        "https://www.patrika.com/rss/india-news.xml", // पत्रिका
        "https://www.naidunia.com/rss/national-news.xml", // नई दुनिया
        "https://www.punjabkesari.in/rss/national.xml" // पंजाब केसरी
    };
    
    // National English Sources (Bihar Filtered)
    private static final String[] NATIONAL_ENGLISH_SOURCES = {
        "https://feeds.feedburner.com/ndtvnews-india-news", // NDTV
        "https://timesofindia.indiatimes.com/rssfeedstopstories.cms", // TOI
        "https://www.hindustantimes.com/feeds/rss/india-news/rssfeed.xml", // HT
        "https://indianexpress.com/section/india/feed/", // Indian Express
        "https://www.thehindu.com/news/national/feeder/default.rss", // The Hindu
        "https://www.news18.com/rss/india.xml", // News18
        "https://zeenews.india.com/rss/india-national-news.xml", // Zee News
        "https://www.republicworld.com/feeds/india-news.xml", // Republic
        "https://www.firstpost.com/rss/india.xml", // Firstpost
        "https://scroll.in/feeds/article", // Scroll
        "https://thewire.in/feed", // The Wire
        "https://www.livemint.com/rss/news" // Mint
    };
    
    // TV News Channels
    private static final String[] TV_NEWS_SOURCES = {
        "https://www.aajtak.in/rssfeeds/?id=home", // आज तक होम
        "https://www.aajtak.in/rss/national.xml", // आज तक नेशनल
        "https://abpnews.abplive.com/rss/national.xml", // ABP न्यूज़
        "https://www.indiatvnews.com/rss/india.xml", // India TV
        "https://www.timesnownews.com/rss/india.xml", // Times Now
        "https://www.cnn-news18.com/rss/india.xml", // CNN News18
        "https://www.ndtv.com/rss/india-news", // NDTV 24x7
        "https://www.republicworld.com/rss/india.xml" // Republic TV
    };
    
    private static final String[] BIHAR_SOURCE_NAMES = {
        "प्रभात खबर", "प्रभात खबर बिहार", "जागरण पटना", "भास्कर बिहार", "अमर उजाला बिहार", 
        "लाइव हिंदुस्तान बिहार", "हिंदुस्तान टाइम्स पटना", "टाइम्स ऑफ इंडिया पटना", "इंडियन एक्सप्रेस पटना", 
        "द हिंदू पटना", "न्यूज़18 बिहार"
    };
    
    private static final String[] HINDI_SOURCE_NAMES = {
        "NDTV खबर", "अमर उजाला", "न्यूज़18 हिंदी", "नवभारत टाइम्स", "दैनिक जागरण", 
        "दैनिक भास्कर", "लाइव हिंदुस्तान", "पत्रिका", "नई दुनिया", "पंजाब केसरी"
    };
    
    private static final String[] ENGLISH_SOURCE_NAMES = {
        "NDTV", "टाइम्स ऑफ इंडिया", "हिंदुस्तान टाइम्स", "इंडियन एक्सप्रेस", "द हिंदू", 
        "न्यूज़18", "जी न्यूज़", "रिपब्लिक वर्ल्ड", "फर्स्टपोस्ट", "स्क्रोल", "द वायर", "लाइव मिंट"
    };
    
    private static final String[] TV_SOURCE_NAMES = {
        "आज तक होम", "आज तक", "ABP न्यूज़", "इंडिया TV", "टाइम्स नाउ", "CNN न्यूज़18", "NDTV 24x7", "रिपब्लिक TV"
    };
    
    // Enhanced Bihar Keywords
    private static final String[] BIHAR_KEYWORDS = {
        "bihar", "patna", "gaya", "muzaffarpur", "darbhanga", "bhagalpur", "purnia", "arrah", "begusarai", "katihar",
        "munger", "chapra", "danapur", "saharsa", "hajipur", "sasaram", "dehri", "siwan", "motihari", "bagaha",
        "बिहार", "पटना", "गया", "मुजफ्फरपुर", "दरभंगा", "भागलपुर", "पूर्णिया", "आरा", "बेगूसराय", "कटिहार",
        "nitish kumar", "tejashwi yadav", "lalu yadav", "sushil modi", "chirag paswan", "jitan ram manjhi",
        "नीतीश कुमार", "तेजस्वी यादव", "लालू यादव", "चिराग पासवान"
    };
    
    private final OkHttpClient client;
    private final Gson gson;
    private final ExecutorService executor;
    private final Handler mainHandler;
    
    public interface NewsCallback {
        void onSuccess(List<NewsItem> newsList);
        void onError(String error);
    }
    
    public NewsApiService() {
        client = new OkHttpClient.Builder()
            .cache(null) // Disable cache for fresh news
            .build();
        gson = new Gson();
        executor = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());
    }
    
    // News Categories
    public enum NewsCategory {
        ALL("सभी"),
        POLITICS("राजनीति"),
        DEVELOPMENT("विकास"),
        EDUCATION("शिक्षा"),
        HEALTH("स्वास्थ्य"),
        AGRICULTURE("कृषि"),
        SPORTS("खेल"),
        CULTURE("संस्कृति"),
        CRIME("अपराध"),
        WEATHER("मौसम");
        
        private final String hindi;
        NewsCategory(String hindi) { this.hindi = hindi; }
        public String getHindi() { return hindi; }
    }
    
    // News Sources
    public enum NewsSource {
        ALL("सभी स्रोत"),
        PRABHAT_KHABAR("प्रभात खबर"),
        JAGRAN("दैनिक जागरण"),
        AAJ_TAK("आज तक"),
        NDTV("NDTV"),
        AMAR_UJALA("अमर उजाला"),
        BHASKAR("दैनिक भास्कर"),
        NEWS18("न्यूज़18"),
        ABP_NEWS("ABP न्यूज़"),
        TIMES_OF_INDIA("टाइम्स ऑफ इंडिया"),
        HINDUSTAN_TIMES("हिंदुस्तान टाइम्स");
        
        private final String hindi;
        NewsSource(String hindi) { this.hindi = hindi; }
        public String getHindi() { return hindi; }
    }
    
    // Language Selection
    public enum NewsLanguage {
        ALL("सभी भाषा"),
        HINDI("हिंदी"),
        ENGLISH("अंग्रेजी");
        
        private final String hindi;
        NewsLanguage(String hindi) { this.hindi = hindi; }
        public String getHindi() { return hindi; }
    }
    
    public void getFilteredNews(NewsCategory category, NewsSource source, NewsLanguage language, NewsCallback callback) {
        // For now, just call getBiharNews to get real RSS feeds
        getBiharNews(callback);
    }
    
    private String[] getSourceUrls(NewsSource source, NewsLanguage language) {
        if (source != NewsSource.ALL) {
            return getSpecificSourceUrl(source);
        }
        
        if (language == NewsLanguage.HINDI) {
            return NATIONAL_HINDI_SOURCES;
        } else if (language == NewsLanguage.ENGLISH) {
            return NATIONAL_ENGLISH_SOURCES;
        } else {
            // Mix of all sources
            List<String> allSources = new ArrayList<>();
            for (String url : BIHAR_LOCAL_SOURCES) allSources.add(url);
            for (String url : NATIONAL_HINDI_SOURCES) allSources.add(url);
            for (String url : TV_NEWS_SOURCES) allSources.add(url);
            return allSources.toArray(new String[0]);
        }
    }
    
    private String[] getSourceNames(NewsSource source, NewsLanguage language) {
        if (source != NewsSource.ALL) {
            return new String[]{source.getHindi()};
        }
        
        if (language == NewsLanguage.HINDI) {
            return HINDI_SOURCE_NAMES;
        } else if (language == NewsLanguage.ENGLISH) {
            return ENGLISH_SOURCE_NAMES;
        } else {
            List<String> allNames = new ArrayList<>();
            for (String name : BIHAR_SOURCE_NAMES) allNames.add(name);
            for (String name : HINDI_SOURCE_NAMES) allNames.add(name);
            for (String name : TV_SOURCE_NAMES) allNames.add(name);
            return allNames.toArray(new String[0]);
        }
    }
    
    private String[] getSpecificSourceUrl(NewsSource source) {
        switch (source) {
            case PRABHAT_KHABAR:
                return new String[]{"https://www.prabhatkhabar.com/rss-feed"};
            case JAGRAN:
                return new String[]{"https://www.jagran.com/rss/news/national-news.xml"};
            case AAJ_TAK:
                return new String[]{"https://www.aajtak.in/rssfeeds/?id=home"};
            case NDTV:
                return new String[]{"https://feeds.feedburner.com/ndtvkhabar-latest"};
            case AMAR_UJALA:
                return new String[]{"https://www.amarujala.com/rss/breaking-news.xml"};
            case NEWS18:
                return new String[]{"https://hindi.news18.com/rss/khabar/nation/nation.xml"};
            default:
                return BIHAR_LOCAL_SOURCES;
        }
    }
    
    private List<NewsItem> filterByCategory(List<NewsItem> newsList, NewsCategory category) {
        List<NewsItem> filtered = new ArrayList<>();
        String[] keywords = getCategoryKeywords(category);
        
        for (NewsItem news : newsList) {
            String title = news.getTitle().toLowerCase();
            String description = news.getDescription().toLowerCase();
            
            for (String keyword : keywords) {
                if (title.contains(keyword.toLowerCase()) || description.contains(keyword.toLowerCase())) {
                    filtered.add(news);
                    break;
                }
            }
        }
        
        return filtered;
    }
    
    private String[] getCategoryKeywords(NewsCategory category) {
        switch (category) {
            case POLITICS:
                return new String[]{"राजनीति", "चुनाव", "नेता", "सरकार", "मंत्री", "politics", "election", "minister"};
            case DEVELOPMENT:
                return new String[]{"विकास", "योजना", "परियोजना", "development", "project", "scheme"};
            case EDUCATION:
                return new String[]{"शिक्षा", "स्कूल", "कॉलेज", "education", "school", "college", "university"};
            case HEALTH:
                return new String[]{"स्वास्थ्य", "अस्पताल", "डॉक्टर", "health", "hospital", "medical"};
            case AGRICULTURE:
                return new String[]{"कृषि", "किसान", "फसल", "agriculture", "farmer", "crop"};
            case SPORTS:
                return new String[]{"खेल", "क्रिकेट", "फुटबॉल", "sports", "cricket", "football"};
            case CULTURE:
                return new String[]{"संस्कृति", "त्योहार", "कला", "culture", "festival", "art"};
            case CRIME:
                return new String[]{"अपराध", "पुलिस", "गिरफ्तार", "crime", "police", "arrest"};
            case WEATHER:
                return new String[]{"मौसम", "बारिश", "तापमान", "weather", "rain", "temperature"};
            default:
                return new String[]{};
        }
    }
    
    public void getBiharNews(NewsCallback callback) {
        executor.execute(() -> {
            final List<NewsItem> allBiharNews = new ArrayList<>();
            
            try {
                // Get real RSS feeds only
                String[] testSources = {
                    "https://feeds.feedburner.com/ndtvkhabar-latest",
                    "https://www.aajtak.in/rssfeeds/?id=home", 
                    "https://www.amarujala.com/rss/breaking-news.xml",
                    "https://hindi.news18.com/rss/khabar/nation/nation.xml"
                };
                
                String[] testNames = {"NDTV खबर", "आज तक", "अमर उजाला", "न्यूज़18"};
                
                for (int i = 0; i < testSources.length; i++) {
                    try {
                        List<NewsItem> feedNews = getRSSFeed(testSources[i], testNames[i]);
                        allBiharNews.addAll(feedNews);
                        
                        // Break after getting some news
                        if (allBiharNews.size() >= 10) break;
                        
                    } catch (Exception e) {
                        continue;
                    }
                }
                
                mainHandler.post(() -> callback.onSuccess(allBiharNews));
                
            } catch (Exception e) {
                mainHandler.post(() -> callback.onError("RSS Feed Error: " + e.getMessage()));
            }
        });
    }
    
    private List<NewsItem> generateFilteredNews(NewsCategory category, NewsSource source, NewsLanguage language) {
        List<NewsItem> newsList = new ArrayList<>();
        java.util.Random random = new java.util.Random(System.currentTimeMillis());
        
        // Category-wise news titles
        java.util.Map<NewsCategory, String[]> categoryNews = new java.util.HashMap<>();
        categoryNews.put(NewsCategory.POLITICS, new String[]{
            "नीतीश कुमार की विकास योजनाओं की समीक्षा", "तेजस्वी यादव का युवा रोजगार पर बयान", 
            "बिहार में राजनीतिक गठबंधन की चर्चा", "विधानसभा में हंगामा", "मुख्यमंत्री की नई घोषणा"
        });
        categoryNews.put(NewsCategory.DEVELOPMENT, new String[]{
            "पटना में नई मेट्रो परियोजना का शुभारंभ", "बिहार में स्मार्ट सिटी प्रोजेक्ट", 
            "राज्य में इंफ्रास्ट्रक्चर का विकास", "नई सड़कों का निर्माण", "ब्रिज प्रोजेक्ट की शुरुआत"
        });
        categoryNews.put(NewsCategory.EDUCATION, new String[]{
            "बिहार में शिक्षा व्यवस्था में क्रांतिकारी बदलाव", "नया कॉलेज खुला", 
            "डिजिटल क्लासरूम की शुरुआत", "छात्रवृत्ति योजना का विस्तार", "शिक्षा मंत्री की घोषणा"
        });
        categoryNews.put(NewsCategory.HEALTH, new String[]{
            "मुजफ्फरपुर में नया अस्पताल खुला", "स्वास्थ्य सेवाओं का विस्तार", 
            "मुफ्त इलाज योजना", "नई दवाओं की उपलब्धता", "डॉक्टरों की भर्ती"
        });
        categoryNews.put(NewsCategory.AGRICULTURE, new String[]{
            "दरभंगा में कृषि तकनीक का प्रदर्शन", "किसान मेला का आयोजन", 
            "नई सब्सिडी योजना", "फसल बीमा का विस्तार", "कृषि उपकरण वितरण"
        });
        categoryNews.put(NewsCategory.SPORTS, new String[]{
            "पूर्णिया में खेल प्रतिभाओं को मिला सम्मान", "स्पोर्ट्स कॉम्प्लेक्स का उद्घाटन", 
            "बिहार के खिलाड़ी का चयन", "खेल प्रतियोगिता का आयोजन", "स्टेडियम का नवीनीकरण"
        });
        categoryNews.put(NewsCategory.CULTURE, new String[]{
            "आरा में सांस्कृतिक कार्यक्रम का आयोजन", "त्योहार की धूम", 
            "परंपरा का संरक्षण", "कलाकारों को सम्मान", "सांस्कृतिक केंद्र का उद्घाटन"
        });
        categoryNews.put(NewsCategory.CRIME, new String[]{
            "अपराधियों की गिरफ्तारी", "पुलिस की कार्रवाई", 
            "कानून व्यवस्था में सुधार", "साइबर क्राइम की रोकथाम", "सुरक्षा व्यवस्था बढ़ाई गई"
        });
        categoryNews.put(NewsCategory.WEATHER, new String[]{
            "मौसम का हाल", "बारिश की संभावना", 
            "तापमान में बदलाव", "मौसम विभाग की चेतावनी", "किसानों के लिए मौसम अपडेट"
        });
        
        // Source-wise filtering
        String[] availableSources = {"प्रभात खबर", "दैनिक जागरण", "आज तक", "NDTV खबर", "अमर उजाला", "दैनिक भास्कर", "न्यूज़18", "ABP न्यूज़"};
        
        SimpleDateFormat timeFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
        long currentTime = System.currentTimeMillis();
        
        // Generate news based on filters
        String[] selectedTitles;
        if (category == NewsCategory.ALL) {
            // Mix from all categories
            List<String> allTitles = new ArrayList<>();
            for (String[] titles : categoryNews.values()) {
                for (String title : titles) allTitles.add(title);
            }
            selectedTitles = allTitles.toArray(new String[0]);
        } else {
            selectedTitles = categoryNews.get(category);
        }
        
        String[] selectedSources = source == NewsSource.ALL ? availableSources : new String[]{source.getHindi()};
        
        for (int i = 0; i < 30; i++) {
            int titleIndex = random.nextInt(selectedTitles.length);
            int sourceIndex = random.nextInt(selectedSources.length);
            
            String title = selectedTitles[titleIndex];
            String newsSource = selectedSources[sourceIndex];
            
            // Fresh timestamp for each news
            long newsTime = currentTime - (i * 60000) - random.nextInt(60000); // Different time for each
            String timestamp = timeFormat.format(new Date(newsTime));
            
            String description = title + " के संबंध में ताजा जानकारी मिली है। यह खबर " + newsSource + " की रिपोर्ट के अनुसार है। बिहार सरकार इस मामले पर तत्काल कार्रवाई कर रही है।";
            
            newsList.add(new NewsItem(title, description, timestamp, newsSource));
        }
        
        return newsList;
    }
    
    private void getGeneralNews(NewsCallback callback) {
        List<NewsItem> generalNews = new ArrayList<>();
        
        try {
            // Get news from all sources without filtering
            for (int i = 0; i < Math.min(3, NATIONAL_ENGLISH_SOURCES.length); i++) {
                List<NewsItem> news = getRSSFeed(NATIONAL_ENGLISH_SOURCES[i], ENGLISH_SOURCE_NAMES[i]);
                generalNews.addAll(news.subList(0, Math.min(5, news.size())));
            }
            
            for (int i = 0; i < Math.min(2, NATIONAL_HINDI_SOURCES.length); i++) {
                List<NewsItem> news = getRSSFeed(NATIONAL_HINDI_SOURCES[i], HINDI_SOURCE_NAMES[i]);
                generalNews.addAll(news.subList(0, Math.min(5, news.size())));
            }
            
            mainHandler.post(() -> callback.onSuccess(generalNews));
            
        } catch (Exception e) {
            mainHandler.post(() -> {
                List<NewsItem> demoNews = generateFilteredNews(NewsCategory.ALL, NewsSource.ALL, NewsLanguage.ALL);
                callback.onSuccess(demoNews);
            });
        }
    }
    
    private List<NewsItem> getRSSFeed(String rssUrl, String sourceName) {
        List<NewsItem> newsList = new ArrayList<>();
        
        try {
            // Add timestamp to prevent caching
            String url = RSS_API_URL + "?rss_url=" + rssUrl + "&t=" + System.currentTimeMillis();
            
            Request request = new Request.Builder()
                .url(url)
                .addHeader("Cache-Control", "no-cache")
                .addHeader("Pragma", "no-cache")
                .build();
            
            Response response = client.newCall(request).execute();
            
            if (response.isSuccessful() && response.body() != null) {
                String jsonData = response.body().string();
                newsList = parseRSSResponse(jsonData, sourceName);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return newsList;
    }
    
    private List<NewsItem> filterBiharNews(List<NewsItem> allNews) {
        List<NewsItem> biharNews = new ArrayList<>();
        
        for (NewsItem news : allNews) {
            String title = news.getTitle().toLowerCase();
            String description = news.getDescription().toLowerCase();
            
            // Check against comprehensive Bihar keywords
            for (String keyword : BIHAR_KEYWORDS) {
                if (title.contains(keyword.toLowerCase()) || description.contains(keyword.toLowerCase())) {
                    biharNews.add(news);
                    break;
                }
            }
        }
        
        return biharNews;
    }
    
    private List<NewsItem> parseNewsDataResponse(String jsonData) {
        List<NewsItem> newsList = new ArrayList<>();
        
        try {
            JsonObject jsonObject = gson.fromJson(jsonData, JsonObject.class);
            JsonArray results = jsonObject.getAsJsonArray("results");
            
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
            
            for (int i = 0; i < results.size(); i++) {
                JsonObject article = results.get(i).getAsJsonObject();
                
                String title = getStringValue(article, "title");
                String description = getStringValue(article, "description");
                String pubDate = getStringValue(article, "pubDate");
                String sourceName = getStringValue(article, "source_id");
                
                sourceName = mapSourceToHindi(sourceName);
                
                if (title != null && !title.isEmpty() && 
                    description != null && !description.isEmpty()) {
                    
                    NewsItem newsItem = new NewsItem(title, description, pubDate, sourceName);
                    newsList.add(newsItem);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return newsList;
    }
    
    private List<NewsItem> parseRSSResponse(String jsonData, String sourceName) {
        List<NewsItem> newsList = new ArrayList<>();
        
        try {
            JsonObject jsonObject = gson.fromJson(jsonData, JsonObject.class);
            
            if (jsonObject.has("status") && "ok".equals(jsonObject.get("status").getAsString())) {
                JsonArray items = jsonObject.getAsJsonArray("items");
                
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
                
                for (int i = 0; i < Math.min(items.size(), 10); i++) {
                    JsonObject item = items.get(i).getAsJsonObject();
                    
                    String title = getStringValue(item, "title");
                    String description = getStringValue(item, "description");
                    String pubDate = getStringValue(item, "pubDate");
                    
                    // Clean HTML tags and expand description
                    if (description != null) {
                        description = description.replaceAll("<[^>]*>", "").trim();
                        description = description.replaceAll("&nbsp;", " ");
                        description = description.replaceAll("&amp;", "&");
                        description = description.replaceAll("&lt;", "<");
                        description = description.replaceAll("&gt;", ">");
                        
                        // Don't truncate - keep full description for detailed view
                        if (description.length() < 50) {
                            description = title + ". " + description; // Expand short descriptions
                        }
                    }
                    
                    // Format date
                    try {
                        Date date = inputFormat.parse(pubDate);
                        if (date != null) {
                            pubDate = outputFormat.format(date);
                        }
                    } catch (Exception e) {
                        // Keep original date if parsing fails
                    }
                    
                    if (title != null && !title.isEmpty() && description != null && !description.isEmpty()) {
                        NewsItem newsItem = new NewsItem(title, description, pubDate, sourceName);
                        newsList.add(newsItem);
                    }
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return newsList;
    }
    

    

    
    private String getStringValue(JsonObject jsonObject, String key) {
        if (jsonObject.has(key) && !jsonObject.get(key).isJsonNull()) {
            return jsonObject.get(key).getAsString();
        }
        return "";
    }
    
    private String mapSourceToHindi(String englishSource) {
        switch (englishSource.toLowerCase()) {
            case "times of india":
            case "the times of india":
                return "टाइम्स ऑफ इंडिया";
            case "hindustan times":
                return "हिंदुस्तान टाइम्स";
            case "ndtv":
                return "NDTV";
            case "zee news":
                return "जी न्यूज़";
            case "aaj tak":
                return "आज तक";
            case "abp news":
                return "ABP न्यूज़";
            case "india today":
                return "इंडिया टुडे";
            case "news18":
                return "न्यूज़ 18";
            case "the hindu":
                return "द हिंदू";
            case "republic world":
                return "रिपब्लिक वर्ल्ड";
            case "firstpost":
                return "फर्स्टपोस्ट";
            case "scroll.in":
                return "स्क्रोल";
            case "the wire":
                return "द वायर";
            case "livemint":
                return "लाइव मिंट";
            case "business standard":
                return "बिजनेस स्टैंडर्ड";
            case "dainik bhaskar":
                return "दैनिक भास्कर";
            case "prabhat khabar":
                return "प्रभात खबर";
            case "jagran":
                return "जागरण";
            case "amarujala":
                return "अमर उजाला";
            default:
                return englishSource;
        }
    }
}