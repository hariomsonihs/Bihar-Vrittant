package codevora.biharvrittant.bihar;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import codevora.biharvrittant.bihar.fragments.AboutUsFragment;
import codevora.biharvrittant.bihar.fragments.AdministrationFragment;
import codevora.biharvrittant.bihar.fragments.BiharInfoFragment;
import codevora.biharvrittant.bihar.fragments.ContactFragment;
import codevora.biharvrittant.bihar.fragments.FreeMapFragment;
import codevora.biharvrittant.bihar.fragments.DistrictsFragment;
import codevora.biharvrittant.bihar.fragments.ExploreFragment;
import codevora.biharvrittant.bihar.fragments.HistoryFragment;
import codevora.biharvrittant.bihar.fragments.HomeFragment;
import codevora.biharvrittant.bihar.fragments.NewsFragment;
import codevora.biharvrittant.bihar.fragments.PoliticsFragment;
import codevora.biharvrittant.bihar.fragments.SchemesFragment;
import codevora.biharvrittant.bihar.fragments.UniversalInfoFragment;
import codevora.biharvrittant.bihar.fragments.DynamicContentFragment;
import codevora.biharvrittant.bihar.admin.AdminPanelActivity;
import codevora.biharvrittant.bihar.firebase.FirebaseInitializer;
import codevora.biharvrittant.bihar.utils.LanguageManager;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private BottomNavigationView bottomNavigation;
    private Toolbar toolbar;
    private NavigationView navigationView;
    private HomeFragment homeFragment;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize Firebase first
        FirebaseInitializer.initialize(this);
        FirebaseInitializer.checkConfiguration(this);
        
        // Apply saved language
        LanguageManager.getInstance(this).applyLanguage(this);
        
        // Force light mode always
        getDelegate().setLocalNightMode(androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO);
        
        setContentView(R.layout.activity_main);
        
        // Apply Mithila background
        findViewById(android.R.id.content).setBackgroundResource(R.drawable.mithila_background_gradient);
        
        initViews();
        setupToolbar();
        setupDrawer();
        setupBottomNavigation();
        
        // Load home fragment by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
            bottomNavigation.setSelectedItemId(R.id.nav_home);
        }
    }
    
    private void initViews() {
        drawerLayout = findViewById(R.id.drawer_layout);
        bottomNavigation = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.nav_view);
    }
    
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }
    
    private void setupDrawer() {
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        
        navigationView.setNavigationItemSelectedListener(this);
    }
    
    private void setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            
            if (item.getItemId() == R.id.nav_home) {
                if (homeFragment == null) {
                    homeFragment = new HomeFragment();
                }
                selectedFragment = homeFragment;
                toolbar.setTitle(getString(R.string.app_name));
            } else if (item.getItemId() == R.id.nav_news) {
                selectedFragment = new NewsFragment();
                toolbar.setTitle(getString(R.string.title_bihar_news));
            } else if (item.getItemId() == R.id.nav_districts) {
                selectedFragment = new DistrictsFragment();
                toolbar.setTitle(getString(R.string.title_districts));
            } else if (item.getItemId() == R.id.nav_schemes) {
                selectedFragment = new SchemesFragment();
                toolbar.setTitle(getString(R.string.title_govt_schemes));
            } else if (item.getItemId() == R.id.nav_explore) {
                selectedFragment = new ExploreFragment();
                toolbar.setTitle(getString(R.string.title_explore_bihar));
            }
            
            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
            return true;
        });
    }
    
    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.commit();
    }
    
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.nav_drawer_home) {
            loadFragment(new HomeFragment());
            bottomNavigation.setSelectedItemId(R.id.nav_home);
            toolbar.setTitle(getString(R.string.app_name));
        } else if (id == R.id.nav_drawer_map) {
            loadFragment(new FreeMapFragment());
            toolbar.setTitle("🗺️ बिहार का नक्शा");
        } else if (id == R.id.nav_drawer_about_bihar) {
            loadFragment(BiharInfoFragment.newInstance("about"));
            toolbar.setTitle("🏢 बिहार के बारे में");
        } else if (id == R.id.nav_drawer_history) {
            loadFragment(DynamicContentFragment.newInstance("history"));
            toolbar.setTitle("📜 बिहार का इतिहास");
        } else if (id == R.id.nav_drawer_politics) {
            loadFragment(new PoliticsFragment());
            toolbar.setTitle("🗳️ राजनीति व शासन");
        } else if (id == R.id.nav_drawer_administration) {
            loadFragment(new AdministrationFragment());
            toolbar.setTitle("🏢 प्रशासनिक व्यवस्था");
        } else if (id == R.id.nav_drawer_tourism) {
            loadFragment(BiharInfoFragment.newInstance("tourism"));
            toolbar.setTitle("🏞️ पर्यटन और यात्रा");
        } else if (id == R.id.nav_drawer_government) {
            loadFragment(BiharInfoFragment.newInstance("government"));
            toolbar.setTitle("🏢 बिहार सरकार");
        } else if (id == R.id.nav_drawer_education) {
            loadFragment(BiharInfoFragment.newInstance("education"));
            toolbar.setTitle("🎓 शिक्षा और विकास");
        } else if (id == R.id.nav_drawer_culture) {
            loadFragment(BiharInfoFragment.newInstance("culture"));
            toolbar.setTitle("🎭 बिहार की संस्कृति");
        } else if (id == R.id.nav_drawer_economy) {
            loadFragment(UniversalInfoFragment.newInstance("economy"));
            toolbar.setTitle("💰 आर्थिक विकास");
        } else if (id == R.id.nav_drawer_departments) {
            loadFragment(UniversalInfoFragment.newInstance("departments"));
            toolbar.setTitle("💼 सरकारी विभाग");
        } else if (id == R.id.nav_drawer_infrastructure) {
            loadFragment(UniversalInfoFragment.newInstance("infrastructure"));
            toolbar.setTitle("🏗️ अवसंरचना विकास");
        } else if (id == R.id.nav_drawer_demographics) {
            loadFragment(UniversalInfoFragment.newInstance("demographics"));
            toolbar.setTitle("👨👩👧👦 जनसंख्या आंकड़े");
        } else if (id == R.id.nav_drawer_technology) {
            loadFragment(UniversalInfoFragment.newInstance("technology"));
            toolbar.setTitle("🧑💻 तकनीक व नवाचार");
        } else if (id == R.id.nav_drawer_knowledge) {
            loadFragment(UniversalInfoFragment.newInstance("knowledge"));
            toolbar.setTitle("📖 ज्ञान केंद्र");
        } else if (id == R.id.nav_drawer_pride) {
            loadFragment(UniversalInfoFragment.newInstance("pride"));
            toolbar.setTitle("🧿 बिहार का गौरव");
        } else if (id == R.id.nav_drawer_global) {
            loadFragment(UniversalInfoFragment.newInstance("global"));
            toolbar.setTitle("🌐 वैश्विक संपर्क");
        } else if (id == R.id.nav_drawer_gallery) {
            loadFragment(UniversalInfoFragment.newInstance("gallery"));
            toolbar.setTitle("🧩 बिहार गैलरी");
        } else if (id == R.id.nav_drawer_statistics) {
            loadFragment(UniversalInfoFragment.newInstance("statistics"));
            toolbar.setTitle("📊 आंकड़े व सांख्यिकी");
        } else if (id == R.id.nav_drawer_geography) {
            loadFragment(UniversalInfoFragment.newInstance("geography"));
            toolbar.setTitle("🌍 भूगोल व पर्यावरण");
        } else if (id == R.id.nav_drawer_official_links) {
            loadFragment(BiharInfoFragment.newInstance("official"));
            toolbar.setTitle("🏛️ आधिकारिक लिंक");
        } else if (id == R.id.nav_drawer_about_us) {
            loadFragment(new AboutUsFragment());
            toolbar.setTitle("👥 हमारे बारे में");
        } else if (id == R.id.nav_drawer_contact) {
            loadFragment(new ContactFragment());
            toolbar.setTitle("📞 संपर्क करें");
        } else if (id == R.id.nav_drawer_admin) {
            startActivity(new Intent(this, AdminPanelActivity.class));
            return true;
        } else if (id == R.id.nav_drawer_language) {
            showLanguageDialog();
        } else if (id == R.id.nav_drawer_share) {
            shareApp();
        }
        
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
    
    private void shareApp() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text));
        startActivity(Intent.createChooser(shareIntent, "Share App"));
    }
    
    private void showLanguageDialog() {
        LanguageManager languageManager = LanguageManager.getInstance(this);
        String[] languages = {"हिंदी (Hindi)", "English"};
        int selectedIndex = languageManager.isHindi() ? 0 : 1;
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("भाषा चुनें / Choose Language");
        builder.setSingleChoiceItems(languages, selectedIndex, (dialog, which) -> {
            String selectedLanguage = which == 0 ? LanguageManager.LANGUAGE_HINDI : LanguageManager.LANGUAGE_ENGLISH;
            languageManager.setLanguage(selectedLanguage);
            languageManager.applyLanguage(this);
            
            dialog.dismiss();
            recreate(); // Restart activity to apply language changes
        });
        builder.setNegativeButton("रद्द करें / Cancel", null);
        builder.show();
    }
    
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else if (homeFragment != null && homeFragment.isVisible() && homeFragment.canGoBack()) {
            homeFragment.goBack();
        } else {
            super.onBackPressed();
        }
    }
}