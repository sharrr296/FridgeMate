# FridgeMate Android Project

Package: `salsabila.talitha.fridgemate`

## Included
- Home, Scan, Chat (recipe suggestions after a scan), Saved (empty until recipes can be saved) and Recipe Detail screens.
- Three-item flat bottom navigation (Home, Scan, Saved) in `BottomNavigation.kt`; the active item is driven by the selected state.
- Drawable resources required by the layouts, plus a new launcher icon (adaptive vector and legacy webp).
- ScanActivity registration in AndroidManifest.xml.
- RecyclerView version catalog entry and cleaned Gradle dependencies.
- Java 17 compile options.

## Design
- Palette in `values/colors.xml`: enamel (background), ink (text, primary buttons), sticker yellow (scan panel, match badge), chili red (active nav marker, detection box), leaf green.
- Fonts bundled in `res/font/`: Bricolage Grotesque Bold (headings) and Plus Jakarta Sans (body). Both are licensed under the SIL Open Font License.
- The theme is light-only. `SystemBars.kt` handles edge-to-edge insets, which targetSdk 36 requires.
- `RecipeAssistant.kt` holds the Gemini system prompt (cooking topics only) and `FakeRecipeAssistant`, which stands in until the API is connected. Sample recipes and the 16 trained classes live in `RecipeData.kt`.

## Implementation status
This package contains the current Android UI and navigation foundation. CameraX capture, YOLOv11 inference, and Gemini AI recipe generation are not yet integrated.

The uploaded `best.pt` checkpoint is not copied into Android assets because it is a PyTorch checkpoint and is not directly loadable by the current Android implementation. Export and validate a mobile-compatible model before adding it to the app.

## Setup
1. Open the `FridgeMate` folder in Android Studio.
2. Allow Android Studio to create `local.properties` for the Android SDK installed on your computer.
3. Sync Gradle.
4. Select Build > Rebuild Project.

Do not commit `local.properties`, `.gradle`, `.idea`, or build output directories.
