package com.example.guardiannews.data;
import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import com.example.guardiannews.models.Article;
import java.util.*;
/** SQLite data access for persistent favourites and the latest search results. */
public final class ArticleDAO extends SQLiteOpenHelper {
    /** Database table identifiers. */
    private static final String FAV="favourites", CACHE="search_cache";
    /** Opens or creates the local database. */
    public ArticleDAO(Context context){super(context,"guardian.db",null,1);}
    /** Initializes both article tables. */
    @Override public void onCreate(SQLiteDatabase db){for(String table:new String[]{FAV,CACHE}) db.execSQL("CREATE TABLE "+table+" (id TEXT PRIMARY KEY,title TEXT NOT NULL,section TEXT,url TEXT)");}
    /** Recreates tables if the schema changes in this initial version. */
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){db.execSQL("DROP TABLE IF EXISTS "+FAV);db.execSQL("DROP TABLE IF EXISTS "+CACHE);onCreate(db);}
    /** Converts an article into SQLite column values. */
    private ContentValues values(Article a){ContentValues v=new ContentValues();v.put("id",a.id);v.put("title",a.title);v.put("section",a.section);v.put("url",a.url);return v;}
    /** Returns all articles from the requested internal table. */
    private List<Article> read(String table){List<Article> out=new ArrayList<>();try(Cursor c=getReadableDatabase().query(table,null,null,null,null,null,"rowid ASC")){while(c.moveToNext())out.add(new Article(c.getString(0),c.getString(1),c.getString(2),c.getString(3)));}return out;}
    /** Reads favourites in saved order. */
    public List<Article> favourites(){return read(FAV);}
    /** Reads the most recent search results. */
    public List<Article> cached(){return read(CACHE);}
    /** Adds a favourite without creating duplicate entries. */
    public boolean save(Article a){return getWritableDatabase().insertWithOnConflict(FAV,null,values(a),SQLiteDatabase.CONFLICT_IGNORE)!=-1;}
    /** Removes the selected favourite. */
    public void delete(Article a){getWritableDatabase().delete(FAV,"id=?",new String[]{a.id});}
    /** Atomically replaces the cached results after a successful request. */
    public void replaceCache(List<Article> articles){SQLiteDatabase db=getWritableDatabase();db.beginTransaction();try{db.delete(CACHE,null,null);for(Article a:articles)db.insertWithOnConflict(CACHE,null,values(a),SQLiteDatabase.CONFLICT_REPLACE);db.setTransactionSuccessful();}finally{db.endTransaction();}}
}
