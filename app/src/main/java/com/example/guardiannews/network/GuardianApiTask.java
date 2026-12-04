package com.example.guardiannews.network;
import android.os.AsyncTask;
import android.net.Uri;
import com.example.guardiannews.models.Article;
import java.net.*;import java.io.*;import java.util.*;import org.json.*;
/** Performs Guardian HTTPS retrieval off the UI thread using the required AsyncTask. */
@SuppressWarnings("deprecation") public final class GuardianApiTask extends AsyncTask<String,Void,List<Article>> {
    /** Callback receiving null on request failure. */ public interface Callback { /** Receives parsed results. */ void done(List<Article> articles); }
    /** Result consumer. */ private final Callback callback;
    /** Creates a network task. */ public GuardianApiTask(Callback callback){this.callback=callback;}
    /** Downloads and parses Guardian JSON using keyword and key. */
    @Override protected List<Article> doInBackground(String... args){HttpURLConnection connection=null;try{
        String url=Uri.parse("https://content.guardianapis.com/search").buildUpon().appendQueryParameter("q",args[0]).appendQueryParameter("api-key",args[1]).appendQueryParameter("page-size","25").build().toString();
        connection=(HttpURLConnection)new URL(url).openConnection();connection.setConnectTimeout(15000);connection.setReadTimeout(15000);if(connection.getResponseCode()!=200)return null;
        StringBuilder text=new StringBuilder();try(BufferedReader reader=new BufferedReader(new InputStreamReader(connection.getInputStream(),"UTF-8"))){String line;while((line=reader.readLine())!=null)text.append(line);}
        JSONArray arr=new JSONObject(text.toString()).getJSONObject("response").getJSONArray("results");List<Article> result=new ArrayList<>();for(int i=0;i<arr.length();i++){JSONObject item=arr.getJSONObject(i);result.add(new Article(item.getString("id"),item.getString("webTitle"),item.optString("sectionName"),item.getString("webUrl")));}return result;
    }catch(Exception e){return null;}finally{if(connection!=null)connection.disconnect();}}
    /** Delivers results on the UI thread. */ @Override protected void onPostExecute(List<Article> articles){callback.done(articles);}
}
