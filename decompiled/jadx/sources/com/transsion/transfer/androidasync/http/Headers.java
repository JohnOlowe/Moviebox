package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.util.TaggedList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: source */
public class Headers {

    /* renamed from: a  reason: collision with root package name */
    final Multimap f67415a = new Multimap() {
        /* access modifiers changed from: protected */
        public List<String> newList() {
            return new TaggedList();
        }
    };

    public Headers a(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.US);
        this.f67415a.add(lowerCase, str2);
        ((TaggedList) this.f67415a.get(lowerCase)).tagNull(str);
        return this;
    }

    public Headers b(String str) {
        if (str != null) {
            String[] split = str.trim().split(":", 2);
            if (split.length == 2) {
                a(split[0].trim(), split[1].trim());
            } else {
                a(split[0].trim(), "");
            }
        }
        return this;
    }

    public String c(String str) {
        return this.f67415a.getString(str.toLowerCase(Locale.US));
    }

    public String d(String str) {
        List e11 = e(str.toLowerCase(Locale.US));
        if (e11 == null || e11.size() == 0) {
            return null;
        }
        return (String) e11.get(0);
    }

    public List e(String str) {
        return (List) this.f67415a.remove(str.toLowerCase(Locale.US));
    }

    public Headers f(String str, String str2) {
        if (str2 == null || (!str2.contains("\n") && !str2.contains("\r"))) {
            String lowerCase = str.toLowerCase(Locale.US);
            this.f67415a.put(lowerCase, str2);
            ((TaggedList) this.f67415a.get(lowerCase)).tagNull(str);
            return this;
        }
        throw new IllegalArgumentException("value must not contain a new line or line feed");
    }

    public String g(String str) {
        StringBuilder h11 = h();
        return h11.insert(0, str + "\r\n").toString();
    }

    public StringBuilder h() {
        StringBuilder sb2 = new StringBuilder(256);
        for (String str : this.f67415a.keySet()) {
            TaggedList taggedList = (TaggedList) this.f67415a.get(str);
            Iterator it = taggedList.iterator();
            while (it.hasNext()) {
                sb2.append((String) taggedList.tag());
                sb2.append(": ");
                sb2.append((String) it.next());
                sb2.append("\r\n");
            }
        }
        sb2.append("\r\n");
        return sb2;
    }

    public String toString() {
        return h().toString();
    }
}
