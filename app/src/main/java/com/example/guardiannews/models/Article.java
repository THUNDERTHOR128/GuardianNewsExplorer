package com.example.guardiannews.models;
import java.io.Serializable;
/** Immutable article returned by the Guardian service. */
public final class Article implements Serializable {
    /** Stable identifier, title, section and external link. */
    public final String id, title, section, url;
    /** Creates an article from API or local database fields. */
    public Article(String id,String title,String section,String url){this.id=id;this.title=title;this.section=section;this.url=url;}
}
