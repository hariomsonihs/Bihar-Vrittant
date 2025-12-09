package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.button.MaterialButton;

import codevora.biharvrittant.bihar.R;

public class GenericWebViewFragment extends Fragment {
    
    private WebView webView;
    private ProgressBar progressBar;
    private SwipeRefreshLayout swipeRefreshLayout;
    private MaterialButton btnBack;
    private TextView tvTitle;
    
    private String itemName;
    private String itemUrl;
    
    public static GenericWebViewFragment newInstance(String itemName) {
        GenericWebViewFragment fragment = new GenericWebViewFragment();
        Bundle args = new Bundle();
        args.putString("item_name", itemName);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            itemName = getArguments().getString("item_name");
            itemUrl = getItemUrl(itemName);
        }
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_district_webview, container, false);
        
        initViews(view);
        setupWebView();
        setupSwipeRefresh();
        loadItemPage();
        
        return view;
    }
    
    private void initViews(View view) {
        webView = view.findViewById(R.id.webview);
        progressBar = view.findViewById(R.id.progress_bar);
        swipeRefreshLayout = view.findViewById(R.id.swipe_refresh);
        btnBack = view.findViewById(R.id.btn_back);
        tvTitle = view.findViewById(R.id.tv_district_title);
        
        tvTitle.setText(itemName);
        
        btnBack.setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });
    }
    
    private void setupWebView() {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setCacheMode(WebSettings.LOAD_CACHE_ELSE_NETWORK);
        webSettings.setDatabaseEnabled(true);
        
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                progressBar.setVisibility(View.VISIBLE);
                swipeRefreshLayout.setRefreshing(false);
            }
            
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                progressBar.setVisibility(View.GONE);
                swipeRefreshLayout.setRefreshing(false);
            }
            
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });
    }
    
    private void setupSwipeRefresh() {
        swipeRefreshLayout.setOnRefreshListener(() -> {
            webView.reload();
        });
        
        swipeRefreshLayout.setColorSchemeResources(
            android.R.color.holo_blue_bright,
            android.R.color.holo_green_light,
            android.R.color.holo_orange_light,
            android.R.color.holo_red_light
        );
    }
    
    private void loadItemPage() {
        if (itemUrl != null) {
            webView.loadUrl(itemUrl);
        }
    }
    
    private String getItemUrl(String itemName) {
        // Check for specific item web links first
        String webUrl = getItemWebLink(itemName);
        if (webUrl != null && !webUrl.equals("#")) {
            return webUrl;
        }
        
        // Show coming soon message for all items
        return "file:///android_asset/coming_soon.html";
    }
    
    private String getItemWebLink(String itemName) {
        switch (itemName) {
            // Yojnaye (Schemes)
            case "मुख्यमंत्री कन्या उत्थान योजना": return "#";
            case "मुख्यमंत्री बालक/बालिका प्रोत्साहन योजना": return "#";
            case "बिहार स्टूडेंट क्रेडिट कार्ड योजना": return "#";
            case "मुख्यमंत्री ग्राम परिवहन योजना": return "#";
            case "जीविका - बिहार ग्रामीण आजीविका मिशन": return "#";
            case "मुख्यमंत्री वृद्धजन पेंशन योजना": return "#";
            
            // Anveshan (Explore)
            case "🏛️ ऐतिहासिक स्थल": return "#";
            case "🕉️ धार्मिक स्थल": return "#";
            case "🎭 कला और संस्कृति": return "#";
            case "🎪 त्योहार": return "#";
            case "🍯 प्रसिद्ध उत्पाद": return "#";
            case "🏫 शिक्षा केंद्र": return "#";
            case "🌾 कृषि": return "#";
            case "🚂 परिवहन": return "#";
            case "🏞️ प्राकृतिक सुंदरता": return "#";
            case "👨💼 प्रसिद्ध व्यक्तित्व": return "#";
            
            // Bihar Info Items
            case "बिहार का इतिहास": return "#";
            case "भूगोल और जलवायु": return "#";
            case "जनसंख्या और भाषा": return "#";
            case "राजनीतिक व्यवस्था": return "#";
            case "लोक कलाएं": return "#";
            case "त्योहार और उत्सव": return "#";
            case "संगीत और नृत्य": return "#";
            case "व्यंजन और भोजन": return "#";
            case "कृषि और फसलें": return "#";
            case "उद्योग और व्यापार": return "#";
            case "आर्थिक विकास": return "#";
            case "नवाचार और तकनीक": return "#";
            case "ऐतिहासिक स्थल": return "#";
            case "धार्मिक स्थल": return "#";
            case "प्राकृतिक सुंदरता": return "#";
            case "सांस्कृतिक पर्यटन": return "#";
            case "विश्वविद्यालय": return "#";
            case "शिक्षा नीति": return "#";
            case "छात्रवृत्ति": return "#";
            case "डिजिटल शिक्षा": return "#";
            case "सरकारी वेबसाइट": return "#";
            case "ऑनलाइन सेवाएं": return "#";
            case "रोजगार पोर्टल": return "#";
            case "हेल्पलाइन": return "#";
            case "ऐप के बारे में": return "#";
            case "डेवलपर टीम": return "#";
            case "हमारा मिशन": return "#";
            case "आभार": return "#";
            case "ईमेल संपर्क": return "#";
            case "सोशल मीडिया": return "#";
            case "फीडबैक": return "#";
            case "बग रिपोर्ट": return "#";
            
            // Government Items
            case "मुख्यमंत्री कार्यालय": return "#";
            case "बिहार कैबिनेट": return "#";
            case "बिहार विधानसभा": return "#";
            case "बिहार उच्च न्यायालय": return "#";
            case "बिहार पुलिस": return "#";
            case "आईएएस अधिकारी": return "#";
            case "सरकारी विभाग": return "#";
            case "जिला प्रशासन": return "#";
            case "पंचायती राज": return "#";
            case "बिहार चुनाव आयोग": return "#";
            
            default: return null;
        }
    }
}