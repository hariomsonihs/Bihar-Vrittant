package codevora.biharvrittant.bihar.firebase;

import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import codevora.biharvrittant.bihar.models.ContentItem;
import codevora.biharvrittant.bihar.models.Section;

public class FirebaseManager {
    private static final String TAG = "FirebaseManager";
    private static FirebaseManager instance;
    private DatabaseReference database;
    private boolean isInitialized = false;
    
    private FirebaseManager() {
        try {
            FirebaseDatabase.getInstance().setPersistenceEnabled(true);
            database = FirebaseDatabase.getInstance().getReference();
            isInitialized = true;
            Log.d(TAG, "Firebase initialized successfully");
        } catch (Exception e) {
            Log.e(TAG, "Firebase initialization failed", e);
            isInitialized = false;
        }
    }
    
    public static FirebaseManager getInstance() {
        if (instance == null) {
            instance = new FirebaseManager();
        }
        return instance;
    }
    
    public boolean isInitialized() {
        return isInitialized;
    }
    
    public void getAllSections(DataCallback<List<Section>> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        database.child("sections").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<Section> sections = new ArrayList<>();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Section section = snapshot.getValue(Section.class);
                    if (section != null) {
                        section.setId(snapshot.getKey());
                        sections.add(section);
                    }
                }
                callback.onSuccess(sections);
            }
            
            @Override
            public void onCancelled(DatabaseError databaseError) {
                callback.onError(databaseError.getMessage());
            }
        });
    }
    
    public void getSectionContent(String sectionId, DataCallback<List<ContentItem>> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        database.child("sections").child(sectionId).child("items")
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    List<ContentItem> items = new ArrayList<>();
                    for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                        ContentItem item = snapshot.getValue(ContentItem.class);
                        if (item != null) {
                            item.setId(snapshot.getKey());
                            if (item.isActive()) {
                                items.add(item);
                            }
                        }
                    }
                    callback.onSuccess(items);
                }
                
                @Override
                public void onCancelled(DatabaseError databaseError) {
                    callback.onError(databaseError.getMessage());
                }
            });
    }
    
    public void addSection(Section section, DataCallback<String> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        String key = database.child("sections").push().getKey();
        if (key != null) {
            section.setId(key);
            database.child("sections").child(key).setValue(section)
                .addOnSuccessListener(aVoid -> callback.onSuccess("Section added successfully"))
                .addOnFailureListener(e -> callback.onError(e.getMessage()));
        } else {
            callback.onError("Failed to generate key");
        }
    }
    
    public void addContentItem(String sectionId, ContentItem item, DataCallback<String> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        String key = database.child("sections").child(sectionId).child("items").push().getKey();
        if (key != null) {
            item.setId(key);
            database.child("sections").child(sectionId).child("items").child(key).setValue(item)
                .addOnSuccessListener(aVoid -> callback.onSuccess("Content added successfully"))
                .addOnFailureListener(e -> callback.onError(e.getMessage()));
        } else {
            callback.onError("Failed to generate key");
        }
    }
    
    public void updateContentItem(String sectionId, ContentItem item, DataCallback<String> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        if (item.getId() == null) {
            callback.onError("Item ID is required for update");
            return;
        }
        
        database.child("sections").child(sectionId).child("items").child(item.getId()).setValue(item)
            .addOnSuccessListener(aVoid -> callback.onSuccess("Content updated successfully"))
            .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }
    
    public void deleteContentItem(String sectionId, String itemId, DataCallback<String> callback) {
        if (!isInitialized) {
            callback.onError("Firebase not initialized");
            return;
        }
        
        database.child("sections").child(sectionId).child("items").child(itemId).removeValue()
            .addOnSuccessListener(aVoid -> callback.onSuccess("Content deleted successfully"))
            .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }
    
    public interface DataCallback<T> {
        void onSuccess(T data);
        void onError(String error);
    }
}