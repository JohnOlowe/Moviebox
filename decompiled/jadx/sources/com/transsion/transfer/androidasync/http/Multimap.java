package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.text.TextUtils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: source */
public class Multimap extends LinkedHashMap<String, List<String>> implements Iterable<w> {
    public static final c QUERY_DECODER = new a();
    public static final c URL_DECODER = new b();

    /* compiled from: source */
    class a implements c {
        a() {
        }

        public String decode(String str) {
            return Uri.decode(str);
        }
    }

    /* compiled from: source */
    class b implements c {
        b() {
        }

        public String decode(String str) {
            return URLDecoder.decode(str);
        }
    }

    /* compiled from: source */
    public interface c {
        String decode(String str);
    }

    public Multimap() {
    }

    public static Multimap parse(String str, String str2, boolean z10, c cVar) {
        return parse(str, str2, UrlUtils.EQUAL_MARK, z10, cVar);
    }

    public static Multimap parseCommaDelimited(String str) {
        return parse(str, ",", true, (c) null);
    }

    public static Multimap parseQuery(String str) {
        return parse(str, UrlUtils.AND_MARK, false, QUERY_DECODER);
    }

    public static Multimap parseSemicolonDelimited(String str) {
        return parse(str, ";", true, (c) null);
    }

    public static Multimap parseUrlEncoded(String str) {
        return parse(str, UrlUtils.AND_MARK, false, URL_DECODER);
    }

    public void add(String str, String str2) {
        ensure(str).add(str2);
    }

    public List<String> ensure(String str) {
        List<String> list = (List) get(str);
        if (list != null) {
            return list;
        }
        List<String> newList = newList();
        put(str, newList);
        return newList;
    }

    public String getAllString(String str, String str2) {
        List<String> list = (List) get(str);
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (String str3 : list) {
            if (!z10) {
                sb2.append(str2);
            }
            sb2.append(str3);
            z10 = false;
        }
        return sb2.toString();
    }

    public String getString(String str) {
        List list = (List) get(str);
        if (list == null || list.size() == 0) {
            return null;
        }
        return (String) list.get(0);
    }

    public Iterator<w> iterator() {
        ArrayList arrayList = new ArrayList();
        for (String str : keySet()) {
            for (String uVar : (List) get(str)) {
                arrayList.add(new u(str, uVar));
            }
        }
        return arrayList.iterator();
    }

    /* access modifiers changed from: protected */
    public List<String> newList() {
        return new ArrayList();
    }

    public void put(String str, String str2) {
        List<String> newList = newList();
        newList.add(str2);
        put(str, newList);
    }

    public Map<String, String> toSingleMap() {
        HashMap hashMap = new HashMap();
        for (String str : keySet()) {
            hashMap.put(str, getString(str));
        }
        return hashMap;
    }

    public Multimap(List<w> list) {
        for (w next : list) {
            add(next.getName(), next.getValue());
        }
    }

    public static Multimap parse(String str, String str2, String str3, boolean z10, c cVar) {
        Multimap multimap = new Multimap();
        if (str == null) {
            return multimap;
        }
        for (String split : str.split(str2)) {
            String[] split2 = split.split(str3, 2);
            String trim = split2[0].trim();
            if (!TextUtils.isEmpty(trim)) {
                String str4 = split2.length > 1 ? split2[1] : null;
                if (str4 != null && z10 && str4.endsWith("\"") && str4.startsWith("\"")) {
                    str4 = str4.substring(1, str4.length() - 1);
                }
                if (!(str4 == null || cVar == null)) {
                    trim = cVar.decode(trim);
                    str4 = cVar.decode(str4);
                }
                multimap.add(trim, str4);
            }
        }
        return multimap;
    }

    public Multimap(Multimap multimap) {
        putAll(multimap);
    }
}
