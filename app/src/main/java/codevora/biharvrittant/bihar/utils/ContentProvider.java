package codevora.biharvrittant.bihar.utils;

import android.content.Context;

public class ContentProvider {
    
    private Context context;
    private LanguageManager languageManager;
    
    public ContentProvider(Context context) {
        this.context = context;
        this.languageManager = LanguageManager.getInstance(context);
    }
    
    // About Bihar Content
    public String getBiharHistoryTitle() {
        return languageManager.isHindi() ? "🏛️ बिहार का इतिहास" : "🏛️ History of Bihar";
    }
    
    public String getBiharHistoryDesc() {
        return languageManager.isHindi() ? 
            "प्राचीन मगध साम्राज्य से लेकर आधुनिक बिहार तक का गौरवशाली इतिहास।" :
            "Glorious history from ancient Magadh empire to modern Bihar.";
    }
    
    public String getGeographyTitle() {
        return languageManager.isHindi() ? "🌍 भूगोल और जलवायु" : "🌍 Geography and Climate";
    }
    
    public String getGeographyDesc() {
        return languageManager.isHindi() ? 
            "गंगा के मैदान में स्थित बिहार की भौगोलिक विशेषताएं और जलवायु।" :
            "Geographical features and climate of Bihar located in the Ganges plains.";
    }
    
    public String getPopulationTitle() {
        return languageManager.isHindi() ? "👥 जनसंख्या और भाषा" : "👥 Population and Language";
    }
    
    public String getPopulationDesc() {
        return languageManager.isHindi() ? 
            "बिहार की जनसंख्या, भाषाएं और सामाजिक संरचना की जानकारी।" :
            "Information about Bihar's population, languages and social structure.";
    }
    
    public String getPoliticalTitle() {
        return languageManager.isHindi() ? "🏛️ राजनीतिक व्यवस्था" : "🏛️ Political System";
    }
    
    public String getPoliticalDesc() {
        return languageManager.isHindi() ? 
            "बिहार की राजनीतिक संरचना, विधानसभा और प्रशासनिक व्यवस्था।" :
            "Bihar's political structure, assembly and administrative system.";
    }
    
    // Culture Content
    public String getFolkArtsTitle() {
        return languageManager.isHindi() ? "🎭 लोक कलाएं" : "🎭 Folk Arts";
    }
    
    public String getFolkArtsDesc() {
        return languageManager.isHindi() ? 
            "मधुबनी पेंटिंग, भोजपुरी संस्कृति, और पारंपरिक कलाओं की समृद्ध विरासत।" :
            "Rich heritage of Madhubani painting, Bhojpuri culture, and traditional arts.";
    }
    
    public String getFestivalsTitle() {
        return languageManager.isHindi() ? "🎪 त्योहार और उत्सव" : "🎪 Festivals and Celebrations";
    }
    
    public String getFestivalsDesc() {
        return languageManager.isHindi() ? 
            "छठ पूजा, दुर्गा पूजा, होली और अन्य पारंपरिक त्योहारों का महत्व।" :
            "Significance of Chhath Puja, Durga Puja, Holi and other traditional festivals.";
    }
    
    public String getMusicTitle() {
        return languageManager.isHindi() ? "🎵 संगीत और नृत्य" : "🎵 Music and Dance";
    }
    
    public String getMusicDesc() {
        return languageManager.isHindi() ? 
            "भोजपुरी संगीत, मैथिली गीत और पारंपरिक नृत्य शैलियां।" :
            "Bhojpuri music, Maithili songs and traditional dance styles.";
    }
    
    public String getCuisineTitle() {
        return languageManager.isHindi() ? "🍛 व्यंजन और भोजन" : "🍛 Cuisine and Food";
    }
    
    public String getCuisineDesc() {
        return languageManager.isHindi() ? 
            "लिट्टी चोखा, सत्तू, और बिहार के प्रसिद्ध पारंपरिक व्यंजन।" :
            "Litti Chokha, Sattu, and famous traditional dishes of Bihar.";
    }
    
    // Economy Content
    public String getAgricultureTitle() {
        return languageManager.isHindi() ? "🌾 कृषि और फसलें" : "🌾 Agriculture and Crops";
    }
    
    public String getAgricultureDesc() {
        return languageManager.isHindi() ? 
            "धान, गेहूं, मक्का, दलहन और तिलहन की खेती और उत्पादन।" :
            "Cultivation and production of rice, wheat, maize, pulses and oilseeds.";
    }
    
    public String getIndustryTitle() {
        return languageManager.isHindi() ? "🏭 उद्योग और व्यापार" : "🏭 Industry and Trade";
    }
    
    public String getIndustryDesc() {
        return languageManager.isHindi() ? 
            "चीनी, जूट, कपड़ा और अन्य उद्योगों का विकास।" :
            "Development of sugar, jute, textile and other industries.";
    }
    
    public String getEconomicTitle() {
        return languageManager.isHindi() ? "💰 आर्थिक विकास" : "💰 Economic Development";
    }
    
    public String getEconomicDesc() {
        return languageManager.isHindi() ? 
            "बिहार की आर्थिक नीतियां, विकास दर और भविष्य की योजनाएं।" :
            "Bihar's economic policies, growth rate and future plans.";
    }
    
    public String getInnovationTitle() {
        return languageManager.isHindi() ? "🚀 नवाचार और तकनीक" : "🚀 Innovation and Technology";
    }
    
    public String getInnovationDesc() {
        return languageManager.isHindi() ? 
            "डिजिटल बिहार, स्टार्टअप और तकनीकी विकास की पहल।" :
            "Digital Bihar, startup and technological development initiatives.";
    }
    
    // Government Content
    public String getCMOfficeTitle() {
        return languageManager.isHindi() ? "🏢 मुख्यमंत्री कार्यालय" : "🏢 Chief Minister's Office";
    }
    
    public String getCMOfficeDesc() {
        return languageManager.isHindi() ? 
            "बिहार के मुख्यमंत्री, उपमुख्यमंत्री और मंत्रिमंडल की जानकारी।" :
            "Information about Bihar's Chief Minister, Deputy CM and Cabinet.";
    }
    
    public String getCabinetTitle() {
        return languageManager.isHindi() ? "🏢 बिहार कैबिनेट" : "🏢 Bihar Cabinet";
    }
    
    public String getCabinetDesc() {
        return languageManager.isHindi() ? 
            "बिहार के मंत्रियों की सूची, विभाग और जिम्मेदारियां।" :
            "List of Bihar ministers, departments and responsibilities.";
    }
    
    public String getAssemblyTitle() {
        return languageManager.isHindi() ? "🏛️ बिहार विधानसभा" : "🏛️ Bihar Assembly";
    }
    
    public String getAssemblyDesc() {
        return languageManager.isHindi() ? 
            "बिहार विधानसभा, विधायक, अध्यक्ष और विधानसभा की कार्यप्रणाली।" :
            "Bihar Assembly, MLAs, Speaker and assembly procedures.";
    }
    
    // Button Text
    public String getReadMoreText() {
        return languageManager.isHindi() ? "विस्तार से पढ़ें" : "Read More";
    }
    
    public String getExploreMoreText() {
        return languageManager.isHindi() ? "और जानें" : "Explore More";
    }
    
    public String getViewDetailsText() {
        return languageManager.isHindi() ? "अधिक जानकारी" : "View Details";
    }
}