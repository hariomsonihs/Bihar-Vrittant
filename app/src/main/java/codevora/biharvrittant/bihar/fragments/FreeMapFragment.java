package codevora.biharvrittant.bihar.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polygon;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.models.BiharDistrict;
import codevora.biharvrittant.bihar.services.BiharDistrictService;

public class FreeMapFragment extends Fragment {

    private MapView mapView;
    private IMapController mapController;
    private Map<String, BiharDistrict> districtData;
    private List<Marker> districtMarkers;
    private List<Polygon> districtPolygons;
    
    private EditText etSearchDistrict;
    private MaterialButton btnViewMode, btnResetView, btnCloseInfo;
    private CardView cardDistrictInfo;
    private TextView tvDistrictName, tvPopulation, tvArea, tvFamousFor;
    
    private boolean isSatelliteMode = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Configuration.getInstance().load(getContext(), PreferenceManager.getDefaultSharedPreferences(getContext()));
        
        View view = inflater.inflate(R.layout.fragment_free_map, container, false);
        
        initializeDistrictData();
        initializeUI(view);
        initializeMap(view);
        
        return view;
    }
    
    private void initializeDistrictData() {
        BiharDistrictService districtService = BiharDistrictService.getInstance();
        districtData = districtService.getAllDistricts();
    }
    
    private void initializeUI(View view) {
        etSearchDistrict = view.findViewById(R.id.et_search_district);
        btnViewMode = view.findViewById(R.id.btn_view_mode);
        btnResetView = view.findViewById(R.id.btn_reset_view);
        cardDistrictInfo = view.findViewById(R.id.card_district_info);
        tvDistrictName = view.findViewById(R.id.tv_district_name);
        tvPopulation = view.findViewById(R.id.tv_population);
        tvArea = view.findViewById(R.id.tv_area);
        tvFamousFor = view.findViewById(R.id.tv_famous_for);
        btnCloseInfo = view.findViewById(R.id.btn_close_info);
        
        setupUIListeners();
    }
    
    private void setupUIListeners() {
        etSearchDistrict.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 2) {
                    searchDistrict(s.toString());
                }
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
        
        btnViewMode.setOnClickListener(v -> toggleViewMode());
        btnResetView.setOnClickListener(v -> resetMapView());
        btnCloseInfo.setOnClickListener(v -> hideDistrictInfo());
    }
    
    private void initializeMap(View view) {
        mapView = view.findViewById(R.id.mapview);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        
        mapController = mapView.getController();
        mapController.setZoom(9.0);
        mapController.setCenter(new GeoPoint(25.0961, 85.3131));
        
        mapView.setMinZoomLevel(8.0);
        mapView.setMaxZoomLevel(18.0);
        
        districtMarkers = new ArrayList<>();
        districtPolygons = new ArrayList<>();
        
        if (districtData != null && !districtData.isEmpty()) {
            addDistrictsToMap();
        }
    }
    
    private void addDistrictsToMap() {
        if (districtData != null && !districtData.isEmpty()) {
            for (BiharDistrict district : districtData.values()) {
                addDistrictMarker(district);
                addDistrictBoundary(district);
            }
        }
    }
    
    private void addDistrictMarker(BiharDistrict district) {
        Marker marker = new Marker(mapView);
        marker.setPosition(district.getCenter());
        marker.setTitle(district.getName());
        marker.setSnippet("जनसंख्या: " + district.getPopulation() + " | क्षेत्रफल: " + district.getArea() + " वर्ग किमी");
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        
        marker.setOnMarkerClickListener((marker1, mapView1) -> {
            showDistrictDetails(district);
            zoomToDistrict(district);
            return true;
        });
        
        mapView.getOverlays().add(marker);
        districtMarkers.add(marker);
    }
    
    private void addDistrictBoundary(BiharDistrict district) {
        if (district.getBoundaryPoints() != null && !district.getBoundaryPoints().isEmpty()) {
            Polygon polygon = new Polygon();
            polygon.setPoints(district.getBoundaryPoints());
            
            int[] colors = {
                Color.parseColor("#FF6B35"), Color.parseColor("#4ECDC4"), 
                Color.parseColor("#45B7D1"), Color.parseColor("#96CEB4"), 
                Color.parseColor("#FFEAA7"), Color.parseColor("#DDA0DD"), 
                Color.parseColor("#98D8C8"), Color.parseColor("#F7DC6F")
            };
            
            int colorIndex = Math.abs(district.getName().hashCode()) % colors.length;
            int fillColor = colors[colorIndex];
            
            polygon.setStrokeColor(Color.parseColor("#2C3E50"));
            polygon.setStrokeWidth(4);
            polygon.setFillColor(Color.argb(120, Color.red(fillColor), Color.green(fillColor), Color.blue(fillColor)));
            
            polygon.setOnClickListener((polygon1, mapView1, eventPos) -> {
                showDistrictDetails(district);
                zoomToDistrict(district);
                return true;
            });
            
            mapView.getOverlays().add(polygon);
            districtPolygons.add(polygon);
        }
    }
    
    private void showDistrictDetails(BiharDistrict district) {
        tvDistrictName.setText(district.getName());
        tvPopulation.setText(district.getPopulation());
        tvArea.setText(district.getArea() + " वर्ग किमी");
        tvFamousFor.setText(district.getFamousFor());
        
        cardDistrictInfo.setVisibility(View.VISIBLE);
        cardDistrictInfo.setAlpha(0f);
        cardDistrictInfo.animate().alpha(1f).setDuration(300).start();
    }
    
    private void hideDistrictInfo() {
        cardDistrictInfo.animate().alpha(0f).setDuration(300).withEndAction(() -> 
            cardDistrictInfo.setVisibility(View.GONE)).start();
    }
    
    private void zoomToDistrict(BiharDistrict district) {
        mapController.animateTo(district.getCenter());
        mapController.setZoom(12.0);
    }
    
    private void resetMapView() {
        mapController.animateTo(new GeoPoint(25.0961, 85.3131));
        mapController.setZoom(9.0);
        hideDistrictInfo();
    }
    
    private void toggleViewMode() {
        isSatelliteMode = !isSatelliteMode;
        
        if (isSatelliteMode) {
            btnViewMode.setText("Normal");
            mapView.setTileSource(TileSourceFactory.DEFAULT_TILE_SOURCE);
        } else {
            btnViewMode.setText("Satellite");
            mapView.setTileSource(TileSourceFactory.MAPNIK);
        }
        
        mapView.invalidate();
    }
    
    private void searchDistrict(String query) {
        if (districtData != null && !districtData.isEmpty()) {
            for (BiharDistrict district : districtData.values()) {
                if (district.getName().toLowerCase().contains(query.toLowerCase())) {
                    zoomToDistrict(district);
                    showDistrictDetails(district);
                    return;
                }
            }
        }
        Toast.makeText(getContext(), "जिला नहीं मिला: " + query, Toast.LENGTH_SHORT).show();
    }
    
    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }
    
    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) {
            mapView.onDetach();
        }
    }
}