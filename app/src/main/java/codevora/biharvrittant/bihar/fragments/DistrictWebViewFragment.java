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

public class DistrictWebViewFragment extends Fragment {
    
    private WebView webView;
    private ProgressBar progressBar;
    private SwipeRefreshLayout swipeRefreshLayout;
    private MaterialButton btnBack;
    private TextView tvDistrictTitle;
    
    private String districtName;
    private String districtUrl;
    
    public static DistrictWebViewFragment newInstance(String districtName) {
        DistrictWebViewFragment fragment = new DistrictWebViewFragment();
        Bundle args = new Bundle();
        args.putString("district_name", districtName);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            districtName = getArguments().getString("district_name");
            districtUrl = getDistrictUrl(districtName);
        }
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_district_webview, container, false);
        
        initViews(view);
        setupWebView();
        setupSwipeRefresh();
        loadDistrictPage();
        
        return view;
    }
    
    private void initViews(View view) {
        webView = view.findViewById(R.id.webview);
        progressBar = view.findViewById(R.id.progress_bar);
        swipeRefreshLayout = view.findViewById(R.id.swipe_refresh);
        btnBack = view.findViewById(R.id.btn_back);
        tvDistrictTitle = view.findViewById(R.id.tv_district_title);
        
        tvDistrictTitle.setText(districtName);
        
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
    
    private void loadDistrictPage() {
        if (districtUrl != null) {
            webView.loadUrl(districtUrl);
        }
    }
    
    private String getDistrictUrl(String districtName) {
        // Check for specific district web links first
        String webUrl = getDistrictWebLink(districtName);
        if (webUrl != null && !webUrl.equals("#")) {
            return webUrl;
        }
        
        // Show coming soon message for all districts
        return "file:///android_asset/coming_soon.html";
    }
    
    private String getDistrictWebLink(String districtName) {
        switch (districtName) {
            case "अररिया": return "#";
            case "अरवल": return "#";
            case "औरंगाबाद": return "#";
            case "बांका": return "#";
            case "बेगूसराय": return "#";
            case "भागलपुर": return "#";
            case "भोजपुर": return "#";
            case "बक्सर": return "#";
            case "दरभंगा": return "#";
            case "पूर्वी चम्पारण": return "#";
            case "गया": return "#";
            case "गोपालगंज": return "#";
            case "जमुई": return "#";
            case "जहानाबाद": return "#";
            case "कैमूर": return "#";
            case "कटिहार": return "#";
            case "किशनगंज": return "#";
            case "खगड़िया": return "#";
            case "लखीसराय": return "#";
            case "मधेपुरा": return "#";
            case "मधुबनी": return "#";
            case "मुज़फ़्फ़रपुर": return "#";
            case "नालंदा": return "#";
            case "नवादा": return "#";
            case "पटना": return "#";
            case "पूर्णिया": return "#";
            case "रोहतास": return "#";
            case "सहारसा": return "#";
            case "समस्तीपुर": return "#";
            case "सारण": return "#";
            case "शेख़पुरा": return "#";
            case "शोहर": return "#";
            case "सीतामढ़ी": return "#";
            case "सीवान": return "#";
            case "सुपौल": return "#";
            case "वैशाली": return "#";
            case "पश्चिमी चम्पारण": return "#";
            case "मुंगेर": return "#";
            default: return null;
        }
    }
}