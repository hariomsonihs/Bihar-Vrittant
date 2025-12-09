package codevora.biharvrittant.bihar.admin;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import codevora.biharvrittant.bihar.models.Section;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class AdminSectionsAdapter extends RecyclerView.Adapter<AdminSectionsAdapter.SectionViewHolder> {
    
    private List<Section> sections;
    private OnSectionClickListener clickListener;
    private OnSectionLongClickListener longClickListener;
    private ModernCardDesigner cardDesigner;
    
    public interface OnSectionClickListener {
        void onSectionClick(Section section);
    }
    
    public interface OnSectionLongClickListener {
        void onSectionLongClick(Section section);
    }
    
    public AdminSectionsAdapter(List<Section> sections, OnSectionClickListener clickListener, OnSectionLongClickListener longClickListener) {
        this.sections = sections;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }
    
    @NonNull
    @Override
    public SectionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (cardDesigner == null) {
            cardDesigner = new ModernCardDesigner(parent.getContext());
        }
        
        CardView cardView = cardDesigner.createGlassmorphismCard();
        LinearLayout cardContent = cardDesigner.createModernCardContent();
        cardView.addView(cardContent);
        
        return new SectionViewHolder(cardView, cardContent);
    }
    
    @Override
    public void onBindViewHolder(@NonNull SectionViewHolder holder, int position) {
        Section section = sections.get(position);
        holder.bind(section);
    }
    
    @Override
    public int getItemCount() {
        return sections.size();
    }
    
    class SectionViewHolder extends RecyclerView.ViewHolder {
        private LinearLayout cardContent;
        private TextView titleView;
        private TextView descriptionView;
        private TextView statusView;
        private TextView dateView;
        
        public SectionViewHolder(@NonNull View itemView, LinearLayout cardContent) {
            super(itemView);
            this.cardContent = cardContent;
            
            titleView = cardDesigner.createModernTitle("");
            descriptionView = cardDesigner.createModernDescription("");
            statusView = cardDesigner.createModernDescription("");
            dateView = cardDesigner.createModernDescription("");
            
            cardContent.addView(titleView);
            cardContent.addView(descriptionView);
            cardContent.addView(statusView);
            cardContent.addView(dateView);
            
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && clickListener != null) {
                    clickListener.onSectionClick(sections.get(position));
                }
            });
            
            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && longClickListener != null) {
                    longClickListener.onSectionLongClick(sections.get(position));
                    return true;
                }
                return false;
            });
        }
        
        public void bind(Section section) {
            titleView.setText("📁 " + section.getTitle());
            
            if (section.getDescription() != null && !section.getDescription().isEmpty()) {
                descriptionView.setText(section.getDescription());
                descriptionView.setVisibility(View.VISIBLE);
            } else {
                descriptionView.setVisibility(View.GONE);
            }
            
            statusView.setText(section.isActive() ? "🟢 Active" : "🔴 Inactive");
            
            if (section.getCreatedAt() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
                dateView.setText("📅 " + sdf.format(new Date(section.getCreatedAt())));
                dateView.setVisibility(View.VISIBLE);
            } else {
                dateView.setVisibility(View.GONE);
            }
        }
    }
}