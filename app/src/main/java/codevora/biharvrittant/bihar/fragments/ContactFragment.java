package codevora.biharvrittant.bihar.fragments;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import codevora.biharvrittant.bihar.R;

public class ContactFragment extends Fragment {
    
    private LinearLayout contactContainer;
    private TextInputEditText etName, etEmail, etPhone, etMessage;
    private MaterialButton btnSendMessage, btnCall, btnEmail;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bihar_info, container, false);
        
        initViews(view);
        loadContactContent();
        
        return view;
    }
    
    private void initViews(View view) {
        contactContainer = view.findViewById(R.id.explore_container);
    }
    
    private void loadContactContent() {
        // Contact Info Card
        addContactInfoCard();
        
        // Contact Form Card
        addContactFormCard();
        
        // Quick Actions Card
        addQuickActionsCard();
    }
    
    private void addContactInfoCard() {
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
        gradient.setColors(new int[]{0xFF1565C0, 0xFF42A5F5});
        gradient.setOrientation(GradientDrawable.Orientation.TL_BR);
        cardView.setBackground(gradient);
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        TextView titleView = new TextView(getContext());
        titleView.setText("📞 संपर्क जानकारी");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        TextView infoView = new TextView(getContext());
        infoView.setText("हमसे जुड़ें और अपने सुझाव, फीडबैक या किसी भी प्रकार की सहायता के लिए संपर्क करें।\n\n" +
                        "📧 ईमेल: hariomsoni0818@gmail.com\n" +
                        "📱 मोबाइल: +91 7667110195\n" +
                        "💬 WhatsApp: +91 7667110195\n" +
                        "⏰ समय: सुबह 9:00 से रात 9:00 तक");
        infoView.setTextSize(14);
        infoView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        infoView.setAlpha(0.9f);
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        infoParams.setMargins(0, 16, 0, 0);
        infoView.setLayoutParams(infoParams);
        
        cardContent.addView(titleView);
        cardContent.addView(infoView);
        cardView.addView(cardContent);
        contactContainer.addView(cardView);
    }
    
    private void addContactFormCard() {
        CardView cardView = new CardView(getContext());
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(12);
        cardView.setRadius(20);
        cardView.setCardBackgroundColor(ContextCompat.getColor(getContext(), android.R.color.white));
        
        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(24, 24, 24, 24);
        
        TextView titleView = new TextView(getContext());
        titleView.setText("💬 संदेश भेजें");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), R.color.text_primary));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        
        TextView subtitleView = new TextView(getContext());
        subtitleView.setText("आपका संदेश सीधे WhatsApp पर भेजा जाएगा");
        subtitleView.setTextSize(12);
        subtitleView.setTextColor(ContextCompat.getColor(getContext(), R.color.text_secondary));
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        subtitleParams.setMargins(0, 4, 0, 20);
        subtitleView.setLayoutParams(subtitleParams);
        
        // Name Input
        TextInputLayout nameLayout = new TextInputLayout(getContext());
        nameLayout.setHint("आपका नाम *");
        nameLayout.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);
        LinearLayout.LayoutParams nameLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        nameLayoutParams.setMargins(0, 0, 0, 16);
        nameLayout.setLayoutParams(nameLayoutParams);
        
        etName = new TextInputEditText(getContext());
        nameLayout.addView(etName);
        
        // Email Input
        TextInputLayout emailLayout = new TextInputLayout(getContext());
        emailLayout.setHint("ईमेल पता *");
        emailLayout.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);
        LinearLayout.LayoutParams emailLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        emailLayoutParams.setMargins(0, 0, 0, 16);
        emailLayout.setLayoutParams(emailLayoutParams);
        
        etEmail = new TextInputEditText(getContext());
        etEmail.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        emailLayout.addView(etEmail);
        
        // Phone Input
        TextInputLayout phoneLayout = new TextInputLayout(getContext());
        phoneLayout.setHint("मोबाइल नंबर");
        phoneLayout.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);
        LinearLayout.LayoutParams phoneLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        phoneLayoutParams.setMargins(0, 0, 0, 16);
        phoneLayout.setLayoutParams(phoneLayoutParams);
        
        etPhone = new TextInputEditText(getContext());
        etPhone.setInputType(android.text.InputType.TYPE_CLASS_PHONE);
        phoneLayout.addView(etPhone);
        
        // Message Input
        TextInputLayout messageLayout = new TextInputLayout(getContext());
        messageLayout.setHint("आपका संदेश *");
        messageLayout.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);
        LinearLayout.LayoutParams messageLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        messageLayoutParams.setMargins(0, 0, 0, 20);
        messageLayout.setLayoutParams(messageLayoutParams);
        
        etMessage = new TextInputEditText(getContext());
        etMessage.setInputType(android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        etMessage.setMinLines(3);
        messageLayout.addView(etMessage);
        
        // Send Button
        btnSendMessage = new MaterialButton(getContext());
        btnSendMessage.setText("WhatsApp पर भेजें");
        btnSendMessage.setTextSize(14);
        btnSendMessage.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        btnSendMessage.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), android.R.color.holo_green_dark));
        btnSendMessage.setCornerRadius(25);
        btnSendMessage.setIcon(ContextCompat.getDrawable(getContext(), android.R.drawable.ic_menu_send));
        btnSendMessage.setIconTint(ContextCompat.getColorStateList(getContext(), android.R.color.white));
        btnSendMessage.setIconGravity(MaterialButton.ICON_GRAVITY_START);
        
        btnSendMessage.setOnClickListener(v -> sendWhatsAppMessage());
        
        cardContent.addView(titleView);
        cardContent.addView(subtitleView);
        cardContent.addView(nameLayout);
        cardContent.addView(emailLayout);
        cardContent.addView(phoneLayout);
        cardContent.addView(messageLayout);
        cardContent.addView(btnSendMessage);
        cardView.addView(cardContent);
        contactContainer.addView(cardView);
    }
    
    private void addQuickActionsCard() {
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
        titleView.setText("⚡ त्वरित संपर्क");
        titleView.setTextSize(20);
        titleView.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setShadowLayer(2, 1, 1, ContextCompat.getColor(getContext(), android.R.color.black));
        
        LinearLayout buttonsLayout = new LinearLayout(getContext());
        buttonsLayout.setOrientation(LinearLayout.HORIZONTAL);
        buttonsLayout.setWeightSum(2);
        LinearLayout.LayoutParams buttonsParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        buttonsParams.setMargins(0, 20, 0, 0);
        buttonsLayout.setLayoutParams(buttonsParams);
        
        // Call Button
        btnCall = new MaterialButton(getContext());
        btnCall.setText("कॉल करें");
        btnCall.setTextSize(12);
        btnCall.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        btnCall.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), android.R.color.transparent));
        btnCall.setStrokeColor(ContextCompat.getColorStateList(getContext(), android.R.color.white));
        btnCall.setStrokeWidth(2);
        btnCall.setCornerRadius(25);
        btnCall.setIcon(ContextCompat.getDrawable(getContext(), android.R.drawable.ic_menu_call));
        btnCall.setIconTint(ContextCompat.getColorStateList(getContext(), android.R.color.white));
        LinearLayout.LayoutParams callParams = new LinearLayout.LayoutParams(
            0, LinearLayout.LayoutParams.WRAP_CONTENT, 1
        );
        callParams.setMargins(0, 0, 8, 0);
        btnCall.setLayoutParams(callParams);
        
        btnCall.setOnClickListener(v -> makePhoneCall());
        
        // Email Button
        btnEmail = new MaterialButton(getContext());
        btnEmail.setText("ईमेल भेजें");
        btnEmail.setTextSize(12);
        btnEmail.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
        btnEmail.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), android.R.color.transparent));
        btnEmail.setStrokeColor(ContextCompat.getColorStateList(getContext(), android.R.color.white));
        btnEmail.setStrokeWidth(2);
        btnEmail.setCornerRadius(25);
        btnEmail.setIcon(ContextCompat.getDrawable(getContext(), android.R.drawable.ic_dialog_email));
        btnEmail.setIconTint(ContextCompat.getColorStateList(getContext(), android.R.color.white));
        LinearLayout.LayoutParams emailParams = new LinearLayout.LayoutParams(
            0, LinearLayout.LayoutParams.WRAP_CONTENT, 1
        );
        emailParams.setMargins(8, 0, 0, 0);
        btnEmail.setLayoutParams(emailParams);
        
        btnEmail.setOnClickListener(v -> sendEmail());
        
        buttonsLayout.addView(btnCall);
        buttonsLayout.addView(btnEmail);
        
        cardContent.addView(titleView);
        cardContent.addView(buttonsLayout);
        cardView.addView(cardContent);
        contactContainer.addView(cardView);
    }
    
    private void sendWhatsAppMessage() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String message = etMessage.getText().toString().trim();
        
        if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
            Toast.makeText(getContext(), "कृपया सभी आवश्यक फील्ड भरें", Toast.LENGTH_SHORT).show();
            return;
        }
        
        String whatsappMessage = "🔔 *बिहार वृत्तांत ऐप से संदेश*\n\n" +
                               "👤 *नाम:* " + name + "\n" +
                               "📧 *ईमेल:* " + email + "\n" +
                               (phone.isEmpty() ? "" : "📱 *मोबाइल:* " + phone + "\n") +
                               "\n💬 *संदेश:*\n" + message + "\n\n" +
                               "📱 *भेजा गया:* बिहार वृत्तांत ऐप से";
        
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://wa.me/917667110195?text=" + Uri.encode(whatsappMessage)));
            startActivity(intent);
            
            // Clear form
            etName.setText("");
            etEmail.setText("");
            etPhone.setText("");
            etMessage.setText("");
            
            Toast.makeText(getContext(), "WhatsApp खोला जा रहा है...", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(getContext(), "WhatsApp नहीं मिला। कृपया WhatsApp इंस्टॉल करें।", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void makePhoneCall() {
        try {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+917667110195"));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(getContext(), "कॉल नहीं कर सकते", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void sendEmail() {
        try {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:hariomsoni0818@gmail.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "बिहार वृत्तांत ऐप के बारे में");
            startActivity(Intent.createChooser(intent, "ईमेल भेजें"));
        } catch (Exception e) {
            Toast.makeText(getContext(), "ईमेल ऐप नहीं मिला", Toast.LENGTH_SHORT).show();
        }
    }
}