# FindIt - Lost and Found App

A modern Android app built with Jetpack Compose that helps people report and find lost items in their community.

## 📱 Screenshots

| Browse | Create Listing | Listing Details |
|--------|----------------|-----------------|
| ![Browse](screenshots/browse.png) | ![Create](screenshots/create_listing.png) | ![Details](screenshots/listing_details.png) |

| Profile | Edit Listing |
|---------|--------------|
| ![Profile](screenshots/profile.png) | ![Edit](screenshots/edit_listing.png) |

## ✨ Features

### 🔍 Browse Listings
- View all lost and found items in your area
- Search by keywords
- Filter by type (Lost/Found), city, and category

### ➕ Create Listings
- Post lost or found items
- Add detailed descriptions
- Select categories (Electronics, Documents, Pets, etc.)
- Specify location (city and area)
- Add contact information

### 👤 Profile
- View your posted listings
- Edit your listings
- Update status (Active, Resolved, Closed)
- Delete listings

### 🎨 Modern UI
- Material 3 Design
- Clean and intuitive interface
- Responsive layouts
- Custom color scheme

## 🛠️ Tech Stack

### Architecture
- **MVVM Pattern** - Clean architecture with separation of concerns
- **Component-based UI** - Reusable widgets for consistency
- **State Management** - ViewModel + StateFlow

### Technologies
- **Jetpack Compose** - Modern declarative UI
- **Kotlin** - 100% Kotlin codebase
- **Firebase Firestore** - Real-time database
- **Firebase Auth** - Anonymous authentication
- **Material 3** - Latest Material Design
- **Navigation Compose** - Type-safe navigation
- **Coil** - Image loading
- **Coroutines** - Async operations

## 📂 Project Structure

```
app/
├── core/
│   ├── auth/           # Authentication logic
│   ├── navigation/     # App navigation setup
│   └── theme/          # App theming (colors, typography)
│
├── features/
│   ├── add_listing/
│   │   ├── logic/      # State + ViewModel
│   │   ├── ui/         # AddListingScreen
│   │   └── widgets/    # Reusable components
│   │
│   ├── browse/
│   │   ├── data/       # Repository
│   │   ├── domain/     # Models (Listing, Categories, etc.)
│   │   ├── logic/      # State + ViewModel
│   │   ├── ui/         # BrowseScreen
│   │   └── widgets/    # Reusable components
│   │
│   ├── listing_details/
│   │   ├── logic/      # State + ViewModel
│   │   ├── ui/         # Details + Edit screens
│   │   └── widgets/    # Reusable components
│   │
│   ├── profile/
│   │   ├── logic/      # State + ViewModel
│   │   ├── ui/         # ProfileScreen
│   │   └── widgets/    # Reusable components
│   │
│   └── bottomnav/
│       └── ui/         # Bottom navigation
```