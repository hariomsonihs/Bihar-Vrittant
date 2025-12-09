package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class HistoryFragment extends Fragment {
    
    private LinearLayout historyContainer;
    private ModernCardDesigner cardDesigner;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);
        
        initViews(view);
        loadHistoryContent();
        
        return view;
    }
    
    private void initViews(View view) {
        historyContainer = view.findViewById(R.id.history_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadHistoryContent() {
        addHistoryCard("🏛️ प्राचीन बिहार", 
            "मगध साम्राज्य, मौर्य वंश, नालंदा विश्वविद्यालय, पाटलिपुत्र की स्थापना और विकास");
        
        addHistoryCard("🕌 मध्यकालीन बिहार", 
            "मुगल काल, ब्रिटिश शासन, सामाजिक और सांस्कृतिक परिवर्तन");
        
        addHistoryCard("🇮🇳 स्वतंत्रता संग्राम", 
            "चंपारण सत्याग्रह, भारत छोड़ो आंदोलन में बिहार की महत्वपूर्ण भूमिका");
        
        addHistoryCard("🗓️ राज्य गठन", 
            "1912 में बिहार राज्य का गठन, 2000 में झारखंड का विभाजन");
        
        addHistoryCard("🚀 आधुनिक बिहार", 
            "2000 के बाद का विकास, नई नीतियां और प्रगति की दिशा");
    }
    
    private void addHistoryCard(String title, String description) {
        // Create modern glassmorphism card
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        // Modern title with animation
        TextView titleView = cardDesigner.createModernTitle(title);
        
        // Modern description
        TextView descView = cardDesigner.createModernDescription(description);
        
        // Modern button with animation
        MaterialButton moreBtn = cardDesigner.createModernButton("और जानें");
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        historyContainer.addView(cardView);
    }
}