package codevora.biharvrittant.bihar.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;

import java.util.Locale;

public class LanguageManager {
    
    private static final String PREF_NAME = "language_pref";
    private static final String KEY_LANGUAGE = "selected_language";
    
    public static final String LANGUAGE_HINDI = "hi";
    public static final String LANGUAGE_ENGLISH = "en";
    
    private static LanguageManager instance;
    private SharedPreferences preferences;
    
    private LanguageManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    public static LanguageManager getInstance(Context context) {
        if (instance == null) {
            instance = new LanguageManager(context.getApplicationContext());
        }
        return instance;
    }
    
    public void setLanguage(String languageCode) {
        preferences.edit().putString(KEY_LANGUAGE, languageCode).apply();
    }
    
    public String getLanguage() {
        return preferences.getString(KEY_LANGUAGE, LANGUAGE_HINDI);
    }
    
    public void applyLanguage(Context context) {
        String languageCode = getLanguage();
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
    
    public boolean isHindi() {
        return LANGUAGE_HINDI.equals(getLanguage());
    }
    
    public boolean isEnglish() {
        return LANGUAGE_ENGLISH.equals(getLanguage());
    }
}