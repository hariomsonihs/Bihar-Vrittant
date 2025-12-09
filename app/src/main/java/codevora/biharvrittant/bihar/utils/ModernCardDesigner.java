package codevora.biharvrittant.bihar.utils;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

public class ModernCardDesigner {
    
    private Context context;
    
    public ModernCardDesigner(Context context) {
        this.context = context;
    }
    
    public CardView createGlassmorphismCard() {
        CardView cardView = new CardView(context);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(24);
        cardView.setRadius(28);
        
        // Glassmorphism effect
        GradientDrawable glassBg = new GradientDrawable();
        glassBg.setShape(GradientDrawable.RECTANGLE);
        glassBg.setCornerRadius(28);
        
        // Semi-transparent gradient with glass effect
        int[] glassColors = getRandomGlassGradient();
        glassBg.setColors(glassColors);
        glassBg.setOrientation(GradientDrawable.Orientation.TL_BR);
        
        // Add subtle border for glass effect
        glassBg.setStroke(2, Color.parseColor("#40FFFFFF"));
        
        cardView.setBackground(glassBg);
        
        // Add hover animation
        addHoverAnimation(cardView);
        
        return cardView;
    }
    
    public LinearLayout createModernCardContent() {
        LinearLayout cardContent = new LinearLayout(context);
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(28, 28, 28, 28);
        return cardContent;
    }
    
    public TextView createModernTitle(String text) {
        TextView titleView = new TextView(context);
        titleView.setText(text);
        titleView.setTextSize(22);
        titleView.setTextColor(Color.WHITE);
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        
        // Strong text shadow for better visibility
        titleView.setShadowLayer(12, 2, 2, Color.parseColor("#80000000"));
        
        // Add subtle animation
        addTextAnimation(titleView);
        
        return titleView;
    }
    
    public TextView createModernDescription(String text) {
        TextView descView = new TextView(context);
        descView.setText(text);
        descView.setTextSize(16);
        descView.setTextColor(Color.WHITE);
        descView.setAlpha(1.0f);
        descView.setLineSpacing(6, 1.2f);
        
        // Add text shadow for better readability
        descView.setShadowLayer(8, 1, 1, Color.parseColor("#60000000"));
        
        LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        descParams.setMargins(0, 16, 0, 20);
        descView.setLayoutParams(descParams);
        
        return descView;
    }
    
    public MaterialButton createModernButton(String text) {
        MaterialButton button = new MaterialButton(context);
        button.setText(text);
        button.setTextSize(14);
        button.setTextColor(Color.WHITE);
        button.setTypeface(null, android.graphics.Typeface.BOLD);
        
        // Vibrant button styling
        GradientDrawable buttonBg = new GradientDrawable();
        buttonBg.setShape(GradientDrawable.RECTANGLE);
        buttonBg.setCornerRadius(25);
        buttonBg.setColors(new int[]{
            Color.parseColor("#80FFFFFF"),
            Color.parseColor("#60FFFFFF")
        });
        buttonBg.setStroke(2, Color.parseColor("#CCFFFFFF"));
        
        button.setBackground(buttonBg);
        button.setElevation(12);
        
        // Add text shadow
        button.setShadowLayer(6, 1, 1, Color.parseColor("#40000000"));
        
        // Add button animation
        addButtonAnimation(button);
        
        return button;
    }
    
    private int[] getRandomGlassGradient() {
        int[][] modernGradients = {
            // Vibrant gradients with better opacity
            {Color.parseColor("#CC667eea"), Color.parseColor("#CC764ba2")}, // Blue-Purple
            {Color.parseColor("#CCf093fb"), Color.parseColor("#CCf5576c")}, // Pink-Orange
            {Color.parseColor("#CC4facfe"), Color.parseColor("#CC00f2fe")}, // Blue-Cyan
            {Color.parseColor("#CC43e97b"), Color.parseColor("#CC38f9d7")}, // Green-Teal
            {Color.parseColor("#CCfa709a"), Color.parseColor("#CCfee140")}, // Pink-Yellow
            {Color.parseColor("#CCa8edea"), Color.parseColor("#CCfed6e3")}, // Cyan-Pink
            {Color.parseColor("#CCff6b6b"), Color.parseColor("#CCfeca57")}, // Red-Yellow
            {Color.parseColor("#CC48cae4"), Color.parseColor("#CC023e8a")}  // Ocean Blue
        };
        
        int index = (int) (Math.random() * modernGradients.length);
        return modernGradients[index];
    }
    
    private void addHoverAnimation(CardView cardView) {
        cardView.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case android.view.MotionEvent.ACTION_DOWN:
                    ObjectAnimator scaleDownX = ObjectAnimator.ofFloat(v, "scaleX", 0.98f);
                    ObjectAnimator scaleDownY = ObjectAnimator.ofFloat(v, "scaleY", 0.98f);
                    ObjectAnimator elevationDown = ObjectAnimator.ofFloat(v, "elevation", 16f);
                    
                    scaleDownX.setDuration(150);
                    scaleDownY.setDuration(150);
                    elevationDown.setDuration(150);
                    
                    scaleDownX.setInterpolator(new AccelerateDecelerateInterpolator());
                    scaleDownY.setInterpolator(new AccelerateDecelerateInterpolator());
                    
                    scaleDownX.start();
                    scaleDownY.start();
                    elevationDown.start();
                    break;
                    
                case android.view.MotionEvent.ACTION_UP:
                case android.view.MotionEvent.ACTION_CANCEL:
                    ObjectAnimator scaleUpX = ObjectAnimator.ofFloat(v, "scaleX", 1.0f);
                    ObjectAnimator scaleUpY = ObjectAnimator.ofFloat(v, "scaleY", 1.0f);
                    ObjectAnimator elevationUp = ObjectAnimator.ofFloat(v, "elevation", 24f);
                    
                    scaleUpX.setDuration(150);
                    scaleUpY.setDuration(150);
                    elevationUp.setDuration(150);
                    
                    scaleUpX.setInterpolator(new AccelerateDecelerateInterpolator());
                    scaleUpY.setInterpolator(new AccelerateDecelerateInterpolator());
                    
                    scaleUpX.start();
                    scaleUpY.start();
                    elevationUp.start();
                    break;
            }
            return false;
        });
    }
    
    private void addTextAnimation(TextView textView) {
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(textView, "alpha", 0f, 1f);
        ObjectAnimator slideIn = ObjectAnimator.ofFloat(textView, "translationY", 20f, 0f);
        
        fadeIn.setDuration(600);
        slideIn.setDuration(600);
        
        fadeIn.setInterpolator(new AccelerateDecelerateInterpolator());
        slideIn.setInterpolator(new AccelerateDecelerateInterpolator());
        
        fadeIn.start();
        slideIn.start();
    }
    
    private void addButtonAnimation(MaterialButton button) {
        button.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case android.view.MotionEvent.ACTION_DOWN:
                    ObjectAnimator scaleDown = ObjectAnimator.ofFloat(v, "scaleX", 0.95f);
                    ObjectAnimator scaleDownY = ObjectAnimator.ofFloat(v, "scaleY", 0.95f);
                    
                    scaleDown.setDuration(100);
                    scaleDownY.setDuration(100);
                    
                    scaleDown.start();
                    scaleDownY.start();
                    break;
                    
                case android.view.MotionEvent.ACTION_UP:
                case android.view.MotionEvent.ACTION_CANCEL:
                    ObjectAnimator scaleUp = ObjectAnimator.ofFloat(v, "scaleX", 1.0f);
                    ObjectAnimator scaleUpY = ObjectAnimator.ofFloat(v, "scaleY", 1.0f);
                    
                    scaleUp.setDuration(100);
                    scaleUpY.setDuration(100);
                    
                    scaleUp.start();
                    scaleUpY.start();
                    break;
            }
            return false;
        });
    }
    
    public void addInfoCard(LinearLayout container, String title, String description) {
        CardView cardView = createGlassmorphismCard();
        LinearLayout cardContent = createModernCardContent();
        
        TextView titleView = createModernTitle(title);
        TextView descView = createModernDescription(description);
        MaterialButton moreBtn = createModernButton("और जानें");
        
        moreBtn.setOnClickListener(v -> {
            // Can be extended for specific actions per section
        });
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        container.addView(cardView);
    }
}