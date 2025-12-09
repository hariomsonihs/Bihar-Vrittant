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

public class ExploreFragment extends Fragment {
    
    private LinearLayout exploreContainer;
    private ModernCardDesigner cardDesigner;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_explore, container, false);
        
        initViews(view);
        loadExploreItems();
        
        return view;
    }
    
    private void initViews(View view) {
        exploreContainer = view.findViewById(R.id.explore_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadExploreItems() {
        addExploreCard("🏛️ ऐतिहासिक स्थल", 
            "नालंदा विश्वविद्यालय, विक्रमशिला विश्वविद्यालय, पाटलिपुत्र के खंडहर");
        
        addExploreCard("🕉️ धार्मिक स्थल", 
            "महाबोधि मंदिर (गया), विष्णुपद मंदिर, मुंडेश्वरी मंदिर");
        
        addExploreCard("🎭 कला और संस्कृति", 
            "मधुबनी पेंटिंग, भोजपुरी संस्कृति, मैथिली भाषा और साहित्य");
        
        addExploreCard("🎪 त्योहार", 
            "छठ पूजा, दुर्गा पूजा, होली, दीवाली, सरस्वती पूजा");
        
        addExploreCard("🍯 प्रसिद्ध उत्पाद", 
            "मखाना (फॉक्स नट), लीची, शहद, रेशम, हस्तशिल्प");
        
        addExploreCard("🏫 शिक्षा केंद्र", 
            "पटना विश्वविद्यालय, नालंदा ओपन यूनिवर्सिटी, IIT पटना");
        
        addExploreCard("🌾 कृषि", 
            "धान, गेहूं, मक्का, दलहन, तिलहन की खेती");
        
        addExploreCard("🚂 परिवहन", 
            "पटना जंक्शन, गया जंक्शन, मुजफ्फरपुर जंक्शन");
        
        addExploreCard("🏞️ प्राकृतिक सुंदरता", 
            "गंगा नदी, कोसी नदी, वाल्मीकि राष्ट्रीय उद्यान");
        
        addExploreCard("👨‍💼 प्रसिद्ध व्यक्तित्व", 
            "डॉ. ए.पी.जे. अब्दुल कलाम, जयप्रकाश नारायण, चंद्रगुप्त मौर्य");
    }
    
    private void addExploreCard(String title, String description) {
        // Create modern glassmorphism card
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        // Modern title with animation
        TextView titleView = cardDesigner.createModernTitle(title);
        
        // Modern description
        TextView descView = cardDesigner.createModernDescription(description);
        
        // Modern button with animation
        MaterialButton exploreMoreBtn = cardDesigner.createModernButton("और जानें");
        
        exploreMoreBtn.setOnClickListener(v -> {
            GenericWebViewFragment webViewFragment = GenericWebViewFragment.newInstance(title);
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, webViewFragment);
            transaction.addToBackStack(null);
            transaction.commit();
        });
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(exploreMoreBtn);
        cardView.addView(cardContent);
        exploreContainer.addView(cardView);
    }
    
    private int[] getBiharGradientColors() {
        int[][] biharExploreGradients = {
            {0xFF8E24AA, 0xFFBA68C8}, // Purple gradient
            {0xFF00ACC1, 0xFF26C6DA}, // Cyan gradient
            {0xFFFF7043, 0xFFFFAB91}, // Deep Orange gradient
            {0xFF43A047, 0xFF81C784}, // Green gradient
            {0xFF5E35B1, 0xFF9575CD}, // Deep Purple gradient
            {0xFFE53935, 0xFFEF5350}, // Red gradient
            {0xFF1E88E5, 0xFF42A5F5}, // Blue gradient
            {0xFFFB8C00, 0xFFFFB74D}  // Orange gradient
        };
        
        int index = (int) (Math.random() * biharExploreGradients.length);
        return biharExploreGradients[index];
    }
}