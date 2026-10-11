package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import org.json.JSONObject;

/* compiled from: source */
public class aatnhe {

    /* renamed from: a  reason: collision with root package name */
    private int f51880a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f51881b = 100;

    /* renamed from: c  reason: collision with root package name */
    private int f51882c = 1;

    /* renamed from: d  reason: collision with root package name */
    private long f51883d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f51884e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f51885f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f51886g = 100;

    /* renamed from: h  reason: collision with root package name */
    private int f51887h = 1;

    /* renamed from: i  reason: collision with root package name */
    private long f51888i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f51889j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f51890k = 0;

    /* renamed from: l  reason: collision with root package name */
    private long f51891l = 30000;

    /* renamed from: m  reason: collision with root package name */
    private long f51892m;

    /* renamed from: n  reason: collision with root package name */
    private int f51893n;

    public void a(long j11) {
        this.f51892m = j11;
    }

    public long b() {
        return this.f51892m;
    }

    public void c(long j11) {
        this.f51888i = j11;
    }

    public int d() {
        return this.f51885f;
    }

    public void e(int i11) {
        this.f51889j = i11;
    }

    public void f(int i11) {
        this.f51884e = i11;
    }

    public void g(int i11) {
        this.f51893n = i11;
    }

    public int h() {
        return this.f51893n;
    }

    public long i() {
        long j11 = this.f51883d;
        try {
            if (!ehanat.v()) {
                return j11;
            }
            return anehat.a(AthenaAnalytics.J(), "debug.athena.push_during", this.f51883d).longValue();
        } catch (Exception e11) {
            aethna.b("SystemPropertiesProxy.getLong " + e11.getMessage());
            return j11;
        }
    }

    public void j(int i11) {
        this.f51881b = i11;
    }

    public long k() {
        return this.f51891l;
    }

    public int l() {
        return this.f51882c;
    }

    public int m() {
        return this.f51881b;
    }

    /* access modifiers changed from: package-private */
    public JSONObject n() {
        try {
            return new JSONObject().put("ci", this.f51890k).put("gmax", this.f51886g).put("gmin", this.f51885f).put("mi", this.f51889j).put("nf", this.f51884e).put("pd", i()).put("pt", this.f51888i).put("se", this.f51891l).put("urhash", this.f51881b).put("frq", this.f51892m).put("ct", this.f51880a).put("pr", this.f51893n).put("upct", this.f51882c).put("gpct", this.f51887h);
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public String o() {
        try {
            return new JSONObject().put("gmax", this.f51886g).put("gmin", this.f51885f).put("mi", this.f51889j).put("nf", this.f51884e).put("pd", i()).put("se", this.f51891l).put("urhash", this.f51881b).put("frq", this.f51892m).put("ct", this.f51880a).put("pr", this.f51893n).put("upct", this.f51882c).put("gpct", this.f51887h).toString();
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    @NonNull
    public String toString() {
        return "TidConfig { pushTime=" + this.f51888i + ", pushDuration=" + this.f51883d + ", maxCachedItems=" + this.f51889j + ", cachedItems=" + this.f51890k + ", netWorkFlag=" + this.f51884e + '}';
    }

    public void a(int i11) {
        this.f51890k = i11;
    }

    public void b(long j11) {
        this.f51883d = j11;
    }

    public int c() {
        return this.f51886g;
    }

    public void d(long j11) {
        this.f51891l = j11;
    }

    public int e() {
        return this.f51887h;
    }

    public int f() {
        return this.f51889j;
    }

    public int g() {
        return this.f51884e;
    }

    public void h(int i11) {
        this.f51880a = i11;
    }

    public long j() {
        return this.f51888i;
    }

    public int a() {
        return this.f51890k;
    }

    public void b(int i11) {
        this.f51886g = i11;
    }

    public void c(int i11) {
        this.f51885f = i11;
    }

    public void d(int i11) {
        this.f51887h = i11;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f51886g = jSONObject.getInt("gmax");
                this.f51885f = jSONObject.getInt("gmin");
                this.f51889j = jSONObject.getInt("mi");
                this.f51884e = jSONObject.getInt("nf");
                this.f51883d = jSONObject.getLong("pd");
                this.f51891l = jSONObject.getLong("se");
                this.f51881b = jSONObject.getInt("urhash");
                this.f51892m = (long) jSONObject.getInt("frq");
                this.f51880a = jSONObject.optInt("ct", 0);
                this.f51893n = jSONObject.optInt("pr", 0);
                this.f51882c = jSONObject.optInt("upct", 1);
                this.f51887h = jSONObject.optInt("gpct", 1);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
    }

    public void i(int i11) {
        this.f51882c = i11;
    }

    @Nullable
    static aatnhe a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            aatnhe aatnhe = new aatnhe();
            aatnhe.f51890k = jSONObject.getInt("ci");
            aatnhe.f51886g = jSONObject.getInt("gmax");
            aatnhe.f51885f = jSONObject.getInt("gmin");
            aatnhe.f51889j = jSONObject.getInt("mi");
            aatnhe.f51884e = jSONObject.getInt("nf");
            aatnhe.f51883d = jSONObject.getLong("pd");
            aatnhe.f51888i = jSONObject.getLong("pt");
            aatnhe.f51891l = jSONObject.getLong("se");
            aatnhe.f51881b = jSONObject.getInt("urhash");
            aatnhe.f51893n = jSONObject.optInt("pr");
            aatnhe.f51882c = jSONObject.optInt("upct");
            aatnhe.f51887h = jSONObject.optInt("gpct");
            return aatnhe;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }
}
