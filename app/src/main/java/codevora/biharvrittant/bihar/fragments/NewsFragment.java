package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.adapters.NewsAdapter;
import codevora.biharvrittant.bihar.models.NewsItem;
import codevora.biharvrittant.bihar.services.NewsApiService;

public class NewsFragment extends Fragment {
    
    private RecyclerView newsRecyclerView;
    private ProgressBar loadingProgress;
    private SwipeRefreshLayout swipeRefreshLayout;
    private NewsAdapter newsAdapter;
    private List<NewsItem> newsList;
    private Handler autoRefreshHandler;
    private Runnable autoRefreshRunnable;
    private NewsApiService newsApiService;
    
    // Filter UI components
    private Spinner categorySpinner;
    private Spinner sourceSpinner;
    private Spinner languageSpinner;
    
    // Current filter selections
    private NewsApiService.NewsCategory selectedCategory = NewsApiService.NewsCategory.ALL;
    private NewsApiService.NewsSource selectedSource = NewsApiService.NewsSource.ALL;
    private NewsApiService.NewsLanguage selectedLanguage = NewsApiService.NewsLanguage.ALL;
    
    private static final int AUTO_REFRESH_INTERVAL = 300000; // 5 minutes for real API
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_news, container, false);
        
        initViews(view);
        setupRecyclerView();
        loadNews();
        startAutoRefresh();
        
        return view;
    }
    
    private void initViews(View view) {
        newsRecyclerView = view.findViewById(R.id.news_recycler_view);
        loadingProgress = view.findViewById(R.id.loading_progress);
        swipeRefreshLayout = view.findViewById(R.id.swipe_refresh_layout);
        
        // Filter spinners
        categorySpinner = view.findViewById(R.id.category_spinner);
        sourceSpinner = view.findViewById(R.id.source_spinner);
        languageSpinner = view.findViewById(R.id.language_spinner);
        
        setupFilterSpinners();
        
        swipeRefreshLayout.setOnRefreshListener(this::refreshNews);
        swipeRefreshLayout.setColorSchemeResources(
            R.color.primary_color,
            R.color.accent_color,
            R.color.primary_dark
        );
    }
    
    private void setupFilterSpinners() {
        // Category Spinner
        String[] categories = new String[NewsApiService.NewsCategory.values().length];
        for (int i = 0; i < NewsApiService.NewsCategory.values().length; i++) {
            categories[i] = NewsApiService.NewsCategory.values()[i].getHindi();
        }
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(categoryAdapter);
        
        // Source Spinner
        String[] sources = new String[NewsApiService.NewsSource.values().length];
        for (int i = 0; i < NewsApiService.NewsSource.values().length; i++) {
            sources[i] = NewsApiService.NewsSource.values()[i].getHindi();
        }
        ArrayAdapter<String> sourceAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, sources);
        sourceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sourceSpinner.setAdapter(sourceAdapter);
        
        // Language Spinner
        String[] languages = new String[NewsApiService.NewsLanguage.values().length];
        for (int i = 0; i < NewsApiService.NewsLanguage.values().length; i++) {
            languages[i] = NewsApiService.NewsLanguage.values()[i].getHindi();
        }
        ArrayAdapter<String> languageAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, languages);
        languageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        languageSpinner.setAdapter(languageAdapter);
        
        // Set listeners
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCategory = NewsApiService.NewsCategory.values()[position];
                loadFilteredNews();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        
        sourceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedSource = NewsApiService.NewsSource.values()[position];
                loadFilteredNews();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        
        languageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedLanguage = NewsApiService.NewsLanguage.values()[position];
                loadFilteredNews();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
    
    private void setupRecyclerView() {
        newsList = new ArrayList<>();
        newsAdapter = new NewsAdapter(newsList, this::openNewsDetail);
        newsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        newsRecyclerView.setAdapter(newsAdapter);
        
        // Initialize News API Service
        newsApiService = new NewsApiService();
    }
    
    private void openNewsDetail(NewsItem newsItem) {
        // Create news detail dialog
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_news_detail, null);
        
        android.widget.TextView titleView = dialogView.findViewById(R.id.news_detail_title);
        android.widget.TextView contentView = dialogView.findViewById(R.id.news_detail_content);
        android.widget.TextView sourceView = dialogView.findViewById(R.id.news_detail_source);
        android.widget.TextView dateView = dialogView.findViewById(R.id.news_detail_date);
        
        titleView.setText(newsItem.getTitle());
        contentView.setText(newsItem.getDescription());
        sourceView.setText("स्रोत: " + newsItem.getSource());
        dateView.setText(newsItem.getDate());
        
        builder.setView(dialogView)
               .setPositiveButton("बंद करें", null)
               .setNeutralButton("शेयर करें", (dialog, which) -> {
                   android.content.Intent shareIntent = new android.content.Intent(android.content.Intent.ACTION_SEND);
                   shareIntent.setType("text/plain");
                   shareIntent.putExtra(android.content.Intent.EXTRA_TEXT, 
                       newsItem.getTitle() + "\n\n" + newsItem.getDescription() + "\n\nस्रोत: " + newsItem.getSource());
                   startActivity(android.content.Intent.createChooser(shareIntent, "न्यूज़ शेयर करें"));
               })
               .create()
               .show();
    }
    
    private void loadNews() {
        loadFilteredNews();
    }
    
    private void loadFilteredNews() {
        if (!swipeRefreshLayout.isRefreshing()) {
            loadingProgress.setVisibility(View.VISIBLE);
        }
        
        // Fetch filtered news
        newsApiService.getFilteredNews(selectedCategory, selectedSource, selectedLanguage, new NewsApiService.NewsCallback() {
            @Override
            public void onSuccess(List<NewsItem> apiNewsList) {
                if (getActivity() != null && isAdded()) {
                    newsList.clear();
                    newsList.addAll(apiNewsList);
                    
                    loadingProgress.setVisibility(View.GONE);
                    swipeRefreshLayout.setRefreshing(false);
                    newsAdapter.notifyDataSetChanged();
                    
                    // Show filter info
                    String filterInfo = "समाचार अपडेट: " + selectedCategory.getHindi() + " | " + selectedSource.getHindi();
                    android.widget.Toast.makeText(getContext(), filterInfo, android.widget.Toast.LENGTH_SHORT).show();
                }
            }
            
            @Override
            public void onError(String error) {
                if (getActivity() != null && isAdded()) {
                    loadFallbackNews();
                    android.widget.Toast.makeText(getContext(), 
                        "नेटवर्क की समस्या: " + error, 
                        android.widget.Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    
    private void loadFallbackNews() {
        // Fallback news in case API fails
        newsList.clear();
        String today = java.text.DateFormat.getDateInstance().format(new java.util.Date());
        
        newsList.add(new NewsItem("बिहार में नई शिक्षा नीति का शुभारंभ", 
            "मुख्यमंत्री नीतीश कुमार ने राज्य में नई शिक्षा नीति की शुरुआत की है।", 
            today, "बिहार सरकार"));
        
        loadingProgress.setVisibility(View.GONE);
        swipeRefreshLayout.setRefreshing(false);
        newsAdapter.notifyDataSetChanged();
    }
    
    private void refreshNews() {
        // Clear existing news and force fresh load
        newsList.clear();
        newsAdapter.notifyDataSetChanged();
        
        // Create new service instance to avoid any caching
        newsApiService = new NewsApiService();
        loadFilteredNews();
    }
    
    private void startAutoRefresh() {
        autoRefreshHandler = new Handler();
        autoRefreshRunnable = new Runnable() {
            @Override
            public void run() {
                if (isAdded() && !swipeRefreshLayout.isRefreshing()) {
                    refreshNews();
                }
                autoRefreshHandler.postDelayed(this, AUTO_REFRESH_INTERVAL);
            }
        };
        autoRefreshHandler.postDelayed(autoRefreshRunnable, AUTO_REFRESH_INTERVAL);
    }
    
    @Override
    public void onDestroy() {
        super.onDestroy();
        if (autoRefreshHandler != null && autoRefreshRunnable != null) {
            autoRefreshHandler.removeCallbacks(autoRefreshRunnable);
        }
    }
}