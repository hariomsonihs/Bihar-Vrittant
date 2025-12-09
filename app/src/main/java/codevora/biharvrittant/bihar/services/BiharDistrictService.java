package codevora.biharvrittant.bihar.services;

import org.osmdroid.util.GeoPoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import codevora.biharvrittant.bihar.models.BiharDistrict;

public class BiharDistrictService {
    
    private static BiharDistrictService instance;
    private Map<String, BiharDistrict> districts;
    
    private BiharDistrictService() {
        initializeAllDistricts();
    }
    
    public static BiharDistrictService getInstance() {
        if (instance == null) {
            instance = new BiharDistrictService();
        }
        return instance;
    }
    
    public Map<String, BiharDistrict> getAllDistricts() {
        return districts;
    }
    
    public BiharDistrict getDistrict(String name) {
        return districts.get(name.toLowerCase());
    }
    
    public List<BiharDistrict> searchDistricts(String query) {
        List<BiharDistrict> results = new ArrayList<>();
        String searchTerm = query.toLowerCase().trim();
        
        for (BiharDistrict district : districts.values()) {
            if (district.getName().toLowerCase().contains(searchTerm) ||
                district.getEnglishName().toLowerCase().contains(searchTerm)) {
                results.add(district);
            }
        }
        return results;
    }
    
    private void initializeAllDistricts() {
        districts = new HashMap<>();
        
        // All 38 districts of Bihar with updated accurate data (2011 Census)
        addDistrict("araria", "अररिया", "Araria", 
                new GeoPoint(26.1478, 87.5119), "28,11,569", "2,829", "अररिया",
                "जूट उत्पादन, महानंदा नदी, सीमावर्ती जिला");
        
        addDistrict("arwal", "अरवल", "Arwal",
                new GeoPoint(25.2561, 84.6819), "6,99,000", "637", "अरवल",
                "कृषि प्रधान, छोटा जिला, धान उत्पादन");
        
        addDistrict("aurangabad", "औरंगाबाद", "Aurangabad",
                new GeoPoint(24.7521, 84.3742), "25,40,073", "3,303", "औरंगाबाद",
                "देव सूर्य मंदिर, सोन नदी, ऐतिहासिक स्थल");
        
        addDistrict("banka", "बांका", "Banka",
                new GeoPoint(24.8881, 86.9194), "20,34,763", "3,018", "बांका",
                "पहाड़ी क्षेत्र, वन संपदा, खनिज भंडार");
        
        addDistrict("begusarai", "बेगूसराय", "Begusarai",
                new GeoPoint(25.4182, 86.1272), "29,70,541", "1,917", "बेगूसराय",
                "औद्योगिक शहर, तेल रिफाइनरी, गंगा तट");
        
        addDistrict("bhagalpur", "भागलपुर", "Bhagalpur",
                new GeoPoint(25.2425, 86.9842), "30,37,766", "2,569", "भागलपुर",
                "सिल्क सिटी, विक्रमशिला विश्वविद्यालय, गंगा डॉल्फिन");
        
        addDistrict("bhojpur", "भोजपुर", "Bhojpur",
                new GeoPoint(25.5565, 84.6632), "27,28,407", "2,473", "आरा",
                "वीर कुंवर सिंह, सोन नदी, चावल उत्पादन");
        
        addDistrict("buxar", "बक्सर", "Buxar",
                new GeoPoint(25.5626, 83.9712), "17,06,352", "1,624", "बक्सर",
                "बक्सर का युद्ध, गंगा तट, ऐतिहासिक महत्व");
        
        addDistrict("darbhanga", "दरभंगा", "Darbhanga",
                new GeoPoint(26.1542, 85.8918), "39,37,385", "2,278", "दरभंगा",
                "मिथिला की राजधानी, मधुबनी पेंटिंग, राम मंदिर");
        
        addDistrict("east_champaran", "पूर्वी चम्पारण", "East Champaran",
                new GeoPoint(26.6649, 84.9196), "50,99,371", "3,969", "मोतिहारी",
                "महात्मा गांधी सत्याग्रह, चीनी मिल, नील की खेती");
        
        addDistrict("gaya", "गया", "Gaya",
                new GeoPoint(24.7914, 85.0002), "43,91,418", "4,978", "गया",
                "बोधगया, विष्णुपद मंदिर, महाबोधि मंदिर, फल्गु नदी");
        
        addDistrict("gopalganj", "गोपालगंज", "Gopalganj",
                new GeoPoint(26.4669, 84.4331), "25,62,012", "2,033", "गोपालगंज",
                "तामसी नदी, कृषि प्रधान, चीनी उत्पादन");
        
        addDistrict("jamui", "जमुई", "Jamui",
                new GeoPoint(24.9267, 86.2239), "17,60,405", "3,099", "जमुई",
                "पहाड़ी इलाका, वन क्षेत्र, खनिज संपदा");
        
        addDistrict("jehanabad", "जहानाबाद", "Jehanabad",
                new GeoPoint(25.2081, 84.9871), "11,25,313", "1,569", "जहानाबाद",
                "कृषि प्रधान, धान उत्पादन, छोटा जिला");
        
        addDistrict("kaimur", "कैमूर", "Kaimur",
                new GeoPoint(25.0311, 83.6142), "16,26,384", "3,363", "भभुआ",
                "कैमूर पहाड़ी, वन क्षेत्र, जलप्रपात");
        
        addDistrict("katihar", "कटिहार", "Katihar",
                new GeoPoint(25.5394, 87.5789), "30,71,029", "3,056", "कटिहार",
                "रेल जंक्शन, जूट मिल, महानंदा नदी");
        
        addDistrict("kishanganj", "किशनगंज", "Kishanganj",
                new GeoPoint(26.1055, 87.9526), "16,90,400", "1,884", "किशनगंज",
                "रेशम उत्पादन, महानंदा नदी, चाय बागान");
        
        addDistrict("khagaria", "खगड़िया", "Khagaria",
                new GeoPoint(25.5021, 86.4691), "16,66,886", "1,486", "खगड़िया",
                "गंगा नदी, मक्का उत्पादन, मछली पालन");
        
        addDistrict("lakhisarai", "लखीसराय", "Lakhisarai",
                new GeoPoint(25.1726, 86.0927), "10,00,912", "1,229", "लखीसराय",
                "औद्योगिक क्षेत्र, कोयला खदान, रेल कारखाना");
        
        addDistrict("madhepura", "मधेपुरा", "Madhepura",
                new GeoPoint(25.9214, 86.7847), "20,01,762", "1,787", "मधेपुरा",
                "कोका नदी, धान उत्पादन, मछली पालन");
        
        addDistrict("madhubani", "मधुबनी", "Madhubani",
                new GeoPoint(26.3489, 86.0644), "44,87,379", "3,501", "मधुबनी",
                "मधुबनी पेंटिंग, मिथिला कला, सीता जन्मस्थान");
        
        addDistrict("muzaffarpur", "मुज़फ़्फ़रपुर", "Muzaffarpur",
                new GeoPoint(26.1209, 85.3647), "48,01,062", "3,173", "मुजफ्फरपुर",
                "लीची की राजधानी, राम नवमी मेला, गंडक नदी");
        
        addDistrict("nalanda", "नालंदा", "Nalanda",
                new GeoPoint(25.1372, 85.4436), "28,77,653", "2,355", "बिहारशरीफ",
                "नालंदा विश्वविद्यालय, राजगीर, बौद्ध धर्म केंद्र");
        
        addDistrict("nawada", "नवादा", "Nawada",
                new GeoPoint(24.8818, 85.5492), "22,19,146", "2,494", "नवादा",
                "कृषि प्रधान, खनिज संपदा, पहाड़ी क्षेत्र");
        
        addDistrict("patna", "पटना", "Patna",
                new GeoPoint(25.5941, 85.1376), "58,38,465", "3,202", "पटना",
                "राजधानी, गंगा घाट, महावीर मंदिर, पटना साहिब, गोलघर");
        
        addDistrict("purnia", "पूर्णिया", "Purnia",
                new GeoPoint(25.7781, 87.4753), "32,64,619", "3,228", "पूर्णिया",
                "जूट उत्पादन, मक्का की खेती, कोसी नदी");
        
        addDistrict("rohtas", "रोहतास", "Rohtas",
                new GeoPoint(24.9520, 84.0322), "29,59,918", "3,850", "सासाराम",
                "शेर शाह सूरी, सोन नदी, रोहतासगढ़ किला");
        
        addDistrict("saharsa", "सहारसा", "Saharsa",
                new GeoPoint(25.8751, 86.5967), "19,00,661", "1,696", "सहारसा",
                "कोसी नदी, मछली उत्पादन, धान की खेती");
        
        addDistrict("samastipur", "समस्तीपुर", "Samastipur",
                new GeoPoint(25.8647, 85.7821), "42,61,566", "2,904", "समस्तीपुर",
                "कृषि प्रधान, बागमती नदी, धान उत्पादन");
        
        addDistrict("saran", "सारण", "Saran",
                new GeoPoint(25.7805, 84.7278), "39,51,862", "2,641", "छपरा",
                "गंडक-गंगा संगम, डॉ. राजेंद्र प्रसाद जन्मस्थान");
        
        addDistrict("sheikhpura", "शेख़पुरा", "Sheikhpura",
                new GeoPoint(25.1372, 85.8538), "6,36,342", "689", "शेख़पुरा",
                "छोटा जिला, कृषि प्रधान, धान उत्पादन");
        
        addDistrict("sheohar", "शोहर", "Sheohar",
                new GeoPoint(26.5218, 85.2962), "6,56,246", "443", "शोहर",
                "सबसे छोटा जिला, कृषि प्रधान, बागमती नदी");
        
        addDistrict("sitamarhi", "सीतामढ़ी", "Sitamarhi",
                new GeoPoint(26.5985, 85.4908), "34,23,574", "2,199", "सीतामढ़ी",
                "सीता जन्मस्थान, पुनपुन नदी, धार्मिक स्थल");
        
        addDistrict("siwan", "सीवान", "Siwan",
                new GeoPoint(26.2187, 84.3590), "33,30,464", "2,219", "सीवान",
                "डॉ. ए.पी.जे. अब्दुल कलाम जन्मस्थान, धान उत्पादन");
        
        addDistrict("supaul", "सुपौल", "Supaul",
                new GeoPoint(26.1266, 86.6055), "22,29,076", "2,425", "सुपौल",
                "कोसी नदी, मछली पालन, धान उत्पादन");
        
        addDistrict("vaishali", "वैशाली", "Vaishali",
                new GeoPoint(25.6858, 85.2094), "34,95,021", "2,036", "हाजीपुर",
                "केला उत्पादन, गंडक नदी, महात्मा गांधी सेतु, विश्व का पहला गणराज्य");
        
        addDistrict("west_champaran", "पश्चिमी चम्पारण", "West Champaran",
                new GeoPoint(26.8022, 84.5038), "39,35,042", "5,228", "बेत्तिया",
                "वाल्मीकि राष्ट्रीय उद्यान, गंडक नदी, चंपारण सत्याग्रह");
        
        addDistrict("munger", "मुंगेर", "Munger",
                new GeoPoint(25.3764, 86.4737), "13,67,765", "1,419", "मुंगेर",
                "बंदूक फैक्ट्री, गंगा तट, योग केंद्र");
    }
    
    private void addDistrict(String key, String hindiName, String englishName, 
                           GeoPoint center, String population, String area, 
                           String headquarters, String famousFor) {
        
        List<GeoPoint> boundary = createSimpleBoundary(center);
        BiharDistrict district = new BiharDistrict(
                hindiName, englishName, center, population, area, 
                headquarters, famousFor, boundary
        );
        districts.put(key, district);
    }
    
    private List<GeoPoint> createSimpleBoundary(GeoPoint center) {
        // Create a simple rectangular boundary around the center
        double lat = center.getLatitude();
        double lng = center.getLongitude();
        double offset = 0.15; // Approximate boundary offset
        
        List<GeoPoint> boundary = new ArrayList<>();
        boundary.add(new GeoPoint(lat + offset, lng - offset));
        boundary.add(new GeoPoint(lat + offset, lng + offset));
        boundary.add(new GeoPoint(lat - offset, lng + offset));
        boundary.add(new GeoPoint(lat - offset, lng - offset));
        boundary.add(new GeoPoint(lat + offset, lng - offset)); // Close the polygon
        
        return boundary;
    }
}