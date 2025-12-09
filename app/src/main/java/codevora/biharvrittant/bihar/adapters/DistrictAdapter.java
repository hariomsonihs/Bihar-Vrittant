package codevora.biharvrittant.bihar.adapters;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.models.BiharDistrict;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class DistrictAdapter extends RecyclerView.Adapter<DistrictAdapter.DistrictViewHolder> {
    
    private List<BiharDistrict> districtsList;
    private OnDistrictClickListener clickListener;
    private ModernCardDesigner cardDesigner;
    
    public interface OnDistrictClickListener {
        void onDistrictClick(BiharDistrict district);
    }
    
    public DistrictAdapter(List<BiharDistrict> districtsList) {
        this.districtsList = districtsList;
    }
    
    public void setOnDistrictClickListener(OnDistrictClickListener listener) {
        this.clickListener = listener;
    }
    
    @NonNull
    @Override
    public DistrictViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (cardDesigner == null) {
            cardDesigner = new ModernCardDesigner(parent.getContext());
        }
        CardView cardView = createDistrictCard(parent);
        return new DistrictViewHolder(cardView);
    }
    
    private CardView createDistrictCard(ViewGroup parent) {
        // Use ModernCardDesigner for consistent styling
        CardView cardView = cardDesigner.createGlassmorphismCard();
        RecyclerView.LayoutParams cardParams = new RecyclerView.LayoutParams(
            RecyclerView.LayoutParams.MATCH_PARENT,
            RecyclerView.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(20, 16, 20, 16);
        cardView.setLayoutParams(cardParams);
        
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        
        // District name using modern title
        TextView nameTextView = cardDesigner.createModernTitle("");
        nameTextView.setId(R.id.district_name);
        
        // Headquarters using modern description style
        TextView headquartersTextView = cardDesigner.createModernDescription("");
        headquartersTextView.setId(R.id.district_headquarters);
        headquartersTextView.setTextSize(15);
        LinearLayout.LayoutParams hqParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        hqParams.setMargins(0, 8, 0, 4);
        headquartersTextView.setLayoutParams(hqParams);
        
        // Area using modern description style
        TextView areaTextView = cardDesigner.createModernDescription("");
        areaTextView.setId(R.id.district_area);
        areaTextView.setTextSize(14);
        LinearLayout.LayoutParams areaParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        areaParams.setMargins(0, 4, 0, 4);
        areaTextView.setLayoutParams(areaParams);
        
        // Population using modern description style
        TextView populationTextView = cardDesigner.createModernDescription("");
        populationTextView.setId(R.id.district_population);
        populationTextView.setTextSize(14);
        LinearLayout.LayoutParams popParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        popParams.setMargins(0, 4, 0, 16);
        populationTextView.setLayoutParams(popParams);
        
        // More Details Button using modern button
        MaterialButton moreBtn = cardDesigner.createModernButton("अधिक जानकारी");
        
        cardContent.addView(nameTextView);
        cardContent.addView(headquartersTextView);
        cardContent.addView(areaTextView);
        cardContent.addView(populationTextView);
        cardContent.addView(moreBtn);
        cardView.addView(cardContent);
        
        return cardView;
    }
    

    
    @Override
    public void onBindViewHolder(@NonNull DistrictViewHolder holder, int position) {
        BiharDistrict district = districtsList.get(position);
        holder.bind(district, clickListener);
    }
    
    @Override
    public int getItemCount() {
        return districtsList.size();
    }
    
    static class DistrictViewHolder extends RecyclerView.ViewHolder {
        private TextView nameTextView;
        private TextView headquartersTextView;
        private TextView areaTextView;
        private TextView populationTextView;
        private MaterialButton moreBtn;
        
        public DistrictViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.district_name);
            headquartersTextView = itemView.findViewById(R.id.district_headquarters);
            areaTextView = itemView.findViewById(R.id.district_area);
            populationTextView = itemView.findViewById(R.id.district_population);
            // Find button by traversing the view hierarchy
            LinearLayout cardContent = (LinearLayout) ((CardView) itemView).getChildAt(0);
            moreBtn = (MaterialButton) cardContent.getChildAt(4);
        }
        
        public void bind(BiharDistrict district, OnDistrictClickListener clickListener) {
            nameTextView.setText("🏢 " + district.getName());
            headquartersTextView.setText("🏢 मुख्यालय: " + district.getHeadquarters());
            areaTextView.setText("🗺️ क्षेत्रफल: " + district.getArea() + " वर्ग किमी");
            populationTextView.setText("👥 जनसंख्या: " + district.getPopulation());
            
            moreBtn.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onDistrictClick(district);
                }
            });
        }
    }
}