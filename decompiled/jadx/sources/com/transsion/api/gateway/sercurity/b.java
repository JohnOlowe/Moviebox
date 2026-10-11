package com.transsion.api.gateway.sercurity;

import java.util.Comparator;
import java.util.Map;

/* compiled from: source */
public class b implements Comparator<Map.Entry<String, String>> {
    public b(c cVar) {
    }

    public int compare(Object obj, Object obj2) {
        return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
    }
}
