package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.button.MaterialButton;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.models.ContentItem;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class SubItemsFragment extends Fragment {
    
    private static final String ARG_PARENT_ITEM = "parent_item";
    private LinearLayout container;
    private ModernCardDesigner cardDesigner;
    private ContentItem parentItem;
    
    public static SubItemsFragment newInstance(ContentItem parentItem) {
        SubItemsFragment fragment = new SubItemsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARENT_ITEM, parentItem);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_universal_info, container, false);
        
        if (getArguments() != null) {
            parentItem = (ContentItem) getArguments().getSerializable(ARG_PARENT_ITEM);
        }
        
        initViews(view);
        loadSubItems();
        
        return view;
    }
    
    private void initViews(View view) {
        container = view.findViewById(R.id.universal_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadSubItems() {
        if (parentItem != null) {
            addSubItemCard(parentItem);
        }
    }
    
    private void addSubItemCard(ContentItem item) {
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        TextView titleView = cardDesigner.createModernTitle(item.getDisplayTitle());
        TextView descView = cardDesigner.createModernDescription(item.getDescription());
        MaterialButton moreBtn = cardDesigner.createModernButton("और जानें");
        
        moreBtn.setOnClickListener(v -> {
            if (item.getUrl() != null && !item.getUrl().isEmpty()) {
                openWebPage(item.getUrl(), item.getTitle());
            }
        });
        
        cardContent.addView(titleView);
        cardContent.addView(descView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        container.addView(cardView);
    }
    
    private void openWebPage(String url, String title) {
        GenericWebViewFragment webViewFragment = GenericWebViewFragment.newInstance(title);
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, webViewFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}