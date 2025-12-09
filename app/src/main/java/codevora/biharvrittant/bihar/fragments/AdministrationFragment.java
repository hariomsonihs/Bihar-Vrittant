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

public class AdministrationFragment extends Fragment {
    
    private LinearLayout adminContainer;
    private ModernCardDesigner cardDesigner;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_administration, container, false);
        
        initViews(view);
        loadAdminContent();
        
        return view;
    }
    
    private void initViews(View view) {
        adminContainer = view.findViewById(R.id.admin_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadAdminContent() {
        addAdminCard("🗺️ प्रमंडल", 
            "9 प्रमंडल - पटना, तिरहुत, सारण, दरभंगा, कोसी, पूर्णिया, भागलपुर, मुंगेर, मगध");
        
        addAdminCard("🏢 जिले", 
            "38 जिले - बिहार में कुल 38 जिले हैं जो प्रशासनिक इकाइयों के रूप में कार्य करते हैं");
        
        addAdminCard("📋 अनुमंडल", 
            "101 अनुमंडल - जिलों के अंतर्गत प्रशासनिक सुविधा के लिए अनुमंडल बनाए गए हैं");
        
        addAdminCard("🏘️ प्रखंड", 
            "534 प्रखंड - ग्रामीण प्रशासन की मूलभूत इकाई के रूप में प्रखंड कार्य करते हैं");
        
        addAdminCard("🏛️ पंचायत", 
            "8463 पंचायत - ग्राम स्तर पर स्वशासन की इकाई के रूप में पंचायतें कार्यरत हैं");
    }
    
    private void addAdminCard(String title, String description) {
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView titleView = cardDesigner.createModernTitle(title);
        TextView descView = cardDesigner.createModernDescription(description);
        MaterialButton moreBtn = cardDesigner.createModernButton("और जानें");
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        adminContainer.addView(cardView);
    }
}