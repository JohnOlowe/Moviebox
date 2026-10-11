/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import android.text.TextUtils;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.f0;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$a;
import com.transsion.transfer.androidasync.http.server.a;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.l;
import com.transsion.transfer.androidasync.http.server.n$b;
import com.transsion.transfer.androidasync.http.server.n$c;
import com.transsion.transfer.androidasync.http.server.n$d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.androidasync.http.server.r;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class n
implements r {
    static Hashtable c;
    static Hashtable d;
    final ArrayList a;
    private n$b b;

    static {
        Hashtable<String, String> hashtable;
        c = hashtable = new Hashtable<String, String>();
        hashtable.put("js", "application/javascript");
        c.put("json", "application/json");
        c.put("png", "image/png");
        hashtable = c;
        String string2 = "image/jpeg";
        hashtable.put("jpg", string2);
        c.put("jpeg", string2);
        c.put("html", "text/html");
        c.put("css", "text/css");
        c.put("mp4", "video/mp4");
        c.put("mov", "video/quicktime");
        c.put("wmv", "video/x-ms-wmv");
        c.put("txt", "text/plain");
        d = hashtable = new Hashtable<String, String>();
    }

    public n() {
        Object object = new ArrayList();
        this.a = object;
        this.b = object = new n$b(this);
    }

    public static /* synthetic */ void b(String string2, AsyncHttpServer$a asyncHttpServer$a, b b9, d d9) {
        n.h(string2, asyncHttpServer$a, b9, d9);
    }

    public static b0 e(String object, b b9, d d9) {
        Object object2 = b9.getHeaders().c("Connection");
        String string2 = "Upgrade";
        boolean bl = false;
        String string3 = null;
        if (object2 != null) {
            String string4 = ",";
            object2 = ((String)object2).split(string4);
            int n8 = ((String[])object2).length;
            for (int i8 = 0; i8 < n8; ++i8) {
                String string5 = object2[i8].trim();
                boolean bl2 = string2.equalsIgnoreCase(string5);
                if (!bl2) continue;
                bl = true;
                break;
            }
        }
        object2 = b9.getHeaders().c(string2);
        boolean bl3 = "websocket".equalsIgnoreCase((String)object2);
        string2 = null;
        if (bl3 && bl) {
            object2 = b9.getHeaders();
            string3 = "Sec-WebSocket-Protocol";
            boolean bl4 = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = ((Headers)object2).c(string3)));
            if (!bl4) {
                return null;
            }
            object = new f0(b9, d9);
            return object;
        }
        return null;
    }

    public static String g(String string2) {
        int n8;
        Object object = ".";
        int n9 = string2.lastIndexOf((String)object);
        if (n9 != (n8 = -1)) {
            string2 = string2.substring(++n9);
            object = c;
            if ((string2 = (String)((Hashtable)object).get(string2)) != null) {
                return string2;
            }
        }
        return null;
    }

    private static /* synthetic */ void h(String object, AsyncHttpServer$a asyncHttpServer$a, b b9, d d9) {
        if ((object = n.e((String)object, b9, d9)) == null) {
            d9.c(404);
            d9.d();
            return;
        }
        asyncHttpServer$a.a((b0)object, b9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public n$d a(String object, String string2) {
        ArrayList arrayList = this.a;
        synchronized (arrayList) {
            Matcher matcher;
            Object object2;
            Object object3;
            try {
                Object object4;
                boolean bl;
                object3 = this.a;
                object3 = ((ArrayList)object3).iterator();
                do {
                    boolean bl2;
                    if (!(bl2 = object3.hasNext())) return null;
                    object2 = object3.next();
                    object2 = (n$c)object2;
                } while (!(bl = TextUtils.equals((CharSequence)object, (CharSequence)(object4 = ((n$c)object2).a))) && (object4 = ((n$c)object2).a) != null || !(bl = (matcher = ((Pattern)(object4 = ((n$c)object2).b)).matcher(string2)).matches()));
            }
            catch (Throwable throwable) {}
            q q8 = ((n$c)object2).c;
            boolean bl = q8 instanceof r;
            if (!bl) return new n$d((String)object, string2, matcher, q8, null, null);
            int n8 = 1;
            string2 = matcher.group(n8);
            object3 = ((n$c)object2).c;
            object3 = (r)object3;
            return object3.a((String)object, string2);
            throw throwable;
        }
    }

    public void c(String string2, String string3, q q8) {
        this.d(string2, string3, q8, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(String object, String object2, q q8, a object3) {
        object3 = new n$c(null);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "^";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        ((n$c)object3).b = object2 = Pattern.compile(stringBuilder.toString());
        ((n$c)object3).c = q8;
        ((n$c)object3).a = object;
        object = this.a;
        synchronized (object) {
            object2 = this.a;
            ((ArrayList)object2).add(object3);
            return;
        }
    }

    public void f(String string2, q q8) {
        this.c("GET", string2, q8);
    }

    public void i(String string2, q q8) {
        this.c("POST", string2, q8);
    }

    public void j(String string2, String string3, AsyncHttpServer$a asyncHttpServer$a) {
        l l8 = new l(string3, asyncHttpServer$a);
        this.f(string2, l8);
    }
}

