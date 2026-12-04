package com.example.guardiannews.activities;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.guardiannews.R;
import com.example.guardiannews.business.ArticleManager;

import java.util.Locale;

/**
 * Base activity providing shared navigation, toolbar,
 * language preferences and help functionality.
 *
 * @author Wail Afilal
 * @version 1.0
 */
public abstract class BaseActivity extends AppCompatActivity {

    /** Application preferences file. */
    protected static final String PREFS = "guardian_prefs";

    /** Shared article business manager. */
    protected ArticleManager manager;

    /** Main activity content layout. */
    protected LinearLayout content;

    /** Application navigation drawer. */
    protected DrawerLayout drawer;

    /** Primary application colour. */
    private static final int PRIMARY_COLOR = 0xff142d50;

    /** Main background colour. */
    private static final int BACKGROUND_COLOR = 0xffffffff;

    /**
     * Applies the selected application language.
     *
     * @param base application context
     */
    @Override
    protected void attachBaseContext(Context base) {

        String lang = base.getSharedPreferences(
                PREFS, MODE_PRIVATE
        ).getString("language", "en");

        Configuration config = new Configuration(
                base.getResources().getConfiguration()
        );

        config.setLocale(
                lang.equals("fr")
                        ? Locale.CANADA_FRENCH
                        : Locale.ENGLISH
        );

        super.attachBaseContext(
                base.createConfigurationContext(config)
        );
    }

    /**
     * Creates the application interface, toolbar,
     * navigation drawer and help menu.
     *
     * @param state saved activity state
     */
    @Override
    protected void onCreate(Bundle state) {

        super.onCreate(state);

        manager = new ArticleManager(this);

        WindowCompat.setDecorFitsSystemWindows(
                getWindow(), false
        );

        // Root container
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(PRIMARY_COLOR);

        // Navigation drawer
        drawer = new DrawerLayout(this);
        drawer.setBackgroundColor(BACKGROUND_COLOR);
        drawer.setFitsSystemWindows(false);

        root.addView(
                drawer,
                new FrameLayout.LayoutParams(-1, -1)
        );

        // Main vertical layout
        LinearLayout main = new LinearLayout(this);

        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(BACKGROUND_COLOR);

        drawer.addView(
                main,
                new DrawerLayout.LayoutParams(-1, -1)
        );

        // Application toolbar
        Toolbar toolbar = new Toolbar(this);

        toolbar.setBackgroundColor(PRIMARY_COLOR);
        toolbar.setTitleTextColor(0xffffffff);
        toolbar.setSubtitleTextColor(0xffffffff);
        toolbar.setMinimumHeight(dp(60));

        toolbar.setTitle(
                getString(
                        R.string.version,
                        getString(screenTitle())
                )
        );

        main.addView(
                toolbar,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(60)
                )
        );

        // Main content area
        content = new LinearLayout(this);

        content.setOrientation(LinearLayout.VERTICAL);
        content.setBackgroundColor(BACKGROUND_COLOR);

        content.setPadding(
                dp(16),
                dp(12),
                dp(16),
                dp(12)
        );

        main.addView(
                content,
                new LinearLayout.LayoutParams(
                        -1,
                        0,
                        1
                )
        );

        // Navigation drawer panel
        LinearLayout panel = new LinearLayout(this);

        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setBackgroundColor(0xfff1f5f9);

        panel.setPadding(
                dp(16),
                dp(24),
                dp(16),
                dp(16)
        );

        DrawerLayout.LayoutParams drawerParams =
                new DrawerLayout.LayoutParams(
                        dp(280),
                        -1,
                        Gravity.START
                );

        drawer.addView(panel, drawerParams);

        // Navigation drawer heading
        TextView heading = new TextView(this);

        heading.setText(R.string.app_name);
        heading.setTextSize(22);
        heading.setTextColor(PRIMARY_COLOR);

        heading.setPadding(
                0,
                0,
                0,
                dp(20)
        );

        panel.addView(heading);

        // Application activities
        Class<?>[] targets = {
                MainActivity.class,
                SearchActivity.class,
                FavouritesActivity.class,
                SettingsActivity.class
        };

        // Navigation labels
        int[] names = {
                R.string.home,
                R.string.search,
                R.string.favourites,
                R.string.settings
        };

        // Navigation icons
        int[] icons = {
                android.R.drawable.ic_menu_view,
                android.R.drawable.ic_menu_search,
                android.R.drawable.btn_star_big_on,
                android.R.drawable.ic_menu_preferences
        };

        // Create navigation drawer buttons
        for (int i = 0; i < targets.length; i++) {

            final Class<?> target = targets[i];

            Button navigationButton = new Button(this);

            navigationButton.setText(names[i]);
            navigationButton.setTextColor(PRIMARY_COLOR);
            navigationButton.setAllCaps(false);

            navigationButton.setCompoundDrawablesWithIntrinsicBounds(
                    icons[i],
                    0,
                    0,
                    0
            );

            navigationButton.setCompoundDrawablePadding(
                    dp(12)
            );

            LinearLayout.LayoutParams buttonParams =
                    new LinearLayout.LayoutParams(
                            -1,
                            dp(55)
                    );

            buttonParams.setMargins(
                    0,
                    dp(4),
                    0,
                    dp(4)
            );

            panel.addView(
                    navigationButton,
                    buttonParams
            );

            navigationButton.setOnClickListener(v -> {

                drawer.closeDrawers();

                navigate(target);
            });
        }

        // Install the complete application interface
        setContentView(root);

        // Handle status bar, navigation bar and camera cutout.
        // Apply insets only to the root container.
        ViewCompat.setOnApplyWindowInsetsListener(
                root,
                (view, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                                    |
                                    WindowInsetsCompat.Type.displayCutout()
                    );

                    view.setPadding(
                            bars.left,
                            bars.top,
                            bars.right,
                            bars.bottom
                    );

                    return WindowInsetsCompat.CONSUMED;
                }
        );

        ViewCompat.requestApplyInsets(root);

        // Keep Android system bar icons visible
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(
                        getWindow(),
                        root
                );

        controller.setAppearanceLightStatusBars(false);
        controller.setAppearanceLightNavigationBars(false);

        // Navigation drawer toggle
        ActionBarDrawerToggle toggle =
                new ActionBarDrawerToggle(
                        this,
                        drawer,
                        toolbar,
                        R.string.drawer_open,
                        R.string.drawer_close
                );

        drawer.addDrawerListener(toggle);

        toggle.getDrawerArrowDrawable().setColor(
                0xffffffff
        );

        toggle.syncState();

        // Toolbar navigation icons
        for (int i = 0; i < targets.length; i++) {

            final Class<?> target = targets[i];

            if (target == getClass()) {
                continue;
            }

            MenuItem menuItem = toolbar.getMenu().add(
                    0,
                    100 + i,
                    i,
                    names[i]
            );

            menuItem.setIcon(icons[i]);

            if (menuItem.getIcon() != null) {
                menuItem.getIcon().mutate().setTint(
                        0xffffffff
                );
            }

            menuItem.setShowAsAction(
                    MenuItem.SHOW_AS_ACTION_IF_ROOM
            );

            menuItem.setOnMenuItemClickListener(item -> {

                navigate(target);

                return true;
            });
        }

        // Help menu available on every activity
        MenuItem helpItem =
                toolbar.getMenu().add(R.string.help);

        helpItem.setIcon(
                android.R.drawable.ic_menu_help
        );

        if (helpItem.getIcon() != null) {
            helpItem.getIcon().mutate().setTint(
                    0xffffffff
            );
        }

        helpItem.setShowAsAction(
                MenuItem.SHOW_AS_ACTION_ALWAYS
        );

        helpItem.setOnMenuItemClickListener(item -> {

            new AlertDialog.Builder(this)
                    .setTitle(R.string.help)
                    .setMessage(helpText())
                    .setPositiveButton(
                            R.string.close,
                            null
                    )
                    .show();

            return true;
        });

        // Build the individual activity interface
        buildScreen(state);
    }

    /**
     * Returns the current activity title.
     *
     * @return title string resource
     */
    protected abstract int screenTitle();

    /**
     * Returns help instructions for the current activity.
     *
     * @return help string resource
     */
    protected abstract int helpText();

    /**
     * Builds the activity-specific interface.
     *
     * @param state saved activity state
     */
    protected abstract void buildScreen(Bundle state);

    /**
     * Converts density-independent pixels into pixels.
     *
     * @param value density-independent pixel value
     * @return converted pixel value
     */
    protected int dp(int value) {

        return Math.round(
                value *
                        getResources()
                                .getDisplayMetrics()
                                .density
        );
    }

    /**
     * Navigates to another application activity.
     *
     * @param target destination activity
     */
    protected void navigate(Class<?> target) {

        if (getClass() != target) {

            Intent intent = new Intent(
                    this,
                    target
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);
        }
    }

    /**
     * Creates a reusable text view.
     *
     * @param value displayed text
     * @param size text size
     * @return configured TextView
     */
    protected TextView text(
            String value,
            int size
    ) {

        TextView textView = new TextView(this);

        textView.setText(value);
        textView.setTextSize(size);
        textView.setTextColor(0xff374151);

        textView.setPadding(
                0,
                dp(6),
                0,
                dp(6)
        );

        return textView;
    }

    /**
     * Creates a reusable application button.
     *
     * @param title button text resource
     * @param callback action executed when clicked
     * @return configured Button
     */
    protected Button button(
            int title,
            Runnable callback
    ) {

        Button button = new Button(this);

        button.setText(title);
        button.setTextColor(0xffffffff);
        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        PRIMARY_COLOR
                )
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1,
                        dp(52)
                );

        params.setMargins(
                0,
                dp(4),
                0,
                dp(4)
        );

        content.addView(button, params);

        button.setOnClickListener(
                v -> callback.run()
        );

        return button;
    }

    /**
     * Releases database and application resources.
     */
    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (manager != null) {

            manager.close();
        }
    }
}
