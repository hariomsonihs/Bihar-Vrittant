package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.button.MaterialButton;

import java.util.List;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.firebase.FirebaseManager;
import codevora.biharvrittant.bihar.models.ContentItem;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class DynamicContentFragment extends Fragment {
    
    private static final String ARG_SECTION_ID = "section_id";
    private LinearLayout container;
    private ModernCardDesigner cardDesigner;
    private String sectionId;
    
    public static DynamicContentFragment newInstance(String sectionId) {
        DynamicContentFragment fragment = new DynamicContentFragment();
        Bundle args = new Bundle();
        args.putString(ARG_SECTION_ID, sectionId);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_universal_info, container, false);
        
        if (getArguments() != null) {
            sectionId = getArguments().getString(ARG_SECTION_ID);
        }
        
        initViews(view);
        loadDynamicContent();
        
        return view;
    }
    
    private void initViews(View view) {
        container = view.findViewById(R.id.universal_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadDynamicContent() {
        if (sectionId == null) {
            showErrorMessage("Section ID not provided");
            return;
        }
        
        FirebaseManager firebaseManager = FirebaseManager.getInstance();
        if (!firebaseManager.isInitialized()) {
            showErrorMessage("Firebase not initialized. Please check configuration.");
            return;
        }
        
        firebaseManager.getSectionContent(sectionId, new FirebaseManager.DataCallback<List<ContentItem>>() {
            @Override
            public void onSuccess(List<ContentItem> items) {
                container.removeAllViews();
                if (items.isEmpty()) {
                    showEmptyMessage();
                } else {
                    for (ContentItem item : items) {
                        addDynamicCard(item);
                    }
                }
            }
            
            @Override
            public void onError(String error) {
                showErrorMessage("Error loading content: " + error);
            }
        });
    }
    
    private void addDynamicCard(ContentItem item) {
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView titleView = cardDesigner.createModernTitle(item.getTitle());
        
        if (item.getDescription() != null && !item.getDescription().isEmpty()) {
            TextView descView = cardDesigner.createModernDescription(item.getDescription());
            cardContent.addView(titleView);
            cardContent.addView(descView);
        } else {
            cardContent.addView(titleView);
        }
        
        if (item.getUrl() != null && !item.getUrl().isEmpty()) {
            MaterialButton moreBtn = cardDesigner.createModernButton("और जानें");
            moreBtn.setOnClickListener(v -> openWebPage(item.getUrl(), item.getTitle()));
            cardContent.addView(moreBtn);
        }
        
        cardView.addView(cardContent);
        container.addView(cardView);
    }
    
    private void showErrorMessage(String message) {
        container.removeAllViews();
        CardView errorCard = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView errorView = cardDesigner.createModernTitle("⚠️ Error");
        TextView messageView = cardDesigner.createModernDescription(message);
        
        cardContent.addView(errorView);
        cardContent.addView(messageView);
        errorCard.addView(cardContent);
        container.addView(errorCard);
    }
    
    private void showEmptyMessage() {
        container.removeAllViews();
        CardView emptyCard = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView emptyView = cardDesigner.createModernTitle("📝 No Content Available");
        TextView messageView = cardDesigner.createModernDescription("Content will be added soon through the admin panel.");
        
        cardContent.addView(emptyView);
        cardContent.addView(messageView);
        emptyCard.addView(cardContent);
        container.addView(emptyCard);
    }
    
    private void openWebPage(String url, String title) {
        GenericWebViewFragment webViewFragment = GenericWebViewFragment.newInstance(title);
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, webViewFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}