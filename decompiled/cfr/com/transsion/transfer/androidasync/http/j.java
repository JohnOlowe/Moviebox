/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.util.Log;
import com.transsion.transfer.androidasync.AsyncSSLException;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.j$a;
import com.transsion.transfer.androidasync.http.y;
import cv.a;
import java.util.Locale;

public class j {
    private String a = "HTTP/1.1";
    private String b;
    Uri c;
    private Headers d;
    private boolean e;
    private a f;
    int g;
    String h;
    int i;
    String j;
    int k;
    long l;

    public j(Uri uri, String string2) {
        this(uri, string2, null);
    }

    public j(Uri uri, String object, Headers headers) {
        int n8;
        Headers headers2;
        this.d = headers2 = new Headers();
        this.e = true;
        this.g = 5000;
        this.i = n8 = -1;
        this.b = object;
        this.c = uri;
        this.d = headers == null ? (object = new Headers()) : headers;
        if (headers == null) {
            object = this.d;
            com.transsion.transfer.androidasync.http.j.x((Headers)object, uri);
        }
    }

    static /* bridge */ /* synthetic */ String a(j j8) {
        return j8.b;
    }

    static /* bridge */ /* synthetic */ String b(j j8) {
        return j8.a;
    }

    protected static String f() {
        CharSequence charSequence = System.getProperty("http.agent");
        if (charSequence == null) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("Java");
            String string2 = System.getProperty("java.version");
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
        }
        return charSequence;
    }

    private String i(String string2) {
        long l8 = this.l;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            l9 = this.l;
            l9 = l8 - l9;
        }
        Locale locale = Locale.ENGLISH;
        Long l12 = l9;
        Uri uri = this.p();
        Object[] objectArray = new Object[]{l12, uri, string2};
        return String.format(locale, "(%d ms) %s: %s", objectArray);
    }

    public static void x(Headers headers, Uri object) {
        String string2;
        if (object != null) {
            int n8;
            string2 = ((Uri)object).getHost();
            int n9 = ((Uri)object).getPort();
            if (n9 != (n8 = -1)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(":");
                int n10 = ((Uri)object).getPort();
                stringBuilder.append(n10);
                string2 = stringBuilder.toString();
            }
            if (string2 != null) {
                object = "Host";
                headers.f((String)object, string2);
            }
        }
        string2 = com.transsion.transfer.androidasync.http.j.f();
        headers.f("User-Agent", string2);
        headers.f("Accept-Encoding", "gzip, deflate");
        headers.f("Connection", "keep-alive");
        headers.f("Accept", "*/*");
    }

    public j c(String string2, String string3) {
        this.h().a(string2, string3);
        return this;
    }

    public void d(String string2, int n8) {
        this.h = string2;
        this.i = n8;
    }

    public a e() {
        return this.f;
    }

    public boolean g() {
        return this.e;
    }

    public Headers h() {
        return this.d;
    }

    public String j() {
        return this.b;
    }

    public String k() {
        return this.p().getEncodedPath();
    }

    public String l() {
        return this.h;
    }

    public int m() {
        return this.i;
    }

    public y n() {
        j$a j$a = new j$a(this);
        return j$a;
    }

    public int o() {
        return this.g;
    }

    public Uri p() {
        return this.c;
    }

    public boolean q() {
        return true;
    }

    public void r(String string2) {
        String string3 = this.j;
        if (string3 == null) {
            return;
        }
        int n8 = this.k;
        int n9 = 3;
        if (n8 > n9) {
            return;
        }
        this.i(string2);
    }

    public void s(String string2, Exception exception) {
        String string3 = this.j;
        if (string3 == null) {
            return;
        }
        int n8 = this.k;
        int n9 = 6;
        if (n8 > n9) {
            return;
        }
        string2 = this.i(string2);
        Log.e(string3, string2);
        string2 = this.j;
        string3 = exception.getMessage();
        Log.e(string2, string3, exception);
    }

    public void t(String string2) {
        String string3 = this.j;
        if (string3 == null) {
            return;
        }
        int n8 = this.k;
        int n9 = 4;
        if (n8 > n9) {
            return;
        }
        this.i(string2);
    }

    public String toString() {
        Headers headers = this.d;
        if (headers == null) {
            return super.toString();
        }
        String string2 = this.c.toString();
        return headers.g(string2);
    }

    public void u(String string2) {
        String string3 = this.j;
        if (string3 == null) {
            return;
        }
        int n8 = this.k;
        int n9 = 2;
        if (n8 > n9) {
            return;
        }
        string2 = this.i(string2);
        Log.v(string3, string2);
    }

    public void v(AsyncSSLException asyncSSLException) {
    }

    public void w(a a9) {
        this.f = a9;
    }

    public j y(int n8) {
        this.g = n8;
        return this;
    }
}

