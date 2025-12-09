package codevora.biharvrittant.bihar.fragments;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import codevora.biharvrittant.bihar.R;

public class AboutUsFragment extends Fragment {
    
    private LinearLayout aboutContainer;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bihar_info, container, false);
        
        initViews(view);
        loadAboutUsContent();
        
        return view;
    }
    
    private void initViews(View view) {
        aboutContainer = view.findViewById(R.id.explore_container);
    }
    
    private void loadAboutUsContent() {
        // Developer Profile Card
        addDeveloperCard();
        
        // App Mission Card
        addMissionCard();
        
        // App Features Card
        addFeaturesCard();
        
        // Vision Card
        addVisionCard();
    }
    
    private void addDeveloperCard() {
        CardView cardView = new CardView(getContext());
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(12);
        cardView.setRadius(20);
        
        // Professional gradient
        GradientDrawable gradient = new GradientDrawable();
        gradient.setShape(GradientDrawable.RECTANGLE);
        gradient.setCornerRadius(20);
        gradient.setColors(new int[]{0xFF1565C0, 0xFF42A5F5});
        gradient.setOrientation(GradientDrawable.Orientation.TL_BR);
        cardView.setBackground(gradient);
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        // Developer Title
        TextView titleView = new TextView(getContext());
        titleView.setText("👨‍💻 डेवलपर प्रोफाइल");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        // Developer Name
        TextView nameView = new TextView(getContext());
        nameView.setText("नाम: हरिओम कुमार");
        nameView.setTextSize(16);
        nameView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        nameView.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        nameParams.setMargins(0, 16, 0, 8);
        nameView.setLayoutParams(nameParams);
        
        // Education
        TextView eduView = new TextView(getContext());
        eduView.setText("शिक्षा: B.Tech Computer Science Engineering");
        eduView.setTextSize(14);
        eduView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        eduView.setAlpha(0.9f);
        LinearLayout.LayoutParams eduParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        eduParams.setMargins(0, 0, 0, 8);
        eduView.setLayoutParams(eduParams);
        
        // Email
        TextView emailView = new TextView(getContext());
        emailView.setText("📧 ईमेल: hariomsoni0818@gmail.com");
        emailView.setTextSize(14);
        emailView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        emailView.setAlpha(0.9f);
        LinearLayout.LayoutParams emailParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        emailParams.setMargins(0, 0, 0, 8);
        emailView.setLayoutParams(emailParams);
        
        // Phone
        TextView phoneView = new TextView(getContext());
        phoneView.setText("📱 मोबाइल: +91 7667110195");
        phoneView.setTextSize(14);
        phoneView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        phoneView.setAlpha(0.9f);
        
        cardContent.addView(titleView);
        cardContent.addView(nameView);
        cardContent.addView(eduView);
        cardContent.addView(emailView);
        cardContent.addView(phoneView);
        cardView.addView(cardContent);
        aboutContainer.addView(cardView);
    }
    
    private void addMissionCard() {
        CardView cardView = new CardView(getContext());
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(12);
        cardView.setRadius(20);
        
        GradientDrawable gradient = new GradientDrawable();
        gradient.setShape(GradientDrawable.RECTANGLE);
        gradient.setCornerRadius(20);
        gradient.setColors(new int[]{0xFF2E7D32, 0xFF66BB6A});
        gradient.setOrientation(GradientDrawable.Orientation.BR_TL);
        cardView.setBackground(gradient);
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        TextView titleView = new TextView(getContext());
        titleView.setText("🎯 हमारा मिशन");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        TextView descView = new TextView(getContext());
        descView.setText("बिहार वृत्तांत ऐप का मुख्य उद्देश्य बिहार की समृद्ध संस्कृति, इतिहास, भूगोल और सरकारी जानकारी को डिजिटल रूप में सभी तक पहुंचाना है। हमारा लक्ष्य है कि हर व्यक्ति को बिहार के बारे में सटीक और विस्तृत जानकारी मिले, चाहे वह बिहार में रहता हो या बाहर।");
        descView.setTextSize(14);
        descView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        descView.setAlpha(0.9f);
        LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        descParams.setMargins(0, 16, 0, 0);
        descView.setLayoutParams(descParams);
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardView.addView(cardContent);
        aboutContainer.addView(cardView);
    }
    
    private void addFeaturesCard() {
        CardView cardView = new CardView(getContext());
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(12);
        cardView.setRadius(20);
        
        GradientDrawable gradient = new GradientDrawable();
        gradient.setShape(GradientDrawable.RECTANGLE);
        gradient.setCornerRadius(20);
        gradient.setColors(new int[]{0xFF7B1FA2, 0xFFAB47BC});
        gradient.setOrientation(GradientDrawable.Orientation.TL_BR);
        cardView.setBackground(gradient);
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        TextView titleView = new TextView(getContext());
        titleView.setText("✨ ऐप की विशेषताएं");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        String features = "🗺️ इंटरैक्टिव बिहार मैप\n" +
                         "🏛️ 38 जिलों की विस्तृत जानकारी\n" +
                         "🎭 संस्कृति और परंपरा\n" +
                         "🏢 सरकारी योजनाएं और सेवाएं\n" +
                         "📰 बिहार की ताजा खबरें\n" +
                         "🎓 शिक्षा और रोजगार की जानकारी\n" +
                         "🌐 ऑफलाइन सपोर्ट\n" +
                         "📱 यूजर फ्रेंडली इंटरफेस";
        
        TextView featuresView = new TextView(getContext());
        featuresView.setText(features);
        featuresView.setTextSize(14);
        featuresView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        featuresView.setAlpha(0.9f);
        LinearLayout.LayoutParams featuresParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        featuresParams.setMargins(0, 16, 0, 0);
        featuresView.setLayoutParams(featuresParams);
        
        cardContent.addView(titleView);
        cardContent.addView(featuresView);
        cardView.addView(cardContent);
        aboutContainer.addView(cardView);
    }
    
    private void addVisionCard() {
        CardView cardView = new CardView(getContext());
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(12);
        cardView.setRadius(20);
        
        GradientDrawable gradient = new GradientDrawable();
        gradient.setShape(GradientDrawable.RECTANGLE);
        gradient.setCornerRadius(20);
        gradient.setColors(new int[]{0xFFD32F2F, 0xFFEF5350});
        gradient.setOrientation(GradientDrawable.Orientation.BR_TL);
        cardView.setBackground(gradient);
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        TextView titleView = new TextView(getContext());
        titleView.setText("🌟 हमारा विजन");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        TextView visionView = new TextView(getContext());
        visionView.setText("हमारा सपना है कि बिहार वृत्तांत ऐप बिहार की पहचान बने और दुनिया भर में बिहार की सकारात्मक छवि प्रस्तुत करे। हम चाहते हैं कि यह ऐप बिहार के युवाओं के लिए प्रेरणा का स्रोत बने और राज्य के विकास में योगदान दे।");
        visionView.setTextSize(14);
        visionView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        visionView.setAlpha(0.9f);
        LinearLayout.LayoutParams visionParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        visionParams.setMargins(0, 16, 0, 0);
        visionView.setLayoutParams(visionParams);
        
        cardContent.addView(titleView);
        cardContent.addView(visionView);
        cardView.addView(cardContent);
        aboutContainer.addView(cardView);
    }
}