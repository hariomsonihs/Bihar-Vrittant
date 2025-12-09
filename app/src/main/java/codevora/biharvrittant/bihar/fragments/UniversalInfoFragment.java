package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.utils.BiharDataProvider;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class UniversalInfoFragment extends Fragment {
    
    private static final String ARG_SECTION = "section";
    private LinearLayout container;
    private ModernCardDesigner cardDesigner;
    private String sectionType;
    
    public static UniversalInfoFragment newInstance(String section) {
        UniversalInfoFragment fragment = new UniversalInfoFragment();
        Bundle args = new Bundle();
        args.putString(ARG_SECTION, section);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_universal_info, container, false);
        
        if (getArguments() != null) {
            sectionType = getArguments().getString(ARG_SECTION);
        }
        
        initViews(view);
        loadContent();
        
        return view;
    }
    
    private void initViews(View view) {
        container = view.findViewById(R.id.universal_container);
        cardDesigner = new ModernCardDesigner(getContext());
    }
    
    private void loadContent() {
        BiharDataProvider.getSectionData(sectionType).forEach(item -> 
            cardDesigner.addInfoCard(container, item.getTitle(), item.getDescription())
        );
    }
}