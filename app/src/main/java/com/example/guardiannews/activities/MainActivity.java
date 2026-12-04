package com.example.guardiannews.activities;
import android.os.Bundle;import android.widget.TextView;import com.example.guardiannews.R;
/** Welcome screen and summary of saved articles. */ public final class MainActivity extends BaseActivity {
    /** Dynamic summary label. */ private TextView count;
    /** Home title. */ protected int screenTitle(){return R.string.home;}
    /** Home help. */ protected int helpText(){return R.string.help_home;}
    /** Creates welcome content and navigation buttons. */ protected void buildScreen(Bundle state){content.addView(text(getString(R.string.welcome),30));content.addView(text(getString(R.string.welcome_desc),17));count=text("",20);content.addView(count);button(R.string.search,()->navigate(SearchActivity.class));button(R.string.favourites,()->navigate(FavouritesActivity.class));button(R.string.settings,()->navigate(SettingsActivity.class));}
    /** Refreshes the article summary when returning from another activity. */ @Override protected void onResume(){super.onResume();if(count!=null)count.setText(getString(R.string.saved_count,manager.count()));}
}
