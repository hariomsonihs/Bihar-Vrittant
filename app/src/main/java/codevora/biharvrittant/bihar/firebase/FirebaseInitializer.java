package codevora.biharvrittant.bihar.firebase;

import android.content.Context;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseInitializer {
    private static final String TAG = "FirebaseInitializer";
    private static boolean isInitialized = false;
    
    public static void initialize(Context context) {
        if (isInitialized) {
            Log.d(TAG, "Firebase already initialized");
            return;
        }
        
        try {
            // Initialize Firebase App
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context);
                Log.d(TAG, "Firebase App initialized");
            }
            
            // Enable offline persistence
            FirebaseDatabase database = FirebaseDatabase.getInstance();
            database.setPersistenceEnabled(true);
            
            // Set cache size (optional)
            database.setPersistenceCacheSizeBytes(10 * 1024 * 1024); // 10MB
            
            isInitialized = true;
            Log.d(TAG, "Firebase Database initialized with offline persistence");
            
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize Firebase", e);
            isInitialized = false;
        }
    }
    
    public static boolean isInitialized() {
        return isInitialized;
    }
    
    public static void checkConfiguration(Context context) {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                Log.e(TAG, "❌ Firebase not configured. Please check google-services.json file");
                return;
            }
            
            FirebaseApp app = FirebaseApp.getInstance();
            if (app.getOptions().getApiKey().isEmpty()) {
                Log.e(TAG, "❌ Firebase API key not found");
                return;
            }
            
            Log.d(TAG, "✅ Firebase configuration is valid");
            Log.d(TAG, "Project ID: " + app.getOptions().getProjectId());
            Log.d(TAG, "Application ID: " + app.getOptions().getApplicationId());
            
        } catch (Exception e) {
            Log.e(TAG, "❌ Firebase configuration error", e);
        }
    }
}