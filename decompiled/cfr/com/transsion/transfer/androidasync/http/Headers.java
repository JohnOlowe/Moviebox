/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.Headers$1;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.util.TaggedList;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class Headers {
    final Multimap a;

    public Headers() {
        Headers$1 headers$1 = new Headers$1(this);
        this.a = headers$1;
    }

    public Headers a(String string2, String string3) {
        Object object = Locale.US;
        object = string2.toLowerCase((Locale)object);
        this.a.add((String)object, string3);
        ((TaggedList)((AbstractMap)this.a).get(object)).tagNull(string2);
        return this;
    }

    public Headers b(String object) {
        if (object != null) {
            object = object.trim();
            String string2 = ":";
            int n8 = 2;
            int n9 = ((String[])(object = object.split(string2, n8))).length;
            if (n9 == n8) {
                string2 = object[0].trim();
                n8 = 1;
                object = object[n8].trim();
                this.a(string2, (String)object);
            } else {
                object = object[0].trim();
                string2 = "";
                this.a((String)object, string2);
            }
        }
        return this;
    }

    public String c(String string2) {
        Multimap multimap = this.a;
        Locale locale = Locale.US;
        string2 = string2.toLowerCase(locale);
        return multimap.getString(string2);
    }

    public String d(String object) {
        int n8;
        Locale locale = Locale.US;
        object = ((String)object).toLowerCase(locale);
        if ((object = this.e((String)object)) != null && (n8 = object.size()) != 0) {
            return (String)object.get(0);
        }
        return null;
    }

    public List e(String string2) {
        Multimap multimap = this.a;
        Locale locale = Locale.US;
        string2 = string2.toLowerCase(locale);
        return (List)((AbstractMap)multimap).remove(string2);
    }

    public Headers f(String object, String string2) {
        Object object2;
        boolean bl;
        if (string2 != null && ((bl = string2.contains((CharSequence)(object2 = "\n"))) || (bl = string2.contains((CharSequence)(object2 = "\r"))))) {
            object = new IllegalArgumentException("value must not contain a new line or line feed");
            throw object;
        }
        object2 = Locale.US;
        object2 = ((String)object).toLowerCase((Locale)object2);
        this.a.put((String)object2, string2);
        ((TaggedList)((AbstractMap)this.a).get(object2)).tagNull(object);
        return this;
    }

    public String g(String string2) {
        StringBuilder stringBuilder = this.h();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append("\r\n");
        string2 = stringBuilder2.toString();
        return stringBuilder.insert(0, string2).toString();
    }

    public StringBuilder h() {
        String string2;
        int n8 = 256;
        StringBuilder stringBuilder = new StringBuilder(n8);
        Iterator iterator = ((AbstractMap)this.a).keySet().iterator();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            string2 = "\r\n";
            if (!bl) break;
            Object object = (String)iterator.next();
            object = (TaggedList)((AbstractMap)this.a).get(object);
            Iterator iterator2 = ((AbstractCollection)object).iterator();
            while (true) {
                boolean bl2;
                if (!(bl2 = iterator2.hasNext())) continue block0;
                String string3 = (String)iterator2.next();
                String string4 = (String)((TaggedList)object).tag();
                stringBuilder.append(string4);
                string4 = ": ";
                stringBuilder.append(string4);
                stringBuilder.append(string3);
                stringBuilder.append(string2);
            }
            break;
        }
        stringBuilder.append(string2);
        return stringBuilder;
    }

    public String toString() {
        return this.h().toString();
    }
}

