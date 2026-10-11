package com.transsion.search.widget;

import com.transsion.search.bean.SearchSuggestEntity;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: source */
public class BoundaryLinkedHashMap extends LinkedHashMap<String, SearchSuggestEntity> {
    private static final int MAX_SIZE = 30;

    /* access modifiers changed from: protected */
    public boolean removeEldestEntry(Map.Entry<String, SearchSuggestEntity> entry) {
        if (size() > 30) {
            return true;
        }
        return false;
    }
}
