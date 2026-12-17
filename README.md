# Navigation Showcase App – Android Application

## About the Project

This project was developed as part of **Mobile Application Development**. The goal is to create a comprehensive Android application demonstrating different navigation patterns, user interface components, and data management techniques.

The application organizes content into multiple categories, allowing users to navigate between category lists and individual item details. It demonstrates hierarchical navigation, navigation drawers, tab-based navigation, gesture-based navigation, and Master/Detail navigation.

The application is developed in **Java** using **Android Studio**, with the user interface defined in XML.

## Features

- Hierarchical navigation structure:
  - Main screen containing application information and category shortcuts.
  - Category screens displaying collections of items.
  - Detail screens displaying information about individual items.
- Navigation Drawer containing:
  - Home
  - Individual categories
  - Favorites
  - Settings
  - Share application
  - About application
- Tab-based navigation using `TabLayout`, `ViewPager2`, and `FragmentStateAdapter`.
- Horizontal swipe navigation between category tabs.
- RecyclerView-based content presentation:
  - Vertical list view.
  - Grid view.
  - Horizontal carousel containing featured items.
- Individual detail screens displaying item information.
- Context menus supporting:
  - Edit – Modify an existing item.
  - Share – Share item information with other applications.
  - Delete – Remove an item after confirmation.
  - Favorite – Add or remove an item from favorites.
  - Copy – Copy item information to the system clipboard.
- Options Menu providing:
  - Search functionality.
  - Adding new items.
  - Sorting and filtering.
  - Switching between list and grid layouts.
  - Settings and application information.
- Floating Action Button for adding new items.
- Item creation and editing forms with input validation.
- Favorites management.
- Search functionality based on item titles and descriptions.
- Sorting by title and additional attributes.
- Filtering by category and favorite status.
- Settings screen supporting configurable application preferences.
- Persistent data storage using a local database.
- Persistent application settings using `SharedPreferences` or `DataStore`.
- Toast and Snackbar notifications for user feedback.
- Back and Up navigation support.

## Technologies Used

- **Language:** Java
- **IDE:** Android Studio
- **UI Design:** XML
- **Platform:** Android
- **Navigation:** Navigation Drawer, `TabLayout`, `ViewPager2`, `Fragment`, `Intent`
- **UI Components:** `RecyclerView`, `CardView`, `CoordinatorLayout`, `AppBarLayout`, `Toolbar`, `FloatingActionButton`
- **Adapters:** `RecyclerView.Adapter`, `FragmentStateAdapter`
- **Layout Managers:** `LinearLayoutManager`, `GridLayoutManager`
- **Data Storage:** Room / SQLite / JSON
- **Settings Storage:** `SharedPreferences` / `DataStore`
- **Additional Components:** `AlertDialog`, `SearchView`, `ClipboardManager`, `MenuInflater`, `Toast`, `Snackbar`

## Application Structure

The application is organized into multiple activities, fragments, adapters, and XML resources.

The primary components include:

- `MainActivity.java` – Handles the main application screen, navigation drawer, options menu, category navigation, and general application navigation.
- `DetailActivity.java` – Displays detailed information about a selected item, including its title, subtitle, image, category, description, and additional attributes.
- `SettingsActivity.java` – Provides configurable application settings, such as theme, font size, default display mode, and sorting preferences.
- `AddEditActivity.java` – Provides forms for creating new items and editing existing ones. Handles input validation and saving changes.
- Category Fragments – Display the collections belonging to individual categories using `RecyclerView`.
- `FragmentStateAdapter` – Manages the fragments displayed by `ViewPager2`.
- `RecyclerView.Adapter` – Binds item data to individual list and grid entries.
- `Item` – Represents an individual content entry and contains its associated information.
- Database classes – Handle persistent storage, retrieval, modification, and deletion of application data.

The application also uses several XML resource files:

- `activity_main.xml` – Defines the main application layout, including the `DrawerLayout`, `CoordinatorLayout`, `AppBarLayout`, `Toolbar`, and content area.
- `activity_detail.xml` – Defines the layout for displaying individual item details.
- `activity_settings.xml` – Defines the settings screen.
- `activity_add_edit.xml` – Defines the form used for creating and editing items.
- `nav_header_main.xml` – Defines the header of the navigation drawer.
- `drawer_menu.xml` – Defines the navigation drawer menu options.
- `context_menu.xml` – Defines the context menu displayed when interacting with individual items.
- `options_menu.xml` – Defines the main application options menu.
- `strings.xml` – Contains application text resources, including titles, menu labels, button text, hints, and messages.
- `AndroidManifest.xml` – Registers application activities and defines their parent-child navigation relationships.

## How It Works

1. Launch the application to display `MainActivity`.
2. The main screen displays the application title, a short description, category shortcuts, and a horizontal carousel of featured items.
3. Select a category to display its collection of items.
4. Navigate between categories using the tabs or horizontal swipe gestures.
5. Switch between vertical list and grid layouts using the available menu option.
6. Select an item from a list, grid, or carousel to open `DetailActivity`.
7. The detail screen displays the selected item's information and provides additional interaction options.
8. Open the Navigation Drawer using the hamburger menu or by swiping from the left edge of the screen.
9. Navigate to different application sections, including Home, categories, Favorites, Settings, and About.
10. Use the Floating Action Button to open the item creation form.
11. Fill in the required information and save the new item.
12. Long-press an item to open its context menu and perform operations such as editing, sharing, deleting, favoriting, or copying its information.
13. Use the SearchView to search for items by title or description.
14. Apply sorting and filtering options to organize the displayed content.
15. Open Settings to modify application preferences.
16. Navigate backwards using the system Back gesture or button, or use the Up arrow in the application toolbar to return to the parent screen.

## Navigation and Data Management

The application implements several navigation patterns to demonstrate different approaches to navigating between screens.

**Hierarchical Navigation** organizes the application into parent and child screens. The main screen provides access to category collections, which in turn provide access to individual item details.

**Navigation Drawer** provides access to the main application sections. The drawer is implemented using `DrawerLayout` and `NavigationView`. Selecting an option displays the corresponding content and automatically closes the drawer.

**Lateral Navigation** is implemented using `TabLayout` and `ViewPager2`. Each tab corresponds to a category fragment, allowing users to switch between categories by tapping a tab or swiping horizontally. `TabLayoutMediator` connects the tabs to the ViewPager2 component.

**RecyclerView Navigation** allows users to browse content in vertical list, grid, and horizontal carousel layouts. Selecting an item opens its corresponding detail screen.

**Back and Up Navigation** provide two different ways of returning to previously visited screens. Back navigation follows the activity back stack, while Up navigation returns to the logically defined parent activity.

The application uses `Intent` objects to navigate between activities and transfer item identifiers. The receiving activity retrieves the corresponding data from the local database.

For persistent storage, the application uses a local database to store content items and their properties. This ensures that newly created, modified, deleted, and favorited items remain available after restarting the application.

Application preferences are stored separately using `SharedPreferences` or `DataStore`, allowing settings to persist between sessions.

## Installation and Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
   ```

2. Open **Android Studio**.
3. Select **Open** and choose the cloned project folder.
4. Wait for Gradle to finish syncing.
5. Start an Android emulator or connect an Android device.
6. Click **Run** to build and launch the application.

Replace `YOUR-USERNAME` and `YOUR-REPOSITORY` with your GitHub username and repository name.

## Learning Objectives

This assignment provides practical experience with:

- Implementing hierarchical navigation in Android applications.
- Creating and managing a Navigation Drawer.
- Using `DrawerLayout` and `NavigationView`.
- Implementing tab-based navigation using `TabLayout` and `ViewPager2`.
- Managing fragments using `FragmentStateAdapter`.
- Implementing horizontal swipe navigation.
- Displaying dynamic content using `RecyclerView`.
- Using `LinearLayoutManager` and `GridLayoutManager`.
- Implementing horizontal carousels.
- Creating detail screens and transferring data using `Intent`.
- Understanding the differences between Back and Up navigation.
- Managing the Android activity back stack.
- Implementing context menus and options menus.
- Creating and editing data through input forms.
- Validating user input.
- Displaying confirmation dialogs using `AlertDialog`.
- Sharing information using implicit intents.
- Interacting with the system clipboard using `ClipboardManager`.
- Implementing search, sorting, and filtering functionality.
- Managing favorites.
- Creating configurable application settings.
- Implementing persistent data storage using Room, SQLite, or JSON.
- Persisting application preferences using `SharedPreferences` or `DataStore`.
- Providing user feedback using Toast and Snackbar notifications.

The final application demonstrates a complete Android application structure with multiple navigation patterns, interactive content management, and persistent data storage.
