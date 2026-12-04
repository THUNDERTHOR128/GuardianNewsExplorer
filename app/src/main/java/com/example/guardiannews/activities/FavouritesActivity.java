package com.example.guardiannews.activities;
import android.os.Bundle;import com.example.guardiannews.R;import com.example.guardiannews.models.Article;import com.google.android.material.snackbar.Snackbar;
/** Persistent favourites with deletion and undo. */ public final class FavouritesActivity extends ArticleListActivity {
    /** Favourites title. */ protected int screenTitle(){return R.string.favourites;}
    /** Favourites help. */ protected int helpText(){return R.string.help_favourites;}
    /** Identifies favourites list. */ protected boolean isFavourites(){return true;}
    /** Creates the saved article list. */ protected void buildScreen(Bundle state){setupList(R.string.no_favourites);render(manager.favourites());}
    /** Refreshes saved articles on return. */ @Override protected void onResume(){super.onResume();if(list!=null)render(manager.favourites());}
    /** Deletes a favourite and provides a reversible Snackbar action. */ public void articleAction(Article a){manager.delete(a);hideDetails();render(manager.favourites());Snackbar.make(content,R.string.deleted,Snackbar.LENGTH_LONG).setAction(R.string.undo,v->{manager.save(a);render(manager.favourites());}).show();}
}
