/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import com.transsion.transfer.androidasync.http.Multimap$a;
import com.transsion.transfer.androidasync.http.Multimap$b;
import com.transsion.transfer.androidasync.http.Multimap$c;
import com.transsion.transfer.androidasync.http.u;
import com.transsion.transfer.androidasync.http.w;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Multimap
extends LinkedHashMap
implements Iterable {
    public static final Multimap$c QUERY_DECODER;
    public static final Multimap$c URL_DECODER;

    static {
        Multimap$c multimap$c = new Multimap$a();
        QUERY_DECODER = multimap$c;
        multimap$c = new Multimap$b();
        URL_DECODER = multimap$c;
    }

    public Multimap() {
    }

    public Multimap(Multimap multimap) {
        ((AbstractMap)this).putAll(multimap);
    }

    public Multimap(List object) {
        boolean bl;
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object object2 = (w)object.next();
            String string2 = object2.getName();
            object2 = object2.getValue();
            this.add(string2, (String)object2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public static Multimap parse(String stringArray, String string2, String string3, boolean bl, Multimap$c multimap$c) {
        Multimap multimap = new Multimap();
        if (stringArray == null) {
            return multimap;
        }
        for (String string4 : stringArray.split(string2)) {
            void var8_17;
            void var8_15;
            String string5;
            boolean bl2;
            void var8_13;
            int n8 = 2;
            String[] stringArray2 = string4.split(string3, n8);
            String string6 = stringArray2[0].trim();
            int n9 = TextUtils.isEmpty(string6);
            if (n9 != 0) continue;
            n9 = stringArray2.length;
            int n10 = 1;
            if (n9 > n10) {
                String string7 = stringArray2[n10];
            } else {
                Object var8_12 = null;
            }
            if (var8_13 != null && bl && (bl2 = var8_13.endsWith(string5 = "\"")) && (n9 = (int)(var8_13.startsWith(string5) ? 1 : 0)) != 0) {
                n9 = var8_13.length() - n10;
                String string8 = var8_13.substring(n10, n9);
            }
            if (var8_15 != null && multimap$c != null) {
                string6 = multimap$c.decode(string6);
                String string9 = multimap$c.decode((String)var8_15);
            }
            multimap.add(string6, (String)var8_17);
        }
        return multimap;
    }

    public static Multimap parse(String string2, String string3, boolean bl, Multimap$c multimap$c) {
        return Multimap.parse(string2, string3, "=", bl, multimap$c);
    }

    public static Multimap parseCommaDelimited(String string2) {
        return Multimap.parse(string2, ",", true, null);
    }

    public static Multimap parseQuery(String string2) {
        Multimap$c multimap$c = QUERY_DECODER;
        return Multimap.parse(string2, "&", false, multimap$c);
    }

    public static Multimap parseSemicolonDelimited(String string2) {
        return Multimap.parse(string2, ";", true, null);
    }

    public static Multimap parseUrlEncoded(String string2) {
        Multimap$c multimap$c = URL_DECODER;
        return Multimap.parse(string2, "&", false, multimap$c);
    }

    public void add(String string2, String string3) {
        this.ensure(string2).add(string3);
    }

    public List ensure(String string2) {
        List list2 = (List)((AbstractMap)this).get(string2);
        if (list2 == null) {
            list2 = this.newList();
            ((AbstractMap)this).put(string2, list2);
        }
        return list2;
    }

    public String getAllString(String iterator, String string2) {
        int n8;
        if ((iterator = (List)((AbstractMap)this).get(iterator)) != null && (n8 = iterator.size()) != 0) {
            boolean bl;
            StringBuilder stringBuilder = new StringBuilder();
            iterator = iterator.iterator();
            boolean bl2 = true;
            while (bl = iterator.hasNext()) {
                String string3 = (String)iterator.next();
                if (!bl2) {
                    stringBuilder.append(string2);
                }
                stringBuilder.append(string3);
                bl2 = false;
            }
            return stringBuilder.toString();
        }
        return null;
    }

    public String getString(String object) {
        int n8;
        if ((object = (List)((AbstractMap)this).get(object)) != null && (n8 = object.size()) != 0) {
            return (String)object.get(0);
        }
        return null;
    }

    public Iterator iterator() {
        boolean bl;
        ArrayList<u> arrayList = new ArrayList<u>();
        Iterator iterator = ((AbstractMap)this).keySet().iterator();
        while (bl = iterator.hasNext()) {
            boolean bl2;
            String string2 = (String)iterator.next();
            Iterator iterator2 = ((List)((AbstractMap)this).get(string2)).iterator();
            while (bl2 = iterator2.hasNext()) {
                String string3 = (String)iterator2.next();
                u u8 = new u(string2, string3);
                arrayList.add(u8);
            }
        }
        return arrayList.iterator();
    }

    protected List newList() {
        ArrayList arrayList = new ArrayList();
        return arrayList;
    }

    public void put(String string2, String string3) {
        List list2 = this.newList();
        list2.add(string3);
        ((AbstractMap)this).put(string2, list2);
    }

    public Map toSingleMap() {
        boolean bl;
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Iterator iterator = ((AbstractMap)this).keySet().iterator();
        while (bl = iterator.hasNext()) {
            String string2 = (String)iterator.next();
            String string3 = this.getString(string2);
            hashMap.put(string2, string3);
        }
        return hashMap;
    }
}

