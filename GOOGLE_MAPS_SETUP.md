# Google Maps API Setup for Bihar Map

## Steps to Enable 3D Interactive Bihar Map:

### 1. Get Google Maps API Key
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing project
3. Enable the following APIs:
   - Maps SDK for Android
   - Places API (optional for enhanced features)
4. Create credentials → API Key
5. Restrict the API key to Android apps
6. Add your app's package name: `codevora.biharvrittant.bihar`
7. Add your SHA-1 fingerprint

### 2. Add API Key to App
1. Open `app/src/main/AndroidManifest.xml`
2. Replace `YOUR_GOOGLE_MAPS_API_KEY_HERE` with your actual API key

### 3. Get SHA-1 Fingerprint
Run this command in your project directory:
```bash
./gradlew signingReport
```

### 4. Features Included:
- ✅ 3D Interactive Bihar Map
- ✅ All 38 Districts with boundaries
- ✅ Clickable districts with details
- ✅ Search functionality (Hindi/English)
- ✅ Zoom and tilt controls
- ✅ District information cards
- ✅ Modern Material Design UI
- ✅ Satellite/Normal view toggle
- ✅ Reset view functionality

### 5. Navigation:
- Open side navigation menu
- Click on "बिहार मैप" (Bihar Map)
- Enjoy the fully functional 3D map!

### 6. Map Controls:
- **Search**: Type district name in Hindi or English
- **3D/2D Toggle**: Switch between satellite and normal view
- **Reset**: Return to full Bihar view
- **Click Districts**: Tap any district for details
- **Zoom**: Pinch to zoom in/out
- **Tilt**: Two-finger drag to tilt for 3D effect

### Note:
The map includes comprehensive data for all Bihar districts with population, area, headquarters, and famous attractions in both Hindi and English.