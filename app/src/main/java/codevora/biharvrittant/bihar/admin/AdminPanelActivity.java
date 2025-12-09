package codevora.biharvrittant.bihar.admin;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import codevora.biharvrittant.bihar.R;
import codevora.biharvrittant.bihar.firebase.FirebaseManager;
import codevora.biharvrittant.bihar.models.ContentItem;
import codevora.biharvrittant.bihar.models.Section;
import codevora.biharvrittant.bihar.utils.ModernCardDesigner;

public class AdminPanelActivity extends AppCompatActivity {
    
    private RecyclerView sectionsRecycler;
    private LinearLayout adminContainer;
    private ProgressBar progressBar;
    private TextView statusText;
    private FloatingActionButton fabAdd;
    private ModernCardDesigner cardDesigner;
    private FirebaseManager firebaseManager;
    private AdminSectionsAdapter sectionsAdapter;
    private List<Section> sectionsList;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_panel);
        
        initViews();
        setupFirebase();
        loadSections();
    }
    
    private void initViews() {
        sectionsRecycler = findViewById(R.id.admin_sections_recycler);
        progressBar = findViewById(R.id.progress_bar);
        statusText = findViewById(R.id.status_text);
        fabAdd = findViewById(R.id.fab_add_section);
        cardDesigner = new ModernCardDesigner(this);
        
        sectionsList = new ArrayList<>();
        sectionsAdapter = new AdminSectionsAdapter(sectionsList, this::onSectionClick, this::onSectionLongClick);
        
        sectionsRecycler.setLayoutManager(new LinearLayoutManager(this));
        sectionsRecycler.setAdapter(sectionsAdapter);
        
        fabAdd.setOnClickListener(v -> showAddSectionDialog());
    }
    
    private void setupFirebase() {
        firebaseManager = FirebaseManager.getInstance();
        
        if (!firebaseManager.isInitialized()) {
            statusText.setText("❌ Firebase not initialized. Check google-services.json");
            statusText.setVisibility(View.VISIBLE);
            fabAdd.setEnabled(false);
            return;
        }
        
        statusText.setText("✅ Firebase connected successfully");
        statusText.setVisibility(View.VISIBLE);
    }
    
    private void loadSections() {
        if (!firebaseManager.isInitialized()) {
            return;
        }
        
        progressBar.setVisibility(View.VISIBLE);
        
        firebaseManager.getAllSections(new FirebaseManager.DataCallback<List<Section>>() {
            @Override
            public void onSuccess(List<Section> sections) {
                progressBar.setVisibility(View.GONE);
                sectionsList.clear();
                sectionsList.addAll(sections);
                sectionsAdapter.notifyDataSetChanged();
                
                if (sections.isEmpty()) {
                    statusText.setText("📝 No sections found. Add your first section!");
                    statusText.setVisibility(View.VISIBLE);
                } else {
                    statusText.setVisibility(View.GONE);
                }
            }
            
            @Override
            public void onError(String error) {
                progressBar.setVisibility(View.GONE);
                statusText.setText("❌ Error loading sections: " + error);
                statusText.setVisibility(View.VISIBLE);
                Toast.makeText(AdminPanelActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }
    
    private void showAddSectionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Section");
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);
        
        EditText titleInput = new EditText(this);
        titleInput.setHint("Section Title (e.g., Bihar History)");
        layout.addView(titleInput);
        
        EditText descInput = new EditText(this);
        descInput.setHint("Section Description");
        layout.addView(descInput);
        
        builder.setView(layout);
        
        builder.setPositiveButton("Add", (dialog, which) -> {
            String title = titleInput.getText().toString().trim();
            String description = descInput.getText().toString().trim();
            
            if (title.isEmpty()) {
                Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
                return;
            }
            
            Section section = new Section();
            section.setTitle(title);
            section.setDescription(description);
            section.setActive(true);
            section.setCreatedAt(System.currentTimeMillis());
            
            addSection(section);
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void addSection(Section section) {
        progressBar.setVisibility(View.VISIBLE);
        
        firebaseManager.addSection(section, new FirebaseManager.DataCallback<String>() {
            @Override
            public void onSuccess(String message) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(AdminPanelActivity.this, message, Toast.LENGTH_SHORT).show();
                loadSections(); // Refresh the list
            }
            
            @Override
            public void onError(String error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(AdminPanelActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }
    
    private void onSectionClick(Section section) {
        // Open section content management
        showSectionContentDialog(section);
    }
    
    private void onSectionLongClick(Section section) {
        // Show options menu for section
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Section Options: " + section.getTitle());
        
        String[] options = {"Manage Content", "Edit Section", "Delete Section"};
        
        builder.setItems(options, (dialog, which) -> {
            switch (which) {
                case 0:
                    showSectionContentDialog(section);
                    break;
                case 1:
                    showEditSectionDialog(section);
                    break;
                case 2:
                    confirmDeleteSection(section);
                    break;
            }
        });
        
        builder.show();
    }
    
    private void showSectionContentDialog(Section section) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Content to: " + section.getTitle());
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);
        
        EditText titleInput = new EditText(this);
        titleInput.setHint("Content Title");
        layout.addView(titleInput);
        
        EditText urlInput = new EditText(this);
        urlInput.setHint("Web URL (optional)");
        layout.addView(urlInput);
        
        EditText descInput = new EditText(this);
        descInput.setHint("Description");
        layout.addView(descInput);
        
        builder.setView(layout);
        
        builder.setPositiveButton("Add Content", (dialog, which) -> {
            String title = titleInput.getText().toString().trim();
            String url = urlInput.getText().toString().trim();
            String description = descInput.getText().toString().trim();
            
            if (title.isEmpty()) {
                Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
                return;
            }
            
            ContentItem item = new ContentItem();
            item.setTitle(title);
            item.setUrl(url.isEmpty() ? null : url);
            item.setDescription(description);
            item.setActive(true);
            item.setCreatedAt(System.currentTimeMillis());
            
            addContentItem(section.getId(), item);
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void addContentItem(String sectionId, ContentItem item) {
        progressBar.setVisibility(View.VISIBLE);
        
        firebaseManager.addContentItem(sectionId, item, new FirebaseManager.DataCallback<String>() {
            @Override
            public void onSuccess(String message) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(AdminPanelActivity.this, message, Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onError(String error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(AdminPanelActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }
    
    private void showEditSectionDialog(Section section) {
        // Implementation for editing section
        Toast.makeText(this, "Edit functionality coming soon", Toast.LENGTH_SHORT).show();
    }
    
    private void confirmDeleteSection(Section section) {
        new AlertDialog.Builder(this)
            .setTitle("Delete Section")
            .setMessage("Are you sure you want to delete '" + section.getTitle() + "'?")
            .setPositiveButton("Delete", (dialog, which) -> {
                // Implementation for deleting section
                Toast.makeText(this, "Delete functionality coming soon", Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}