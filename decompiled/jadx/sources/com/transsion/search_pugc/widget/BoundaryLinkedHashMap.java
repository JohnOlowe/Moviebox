package com.transsion.search_pugc.widget;

import com.transsion.search_pugc.bean.UGCSearchSuggestData;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: source */
public class BoundaryLinkedHashMap extends LinkedHashMap<String, UGCSearchSuggestData> {
    private static final int MAX_SIZE = 30;

    /* access modifiers changed from: protected */
    public boolean removeEldestEntry(Map.Entry<String, UGCSearchSuggestData> entry) {
        if (size() > 30) {
            return true;
        }
        return false;
    }
}
