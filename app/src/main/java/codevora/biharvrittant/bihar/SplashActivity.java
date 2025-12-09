package codevora.biharvrittant.bihar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import codevora.biharvrittant.bihar.utils.LanguageManager;

public class SplashActivity extends AppCompatActivity {
    
    private ImageView logoImageView;
    private ImageView mapImageView;
    private TextView appNameTextView;
    private TextView taglineTextView;
    private View loadingIndicator;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Apply saved language
        LanguageManager.getInstance(this).applyLanguage(this);
        
        // Hide status bar for full screen splash
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | 
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
        
        setContentView(R.layout.activity_splash);
        
        initViews();
        startAnimations();
        
        // Navigate to MainActivity after 3.5 seconds
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, 4500);
    }
    
    private void initViews() {
        logoImageView = findViewById(R.id.splash_logo);
        mapImageView = findViewById(R.id.splash_map);
        appNameTextView = findViewById(R.id.splash_app_name);
        taglineTextView = findViewById(R.id.splash_tagline);
        loadingIndicator = findViewById(R.id.loading_indicator);
    }
    
    private void startAnimations() {
        // Logo zoom in animation
        ObjectAnimator logoScaleX = ObjectAnimator.ofFloat(logoImageView, "scaleX", 0f, 1.2f, 1f);
        ObjectAnimator logoScaleY = ObjectAnimator.ofFloat(logoImageView, "scaleY", 0f, 1.2f, 1f);
        ObjectAnimator logoAlpha = ObjectAnimator.ofFloat(logoImageView, "alpha", 0f, 1f);
        
        AnimatorSet logoAnimSet = new AnimatorSet();
        logoAnimSet.playTogether(logoScaleX, logoScaleY, logoAlpha);
        logoAnimSet.setDuration(1000);
        logoAnimSet.setInterpolator(new BounceInterpolator());
        
        // App name slide in animation
        ObjectAnimator nameTranslateY = ObjectAnimator.ofFloat(appNameTextView, "translationY", 100f, 0f);
        ObjectAnimator nameAlpha = ObjectAnimator.ofFloat(appNameTextView, "alpha", 0f, 1f);
        
        AnimatorSet nameAnimSet = new AnimatorSet();
        nameAnimSet.playTogether(nameTranslateY, nameAlpha);
        nameAnimSet.setDuration(800);
        nameAnimSet.setStartDelay(500);
        nameAnimSet.setInterpolator(new AccelerateDecelerateInterpolator());
        
        // Tagline fade in animation
        ObjectAnimator taglineAlpha = ObjectAnimator.ofFloat(taglineTextView, "alpha", 0f, 1f);
        taglineAlpha.setDuration(600);
        taglineAlpha.setStartDelay(1000);
        
        // Map zoom in animation
        ObjectAnimator mapScaleX = ObjectAnimator.ofFloat(mapImageView, "scaleX", 0f, 1f);
        ObjectAnimator mapScaleY = ObjectAnimator.ofFloat(mapImageView, "scaleY", 0f, 1f);
        ObjectAnimator mapAlpha = ObjectAnimator.ofFloat(mapImageView, "alpha", 0f, 0.3f);
        ObjectAnimator mapRotation = ObjectAnimator.ofFloat(mapImageView, "rotation", -180f, 0f);
        
        AnimatorSet mapAnimSet = new AnimatorSet();
        mapAnimSet.playTogether(mapScaleX, mapScaleY, mapAlpha, mapRotation);
        mapAnimSet.setDuration(1200);
        mapAnimSet.setStartDelay(1500);
        mapAnimSet.setInterpolator(new AccelerateDecelerateInterpolator());
        
        // Loading indicator animation
        ObjectAnimator loadingAlpha = ObjectAnimator.ofFloat(loadingIndicator, "alpha", 0f, 1f);
        loadingAlpha.setDuration(500);
        loadingAlpha.setStartDelay(2500);
        
        // Start all animations
        logoAnimSet.start();
        nameAnimSet.start();
        taglineAlpha.start();
        mapAnimSet.start();
        loadingAlpha.start();
        
        // Continuous loading animation
        startLoadingAnimation();
    }
    
    private void startLoadingAnimation() {
        new Handler().postDelayed(() -> {
            ObjectAnimator pulse = ObjectAnimator.ofFloat(loadingIndicator, "scaleX", 1f, 1.1f, 1f);
            pulse.setDuration(800);
            pulse.setRepeatCount(ObjectAnimator.INFINITE);
            pulse.setRepeatMode(ObjectAnimator.REVERSE);
            
            ObjectAnimator pulseY = ObjectAnimator.ofFloat(loadingIndicator, "scaleY", 1f, 1.1f, 1f);
            pulseY.setDuration(800);
            pulseY.setRepeatCount(ObjectAnimator.INFINITE);
            pulseY.setRepeatMode(ObjectAnimator.REVERSE);
            
            pulse.start();
            pulseY.start();
        }, 2500);
    }
}