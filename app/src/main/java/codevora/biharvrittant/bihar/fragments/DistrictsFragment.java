package codevora.biharvrittant.bihar.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.adapters.DistrictAdapter;
import codevora.biharvrittant.bihar.models.BiharDistrict;
import codevora.biharvrittant.bihar.services.BiharDistrictService;
import org.osmdroid.util.GeoPoint;

public class DistrictsFragment extends Fragment {
    
    private RecyclerView districtsRecyclerView;
    private EditText searchEditText;
    private DistrictAdapter districtAdapter;
    private List<BiharDistrict> districtsList;
    private List<BiharDistrict> filteredList;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_districts, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupSearch();
        loadDistricts();
        
        return view;
    }
    
    private void initViews(View view) {
        districtsRecyclerView = view.findViewById(R.id.districts_recycler_view);
        searchEditText = view.findViewById(R.id.search_edit_text);
    }
    
    private void setupRecyclerView() {
        districtsList = new ArrayList<>();
        filteredList = new ArrayList<>();
        districtAdapter = new DistrictAdapter(filteredList);
        
        districtAdapter.setOnDistrictClickListener(district -> {
            DistrictWebViewFragment webViewFragment = DistrictWebViewFragment.newInstance(district.getName());
            getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, webViewFragment)
                .addToBackStack(null)
                .commit();
        });
        
        districtsRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 1));
        districtsRecyclerView.setAdapter(districtAdapter);
    }
    
    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterDistricts(s.toString());
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void filterDistricts(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(districtsList);
        } else {
            String searchQuery = query.toLowerCase().trim();
            for (BiharDistrict district : districtsList) {
                if (district.getName().toLowerCase().contains(searchQuery) ||
                    district.getEnglishName().toLowerCase().contains(searchQuery) ||
                    district.getHeadquarters().toLowerCase().contains(searchQuery) ||
                    district.getFamousFor().toLowerCase().contains(searchQuery)) {
                    filteredList.add(district);
                }
            }
        }
        districtAdapter.notifyDataSetChanged();
    }
    
    private void loadDistricts() {
        BiharDistrictService service = BiharDistrictService.getInstance();
        districtsList.addAll(service.getAllDistricts().values());
        filteredList.addAll(districtsList);
        districtAdapter.notifyDataSetChanged();
    }
}