package codevora.biharvrittant.bihar.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.models.NewsItem;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {
    
    private List<NewsItem> newsList;
    private OnNewsClickListener clickListener;
    
    public interface OnNewsClickListener {
        void onNewsClick(NewsItem newsItem);
    }
    
    public NewsAdapter(List<NewsItem> newsList, OnNewsClickListener clickListener) {
        this.newsList = newsList;
        this.clickListener = clickListener;
    }
    
    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news, parent, false);
        return new NewsViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        NewsItem newsItem = newsList.get(position);
        holder.bind(newsItem);
    }
    
    @Override
    public int getItemCount() {
        return newsList.size();
    }
    
    class NewsViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private TextView descriptionTextView;
        private TextView dateTextView;
        private TextView sourceTextView;
        
        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.news_title);
            descriptionTextView = itemView.findViewById(R.id.news_description);
            dateTextView = itemView.findViewById(R.id.news_date);
            sourceTextView = itemView.findViewById(R.id.news_source);
        }
        
        public void bind(NewsItem newsItem) {
            titleTextView.setText(newsItem.getTitle());
            descriptionTextView.setText(newsItem.getDescription());
            dateTextView.setText(newsItem.getDate());
            sourceTextView.setText(newsItem.getSource());
            
            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onNewsClick(newsItem);
                }
            });
        }
    }
}