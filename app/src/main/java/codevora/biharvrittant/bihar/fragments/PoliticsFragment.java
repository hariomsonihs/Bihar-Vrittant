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

public class PoliticsFragment extends Fragment {
    
    private LinearLayout politicsContainer;
    private ModernCardDesigner cardDesigner;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_politics, container, false);
        
        initViews(view);
        loadPoliticsContent();
        
        return view;
    }
    
    private void initViews(View view) {
        politicsContainer = view.findViewById(R.id.politics_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadPoliticsContent() {
        addPoliticsCard("👤 वर्तमान मुख्यमंत्री", 
            "नीतीश कुमार - जनता दल (यूनाइटेड) के नेता और बिहार के वर्तमान मुख्यमंत्री");
        
        addPoliticsCard("🏛️ विधानसभा", 
            "243 सीटें - बिहार विधानसभा में कुल 243 निर्वाचन क्षेत्र हैं");
        
        addPoliticsCard("🗳️ लोकसभा सीटें", 
            "40 सीटें - बिहार से लोकसभा में कुल 40 सांसद चुने जाते हैं");
        
        addPoliticsCard("🏢 राज्यसभा सीटें", 
            "16 सीटें - बिहार से राज्यसभा में कुल 16 सदस्य होते हैं");
        
        addPoliticsCard("🎯 प्रमुख राजनीतिक दल", 
            "JDU, RJD, BJP, Congress, LJP - बिहार की मुख्य राजनीतिक पार्टियां");
    }
    
    private void addPoliticsCard(String title, String description) {
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView titleView = cardDesigner.createModernTitle(title);
        TextView descView = cardDesigner.createModernDescription(description);
        MaterialButton moreBtn = cardDesigner.createModernButton("और जानें");
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        politicsContainer.addView(cardView);
    }
}