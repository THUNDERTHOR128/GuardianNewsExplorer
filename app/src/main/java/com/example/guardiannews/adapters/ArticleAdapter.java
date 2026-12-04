package com.example.guardiannews.adapters;
import android.content.Context;import android.view.*;import android.widget.*;import com.example.guardiannews.models.Article;import java.util.List;
/** ListView adapter rendering the article title and section. */
public final class ArticleAdapter extends ArrayAdapter<Article>{
    /** Initializes the adapter. */ public ArticleAdapter(Context c,List<Article> articles){super(c,com.example.guardiannews.R.layout.article_row,articles);}
    /** Binds a reusable two-line list item. */ @Override public View getView(int position,View convertView,ViewGroup parent){View row=convertView==null?LayoutInflater.from(getContext()).inflate(com.example.guardiannews.R.layout.article_row,parent,false):convertView;Article a=getItem(position);((TextView)row.findViewById(android.R.id.text1)).setText(a.title);((TextView)row.findViewById(android.R.id.text2)).setText(a.section);return row;}
}
