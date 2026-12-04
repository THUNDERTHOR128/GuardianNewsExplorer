package com.example.guardiannews.business;
import android.content.Context;
import com.example.guardiannews.data.ArticleDAO;
import com.example.guardiannews.models.Article;
import java.util.List;
/** Business layer coordinating article persistence and summary operations. */
public final class ArticleManager {
    /** Data access dependency. */ private final ArticleDAO dao;
    /** Constructs an article manager. */ public ArticleManager(Context c){dao=new ArticleDAO(c);}
    /** Returns saved articles. */ public List<Article> favourites(){return dao.favourites();}
    /** Returns cached results. */ public List<Article> cached(){return dao.cached();}
    /** Adds an article. */ public boolean save(Article a){return dao.save(a);}
    /** Removes an article. */ public void delete(Article a){dao.delete(a);}
    /** Stores search results. */ public void cache(List<Article> a){dao.replaceCache(a);}
    /** Counts saved articles. */ public int count(){return favourites().size();}
    /** Releases SQLite resources. */ public void close(){dao.close();}
}
