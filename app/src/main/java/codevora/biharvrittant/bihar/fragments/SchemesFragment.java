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
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class SchemesFragment extends Fragment {
    
    private LinearLayout schemesContainer;
    private ModernCardDesigner cardDesigner;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_schemes, container, false);
        
        initViews(view);
        loadSchemes();
        
        return view;
    }
    
    private void initViews(View view) {
        schemesContainer = view.findViewById(R.id.schemes_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadSchemes() {
        addSchemeCard("मुख्यमंत्री कन्या उत्थान योजना", 
            "बालिकाओं की शिक्षा को बढ़ावा देने के लिए आर्थिक सहायता प्रदान करना।", 
            "₹54,100 तक की सहायता");
        
        addSchemeCard("मुख्यमंत्री बालक/बालिका प्रोत्साहन योजना", 
            "10वीं पास छात्र-छात्राओं को प्रोत्साहन राशि प्रदान करना।", 
            "₹10,000 की प्रोत्साहन राशि");
        
        addSchemeCard("बिहार स्टूडेंट क्रेडिट कार्ड योजना", 
            "उच्च शिक्षा के लिए बिना गारंटी के लोन प्रदान करना।", 
            "₹4 लाख तक का लोन");
        
        addSchemeCard("मुख्यमंत्री ग्राम परिवहन योजना", 
            "ग्रामीण क्षेत्रों में रोजगार के अवसर प्रदान करना।", 
            "वाहन खरीदने के लिए सब्सिडी");
        
        addSchemeCard("जीविका - बिहार ग्रामीण आजीविका मिशन", 
            "ग्रामीण महिलाओं के लिए स्वरोजगार के अवसर।", 
            "स्वयं सहायता समूह के माध्यम से");
        
        addSchemeCard("मुख्यमंत्री वृद्धजन पेंशन योजना", 
            "60 वर्ष से अधिक आयु के वृद्धजनों के लिए पेंशन।", 
            "₹400 मासिक पेंशन");
    }
    
    private void addSchemeCard(String title, String description, String benefit) {
        // Create modern glassmorphism card
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        // Modern title with icon and animation
        TextView titleView = cardDesigner.createModernTitle("🎯 " + title);
        
        // Modern description
        TextView descView = cardDesigner.createModernDescription(description);
        
        // Benefit text with modern styling
        TextView benefitView = new TextView(getContext());
        benefitView.setText("💰 लाभ: " + benefit);
        benefitView.setTextSize(15);
        benefitView.setTextColor(android.graphics.Color.parseColor("#F0FFFFFF"));
        benefitView.setTypeface(null, android.graphics.Typeface.BOLD);
        benefitView.setShadowLayer(4, 0, 2, android.graphics.Color.parseColor("#40000000"));
        LinearLayout.LayoutParams benefitParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        benefitParams.setMargins(0, 0, 0, 20);
        benefitView.setLayoutParams(benefitParams);
        
        // Modern button with animation
        MaterialButton viewMoreBtn = cardDesigner.createModernButton("विस्तार से देखें");
        
        viewMoreBtn.setOnClickListener(v -> {
            GenericWebViewFragment webViewFragment = GenericWebViewFragment.newInstance(title);
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, webViewFragment);
            transaction.addToBackStack(null);
            transaction.commit();
        });
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(benefitView);
        cardContent.addView(viewMoreBtn);
        cardView.addView(cardContent);
        schemesContainer.addView(cardView);
    }
    
    private int[] getGradientColors() {
        int[][] biharGradients = {
            {0xFF2E7D32, 0xFF4CAF50}, // Green gradient
            {0xFF1976D2, 0xFF2196F3}, // Blue gradient
            {0xFFD32F2F, 0xFFF44336}, // Red gradient
            {0xFFFF6F00, 0xFFFF9800}, // Orange gradient
            {0xFF7B1FA2, 0xFF9C27B0}, // Purple gradient
            {0xFF00796B, 0xFF009688}  // Teal gradient
        };
        
        int index = (int) (Math.random() * biharGradients.length);
        return biharGradients[index];
    }
}