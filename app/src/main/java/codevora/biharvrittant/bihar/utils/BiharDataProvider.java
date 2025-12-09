package codevora.biharvrittant.bihar.utils;

import java.util.ArrayList;
import java.util.List;

public class BiharDataProvider {
    
    public static class InfoItem {
        private String title;
        private String description;
        
        public InfoItem(String title, String description) {
            this.title = title;
            this.description = description;
        }
        
        public String getTitle() { return title; }
        public String getDescription() { return description; }
    }
    
    public static List<InfoItem> getSectionData(String section) {
        List<InfoItem> items = new ArrayList<>();
        
        switch (section) {
            case "departments":
                items.add(new InfoItem("🏛️ कृषि विभाग", "फसल उत्पादन, किसान कल्याण, कृषि अनुसंधान और विकास"));
                items.add(new InfoItem("🎓 शिक्षा विभाग", "प्राथमिक, माध्यमिक और उच्च शिक्षा का संचालन"));
                items.add(new InfoItem("🏭 उद्योग विभाग", "औद्योगिक विकास, निवेश प्रोत्साहन, MSME सहायता"));
                items.add(new InfoItem("🏥 स्वास्थ्य विभाग", "सार्वजनिक स्वास्थ्य सेवाएं, अस्पताल प्रबंधन"));
                items.add(new InfoItem("🏠 गृह विभाग", "कानून व्यवस्था, पुलिस प्रशासन, जेल प्रबंधन"));
                items.add(new InfoItem("🌾 ग्रामीण विकास", "पंचायती राज, ग्रामीण रोजगार, आवास योजनाएं"));
                break;
                
            case "economy":
                items.add(new InfoItem("🌾 कृषि अर्थव्यवस्था", "धान, गेहूं, मक्का - बिहार की मुख्य फसलें और उत्पादन"));
                items.add(new InfoItem("🥜 प्रमुख उत्पाद", "मखाना, लीची, केला, गन्ना, रेशम, मधु, मछली"));
                items.add(new InfoItem("🏭 औद्योगिक क्षेत्र", "Industrial Parks, SEZ, MSME हब्स और विकास क्षेत्र"));
                items.add(new InfoItem("💼 रोजगार योजनाएं", "Skill Development, Start-Up Bihar, रोजगार मिशन"));
                items.add(new InfoItem("📊 आर्थिक आंकड़े", "GDP, Per Capita Income, विकास दर और निवेश"));
                break;
                
            case "infrastructure":
                items.add(new InfoItem("🛣️ सड़क परिवहन", "NH, SH, गांव तक सड़क संपर्क, पुल निर्माण"));
                items.add(new InfoItem("🚂 रेल नेटवर्क", "मुख्य रेलवे स्टेशन, नई लाइनें, हाई-स्पीड कॉरिडोर"));
                items.add(new InfoItem("✈️ हवाई अड्डे", "पटना एयरपोर्ट, गया एयरपोर्ट, नए एयरपोर्ट प्रोजेक्ट"));
                items.add(new InfoItem("🏙️ स्मार्ट सिटी", "पटना, मुजफ्फरपुर, भागलपुर - डिजिटल इंफ्रास्ट्रक्चर"));
                items.add(new InfoItem("⚡ बिजली व पानी", "Power Grid, जल आपूर्ति, Har Ghar Bijli योजना"));
                break;
                
            case "demographics":
                items.add(new InfoItem("👥 जनसंख्या", "10.4 करोड़ - भारत की तीसरी सबसे बड़ी आबादी"));
                items.add(new InfoItem("🏘️ ग्रामीण-शहरी", "89% ग्रामीण, 11% शहरी जनसंख्या वितरण"));
                items.add(new InfoItem("📚 साक्षरता", "63.8% साक्षरता दर, महिला साक्षरता में सुधार"));
                items.add(new InfoItem("👨👩 लिंगानुपात", "918 महिलाएं प्रति 1000 पुरुष"));
                items.add(new InfoItem("🏛️ जाति वितरण", "SC/ST/OBC/General - सामाजिक संरचना"));
                break;
                
            case "technology":
                items.add(new InfoItem("💻 IT पार्क", "पटना IT City, साइबर सिटी, टेक हब्स"));
                items.add(new InfoItem("🚀 स्टार्टअप", "Bihar Startup Policy, इनक्यूबेशन सेंटर"));
                items.add(new InfoItem("📱 डिजिटल सेवाएं", "e-Governance, Digital Bihar, Online Services"));
                items.add(new InfoItem("🌐 इंटरनेट कनेक्टिविटी", "Broadband, Mobile Network, Digital Literacy"));
                items.add(new InfoItem("🔬 अनुसंधान केंद्र", "IIT Patna, NIT, Research Institutes"));
                break;
                
            case "knowledge":
                items.add(new InfoItem("❓ बिहार क्विज", "इतिहास, भूगोल, संस्कृति पर आधारित प्रश्न"));
                items.add(new InfoItem("📖 रोचक तथ्य", "बिहार के अनोखे और दिलचस्प तथ्य"));
                items.add(new InfoItem("🎯 प्रतियोगी परीक्षा", "BPSC, BSSC, Railway के लिए Static GK"));
                items.add(new InfoItem("📅 ऐतिहासिक घटनाएं", "प्राचीन काल से आधुनिक युग तक की टाइमलाइन"));
                items.add(new InfoItem("🏆 उपलब्धियां", "शिक्षा, खेल, कला में बिहार की सफलताएं"));
                break;
                
            case "pride":
                items.add(new InfoItem("🇮🇳 स्वतंत्रता सेनानी", "डॉ. राजेंद्र प्रसाद, जयप्रकाश नारायण, कुंवर सिंह"));
                items.add(new InfoItem("🔬 वैज्ञानिक व कलाकार", "आर्यभट्ट, वाल्मीकि, विद्यापति, तुलसीदास"));
                items.add(new InfoItem("🏏 खेल व्यक्तित्व", "MS Dhoni, Shreyas Iyer के बिहार कनेक्शन"));
                items.add(new InfoItem("🏅 GI टैग उत्पाद", "मखाना, मधुबनी पेंटिंग, शाही लीची"));
                items.add(new InfoItem("🎭 सांस्कृतिक धरोहर", "बिहारी भाषा, लोक संगीत, पारंपरिक कलाएं"));
                break;
                
            case "global":
                items.add(new InfoItem("🌍 प्रवासी बिहारी", "विदेशों में बसे बिहारी समुदाय का योगदान"));
                items.add(new InfoItem("🏛️ बौद्ध पर्यटन", "बोधगया - अंतरराष्ट्रीय बौद्ध तीर्थ केंद्र"));
                items.add(new InfoItem("🤝 अंतरराष्ट्रीय संबंध", "Sister State agreements, Cultural exchanges"));
                items.add(new InfoItem("💼 निर्यात व्यापार", "कृषि उत्पाद, हस्तशिल्प का निर्यात"));
                items.add(new InfoItem("🎓 शिक्षा आदान-प्रदान", "International students, Research collaborations"));
                break;
                
            case "gallery":
                items.add(new InfoItem("🎪 त्योहारी तस्वीरें", "छठ पूजा, दुर्गा पूजा, होली के रंगबिरंगे चित्र"));
                items.add(new InfoItem("🏛️ ऐतिहासिक स्मारक", "नालंदा, राजगीर, वैशाली की तस्वीरें"));
                items.add(new InfoItem("🎨 सांस्कृतिक कलाकृति", "मधुबनी पेंटिंग, टिकुली आर्ट, सुजनी"));
                items.add(new InfoItem("📹 वीडियो संग्रह", "बिहार की संस्कृति, त्योहार, स्थानों के वीडियो"));
                items.add(new InfoItem("📸 फोटो गैलरी", "प्राकृतिक सुंदरता, लोक जीवन की झलकियां"));
                break;
                
            case "statistics":
                items.add(new InfoItem("📊 जनगणना डेटा", "2011 की जनगणना + 2025 तक के अपडेट"));
                items.add(new InfoItem("📈 जिलेवार आंकड़े", "साक्षरता, GDP, रोजगार के जिलेवार आंकड़े"));
                items.add(new InfoItem("🏥 स्वास्थ्य सूचकांक", "Infant Mortality, Life Expectancy, Health Index"));
                items.add(new InfoItem("🎓 शिक्षा सूचकांक", "Enrollment Rate, Dropout Rate, Quality Index"));
                items.add(new InfoItem("📊 ग्राफ व चार्ट", "विकास के आंकड़ों का visual representation"));
                break;
                
            case "geography":
                items.add(new InfoItem("🌊 प्रमुख नदियाँ", "गंगा, कोसी, सोन, गंडक - बिहार की जीवनदायिनी नदियाँ"));
                items.add(new InfoItem("🌡️ जलवायु व कृषि", "उष्णकटिबंधीय जलवायु, मानसूनी वर्षा, कृषि क्षेत्र"));
                items.add(new InfoItem("🌲 वन व अभयारण्य", "वाल्मीकि राष्ट्रीय उद्यान, राजगीर जू सफारी"));
                items.add(new InfoItem("⚠️ पर्यावरणीय चुनौतियाँ", "बाढ़, सूखाड़, जल संरक्षण, प्रदूषण नियंत्रण"));
                items.add(new InfoItem("🌍 भौगोलिक विशेषताएँ", "गंगा का मैदान, पहाड़ी क्षेत्र, मिट्टी की गुणवत्ता"));
                break;
        }
        
        return items;
    }
}