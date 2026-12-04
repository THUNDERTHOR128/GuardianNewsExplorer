package com.example.guardiannews.activities;
import android.view.View;import android.widget.*;import com.example.guardiannews.adapters.ArticleAdapter;import com.example.guardiannews.fragments.ArticleDetailsFragment;import com.example.guardiannews.models.Article;import java.util.List;
/** Shared list and fragment behaviour for article-based activities. */ public abstract class ArticleListActivity extends BaseActivity implements ArticleDetailsFragment.Host {
    /** List widget, empty-state label, and details container. */ protected ListView list; protected TextView empty; protected FrameLayout details;
    /** Stable fragment container ID. */ private static final int DETAIL_ID=0x00ab1234;
    /** Creates a ListView and a separate fragment details panel. */ protected void setupList(int emptyMessage){empty=text(getString(emptyMessage),16);content.addView(empty);list=new ListView(this);content.addView(list,new LinearLayout.LayoutParams(-1,0,1));details=new FrameLayout(this);details.setId(DETAIL_ID);content.addView(details,new LinearLayout.LayoutParams(-1,0,1));details.setVisibility(View.GONE);list.setOnItemClickListener((parent,view,pos,id)->showDetails((Article)parent.getItemAtPosition(pos)));}
    /** Binds the current articles to the ListView. */ protected void render(List<Article> articles){list.setAdapter(new ArticleAdapter(this,articles));empty.setVisibility(articles.isEmpty()?View.VISIBLE:View.GONE);}
    /** Displays the selected article using a fragment. */ protected void showDetails(Article a){details.setVisibility(View.VISIBLE);getSupportFragmentManager().beginTransaction().replace(DETAIL_ID,ArticleDetailsFragment.create(a,isFavourites())).commit();}
    /** Closes the details area. */ public void hideDetails(){androidx.fragment.app.Fragment f=getSupportFragmentManager().findFragmentById(DETAIL_ID);if(f!=null)getSupportFragmentManager().beginTransaction().remove(f).commit();details.setVisibility(View.GONE);}
    /** Identifies the list type. */ protected abstract boolean isFavourites();
}
