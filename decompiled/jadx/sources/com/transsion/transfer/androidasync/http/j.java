package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.transfer.androidasync.AsyncSSLException;
import java.util.Locale;

/* compiled from: source */
public class j {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f67498a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f67499b;

    /* renamed from: c  reason: collision with root package name */
    Uri f67500c;

    /* renamed from: d  reason: collision with root package name */
    private Headers f67501d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f67502e;

    /* renamed from: f  reason: collision with root package name */
    private cv.a f67503f;

    /* renamed from: g  reason: collision with root package name */
    int f67504g;

    /* renamed from: h  reason: collision with root package name */
    String f67505h;

    /* renamed from: i  reason: collision with root package name */
    int f67506i;

    /* renamed from: j  reason: collision with root package name */
    String f67507j;

    /* renamed from: k  reason: collision with root package name */
    int f67508k;

    /* renamed from: l  reason: collision with root package name */
    long f67509l;

    /* compiled from: source */
    class a implements y {
        a() {
        }

        public String toString() {
            j jVar = j.this;
            if (jVar.f67505h != null) {
                return String.format(Locale.ENGLISH, "%s %s %s", new Object[]{jVar.f67499b, j.this.p(), j.this.f67498a});
            }
            String k11 = jVar.k();
            if (k11 == null || k11.length() == 0) {
                k11 = "/";
            }
            String encodedQuery = j.this.p().getEncodedQuery();
            if (!(encodedQuery == null || encodedQuery.length() == 0)) {
                k11 = k11 + UrlUtils.QUESTION_MARK + encodedQuery;
            }
            return String.format(Locale.ENGLISH, "%s %s %s", new Object[]{j.this.f67499b, k11, j.this.f67498a});
        }
    }

    public j(Uri uri, String str) {
        this(uri, str, (Headers) null);
    }

    protected static String f() {
        String property = System.getProperty("http.agent");
        if (property != null) {
            return property;
        }
        return "Java" + System.getProperty("java.version");
    }

    private String i(String str) {
        long j11 = 0;
        if (this.f67509l != 0) {
            j11 = System.currentTimeMillis() - this.f67509l;
        }
        return String.format(Locale.ENGLISH, "(%d ms) %s: %s", new Object[]{Long.valueOf(j11), p(), str});
    }

    public static void x(Headers headers, Uri uri) {
        if (uri != null) {
            String host = uri.getHost();
            if (uri.getPort() != -1) {
                host = host + ":" + uri.getPort();
            }
            if (host != null) {
                headers.f(HttpHeaders.HOST, host);
            }
        }
        headers.f("User-Agent", f());
        headers.f("Accept-Encoding", "gzip, deflate");
        headers.f("Connection", "keep-alive");
        headers.f("Accept", "*/*");
    }

    public j c(String str, String str2) {
        h().a(str, str2);
        return this;
    }

    public void d(String str, int i11) {
        this.f67505h = str;
        this.f67506i = i11;
    }

    public cv.a e() {
        return this.f67503f;
    }

    public boolean g() {
        return this.f67502e;
    }

    public Headers h() {
        return this.f67501d;
    }

    public String j() {
        return this.f67499b;
    }

    public String k() {
        return p().getEncodedPath();
    }

    public String l() {
        return this.f67505h;
    }

    public int m() {
        return this.f67506i;
    }

    public y n() {
        return new a();
    }

    public int o() {
        return this.f67504g;
    }

    public Uri p() {
        return this.f67500c;
    }

    public boolean q() {
        return true;
    }

    public void r(String str) {
        if (this.f67507j != null && this.f67508k <= 3) {
            i(str);
        }
    }

    public void s(String str, Exception exc) {
        String str2 = this.f67507j;
        if (str2 != null && this.f67508k <= 6) {
            Log.e(str2, i(str));
            Log.e(this.f67507j, exc.getMessage(), exc);
        }
    }

    public void t(String str) {
        if (this.f67507j != null && this.f67508k <= 4) {
            i(str);
        }
    }

    public String toString() {
        Headers headers = this.f67501d;
        if (headers == null) {
            return super.toString();
        }
        return headers.g(this.f67500c.toString());
    }

    public void u(String str) {
        String str2 = this.f67507j;
        if (str2 != null && this.f67508k <= 2) {
            Log.v(str2, i(str));
        }
    }

    public void w(cv.a aVar) {
        this.f67503f = aVar;
    }

    public j y(int i11) {
        this.f67504g = i11;
        return this;
    }

    public j(Uri uri, String str, Headers headers) {
        this.f67498a = "HTTP/1.1";
        this.f67501d = new Headers();
        this.f67502e = true;
        this.f67504g = 5000;
        this.f67506i = -1;
        this.f67499b = str;
        this.f67500c = uri;
        if (headers == null) {
            this.f67501d = new Headers();
        } else {
            this.f67501d = headers;
        }
        if (headers == null) {
            x(this.f67501d, uri);
        }
    }

    public void v(AsyncSSLException asyncSSLException) {
    }
}
