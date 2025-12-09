package codevora.biharvrittant.bihar.fragments;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.button.MaterialButton;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.utils.ContentProvider;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class BiharInfoFragment extends Fragment {
    
    private LinearLayout infoContainer;
    private String fragmentType;
    private ContentProvider contentProvider;
    private ModernCardDesigner cardDesigner;
    
    public static BiharInfoFragment newInstance(String type) {
        BiharInfoFragment fragment = new BiharInfoFragment();
        Bundle args = new Bundle();
        args.putString("fragment_type", type);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            fragmentType = getArguments().getString("fragment_type", "about");
        }
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bihar_info, container, false);
        
        initViews(view);
        loadContent();
        
        return view;
    }
    
    private void initViews(View view) {
        infoContainer = view.findViewById(R.id.explore_container);
        contentProvider = new ContentProvider(getContext());
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadContent() {
        switch (fragmentType) {
            case "about":
                loadAboutBiharContent();
                break;
            case "culture":
                loadCultureContent();
                break;
            case "economy":
                loadEconomyContent();
                break;
            case "tourism":
                loadTourismContent();
                break;
            case "education":
                loadEducationContent();
                break;
            case "official":
                loadOfficialLinksContent();
                break;
            case "about_us":
                loadAboutUsContent();
                break;
            case "contact":
                loadContactContent();
                break;
            case "government":
                loadGovernmentContent();
                break;
        }
    }
    
    private void loadAboutBiharContent() {
        addInfoCard(contentProvider.getBiharHistoryTitle(), 
            contentProvider.getBiharHistoryDesc(), 
            contentProvider.getBiharHistoryTitle());
        
        addInfoCard(contentProvider.getGeographyTitle(), 
            contentProvider.getGeographyDesc(), 
            contentProvider.getGeographyTitle());
        
        addInfoCard(contentProvider.getPopulationTitle(), 
            contentProvider.getPopulationDesc(), 
            contentProvider.getPopulationTitle());
        
        addInfoCard(contentProvider.getPoliticalTitle(), 
            contentProvider.getPoliticalDesc(), 
            contentProvider.getPoliticalTitle());
    }
    
    private void loadCultureContent() {
        addInfoCard(contentProvider.getFolkArtsTitle(), 
            contentProvider.getFolkArtsDesc(), 
            contentProvider.getFolkArtsTitle());
        
        addInfoCard(contentProvider.getFestivalsTitle(), 
            contentProvider.getFestivalsDesc(), 
            contentProvider.getFestivalsTitle());
        
        addInfoCard(contentProvider.getMusicTitle(), 
            contentProvider.getMusicDesc(), 
            contentProvider.getMusicTitle());
        
        addInfoCard(contentProvider.getCuisineTitle(), 
            contentProvider.getCuisineDesc(), 
            contentProvider.getCuisineTitle());
    }
    
    private void loadEconomyContent() {
        addInfoCard("🌾 कृषि और फसलें", 
            "धान, गेहूं, मक्का, दलहन और तिलहन की खेती और उत्पादन।", 
            "कृषि और फसलें");
        
        addInfoCard("🏭 उद्योग और व्यापार", 
            "चीनी, जूट, कपड़ा और अन्य उद्योगों का विकास।", 
            "उद्योग और व्यापार");
        
        addInfoCard("💰 आर्थिक विकास", 
            "बिहार की आर्थिक नीतियां, विकास दर और भविष्य की योजनाएं।", 
            "आर्थिक विकास");
        
        addInfoCard("🚀 नवाचार और तकनीक", 
            "डिजिटल बिहार, स्टार्टअप और तकनीकी विकास की पहल।", 
            "नवाचार और तकनीक");
    }
    
    private void loadTourismContent() {
        addInfoCard("🏛️ ऐतिहासिक स्थल", 
            "नालंदा, विक्रमशिला, पाटलिपुत्र और अन्य ऐतिहासिक धरोहरें।", 
            "ऐतिहासिक स्थल");
        
        addInfoCard("🕉️ धार्मिक स्थल", 
            "महाबोधि मंदिर, विष्णुपद मंदिर और अन्य तीर्थ स्थल।", 
            "धार्मिक स्थल");
        
        addInfoCard("🏞️ प्राकृतिक सुंदरता", 
            "वाल्मीकि राष्ट्रीय उद्यान, गंगा घाट और प्राकृतिक स्थल।", 
            "प्राकृतिक सुंदरता");
        
        addInfoCard("🎪 सांस्कृतिक पर्यटन", 
            "मेले, उत्सव और सांस्कृतिक कार्यक्रमों का आनंद।", 
            "सांस्कृतिक पर्यटन");
    }
    
    private void loadEducationContent() {
        addInfoCard("🏫 विश्वविद्यालय", 
            "पटना विश्वविद्यालय, नालंदा ओपन यूनिवर्सिटी, IIT पटना।", 
            "विश्वविद्यालय");
        
        addInfoCard("📚 शिक्षा नीति", 
            "बिहार की शिक्षा नीति, सुधार और विकास योजनाएं।", 
            "शिक्षा नीति");
        
        addInfoCard("🎓 छात्रवृत्ति", 
            "विभिन्न छात्रवृत्ति योजनाएं और शैक्षणिक सहायता।", 
            "छात्रवृत्ति");
        
        addInfoCard("💻 डिजिटल शिक्षा", 
            "ऑनलाइन शिक्षा, ई-लर्निंग और डिजिटल पहल।", 
            "डिजिटल शिक्षा");
    }
    
    private void loadOfficialLinksContent() {
        addInfoCard("🏛️ सरकारी वेबसाइट", 
            "बिहार सरकार की आधिकारिक वेबसाइट और पोर्टल।", 
            "सरकारी वेबसाइट");
        
        addInfoCard("📋 ऑनलाइन सेवाएं", 
            "जन्म प्रमाण पत्र, आय प्रमाण पत्र और अन्य ऑनलाइन सेवाएं।", 
            "ऑनलाइन सेवाएं");
        
        addInfoCard("💼 रोजगार पोर्टल", 
            "सरकारी नौकरी, रोजगार के अवसर और करियर गाइडेंस।", 
            "रोजगार पोर्टल");
        
        addInfoCard("📞 हेल्पलाइन", 
            "आपातकालीन नंबर, शिकायत पोर्टल और सहायता केंद्र।", 
            "हेल्पलाइन");
    }
    
    private void loadAboutUsContent() {
        addInfoCard("📱 ऐप के बारे में", 
            "बिहार वृत्तांत ऐप का उद्देश्य और विशेषताएं।", 
            "ऐप के बारे में");
        
        addInfoCard("👨‍💻 डेवलपर टीम", 
            "ऐप डेवलपमेंट टीम और उनका योगदान।", 
            "डेवलपर टीम");
        
        addInfoCard("🎯 हमारा मिशन", 
            "बिहार की जानकारी को डिजिटल रूप में पहुंचाना।", 
            "हमारा मिशन");
        
        addInfoCard("🙏 आभार", 
            "सभी योगदानकर्ताओं और सहयोगियों का धन्यवाद।", 
            "आभार");
    }
    
    private void loadContactContent() {
        addInfoCard("📧 ईमेल संपर्क", 
            "हमसे जुड़ने के लिए ईमेल और संपर्क जानकारी।", 
            "ईमेल संपर्क");
        
        addInfoCard("📱 सोशल मीडिया", 
            "फेसबुक, ट्विटर और अन्य सोशल मीडिया प्लेटफॉर्म।", 
            "सोशल मीडिया");
        
        addInfoCard("💬 फीडबैक", 
            "आपके सुझाव और फीडबैक हमारे लिए महत्वपूर्ण हैं।", 
            "फीडबैक");
        
        addInfoCard("🐛 बग रिपोर्ट", 
            "तकनीकी समस्याओं की रिपोर्ट करने के लिए संपर्क करें।", 
            "बग रिपोर्ट");
    }
    
    private void loadGovernmentContent() {
        addInfoCard("🏢 मुख्यमंत्री कार्यालय", 
            "बिहार के मुख्यमंत्री, उपमुख्यमंत्री और मंत्रिमंडल की जानकारी।", 
            "मुख्यमंत्री कार्यालय");
        
        addInfoCard("🏢 बिहार कैबिनेट", 
            "बिहार के मंत्रियों की सूची, विभाग और जिम्मेदारियां।", 
            "बिहार कैबिनेट");
        
        addInfoCard("🏛️ बिहार विधानसभा", 
            "बिहार विधानसभा, विधायक, अध्यक्ष और विधानसभा की कार्यप्रणाली।", 
            "बिहार विधानसभा");
        
        addInfoCard("⚖️ बिहार उच्च न्यायालय", 
            "पटना उच्च न्यायालय, मुख्य न्यायाधीश और न्यायिक व्यवस्था।", 
            "बिहार उच्च न्यायालय");
        
        addInfoCard("👮 बिहार पुलिस", 
            "बिहार पुलिस, डीजीपी, एसपी और कानून व्यवस्था की जानकारी।", 
            "बिहार पुलिस");
        
        addInfoCard("🏢 आईएएस अधिकारी", 
            "बिहार के आईएएस अधिकारी, कलेक्टर, डीएम और प्रशासनिक अधिकारी।", 
            "आईएएस अधिकारी");
        
        addInfoCard("🏛️ सरकारी विभाग", 
            "शिक्षा, स्वास्थ्य, कृषि, गृह, वित्त और अन्य सरकारी विभागों की जानकारी।", 
            "सरकारी विभाग");
        
        addInfoCard("🏢 जिला प्रशासन", 
            "बिहार के 38 जिलों के जिलाधिकारी, एसडीएम और जिला प्रशासन।", 
            "जिला प्रशासन");
        
        addInfoCard("🏢 पंचायती राज", 
            "ग्राम पंचायत, पंचायत समिति, जिला परिषद और स्थानीय स्वशासन।", 
            "पंचायती राज");
        
        addInfoCard("📊 बिहार चुनाव आयोग", 
            "बिहार राज्य चुनाव आयोग, चुनाव प्रक्रिया और मतदाता सूची।", 
            "बिहार चुनाव आयोग");
    }
    
    private void addInfoCard(String title, String description, String itemName) {
        // Create modern glassmorphism card
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        // Modern title with animation
        TextView titleView = cardDesigner.createModernTitle(title);
        
        // Modern description
        TextView descView = cardDesigner.createModernDescription(description);
        
        // Modern button with animation
        MaterialButton moreInfoBtn = cardDesigner.createModernButton(contentProvider.getReadMoreText());
        
        moreInfoBtn.setOnClickListener(v -> {
            GenericWebViewFragment webViewFragment = GenericWebViewFragment.newInstance(itemName);
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, webViewFragment);
            transaction.addToBackStack(null);
            transaction.commit();
        });
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreInfoBtn);
        cardView.addView(cardContent);
        infoContainer.addView(cardView);
    }
    
    private int[] getBiharInfoGradient() {
        int[][] biharInfoGradients = {
            {0xFF1A237E, 0xFF3F51B5}, // Indigo gradient
            {0xFF4A148C, 0xFF9C27B0}, // Purple gradient
            {0xFF00695C, 0xFF26A69A}, // Teal gradient
            {0xFFBF360C, 0xFFFF5722}, // Deep Orange gradient
            {0xFF2E7D32, 0xFF66BB6A}, // Green gradient
            {0xFF1565C0, 0xFF42A5F5}, // Blue gradient
            {0xFF6A1B9A, 0xFFAB47BC}, // Purple gradient
            {0xFF00838F, 0xFF4DD0E1}  // Cyan gradient
        };
        
        int index = (int) (Math.random() * biharInfoGradients.length);
        return biharInfoGradients[index];
    }
}