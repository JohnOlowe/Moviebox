/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import org.json.JSONObject;

public class aatnhe {
    private int a = 0;
    private int b;
    private int c;
    private long d;
    private int e;
    private int f;
    private int g;
    private int h;
    private long i;
    private int j;
    private int k;
    private long l;
    private long m;
    private int n;

    public aatnhe() {
        long l8;
        int n8;
        int n9;
        this.b = n9 = 100;
        this.c = n8 = 1;
        this.d = l8 = 0L;
        this.e = 0;
        this.f = 0;
        this.g = n9;
        this.h = n8;
        this.i = l8;
        this.j = 0;
        this.k = 0;
        this.l = 30000L;
    }

    static aatnhe a(JSONObject object) {
        if (object != null) {
            aatnhe aatnhe2 = new aatnhe();
            String string2 = "ci";
            int n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.k = n8;
            string2 = "gmax";
            n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.g = n8;
            string2 = "gmin";
            n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.f = n8;
            string2 = "mi";
            n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.j = n8;
            string2 = "nf";
            n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.e = n8;
            string2 = "pd";
            long l8 = ((JSONObject)object).getLong(string2);
            aatnhe2.d = l8;
            string2 = "pt";
            l8 = ((JSONObject)object).getLong(string2);
            aatnhe2.i = l8;
            string2 = "se";
            l8 = ((JSONObject)object).getLong(string2);
            aatnhe2.l = l8;
            string2 = "urhash";
            n8 = ((JSONObject)object).getInt(string2);
            aatnhe2.b = n8;
            string2 = "pr";
            n8 = ((JSONObject)object).optInt(string2);
            aatnhe2.n = n8;
            string2 = "upct";
            n8 = ((JSONObject)object).optInt(string2);
            aatnhe2.c = n8;
            string2 = "gpct";
            int n9 = ((JSONObject)object).optInt(string2);
            try {
                aatnhe2.h = n9;
                return aatnhe2;
            }
            catch (Exception exception) {
                object = Log.getStackTraceString(exception);
                aethna.b((String)object);
            }
        }
        return null;
    }

    public int a() {
        return this.k;
    }

    public void a(int n8) {
        this.k = n8;
    }

    public void a(long l8) {
        this.m = l8;
    }

    public void a(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            JSONObject jSONObject = new JSONObject(string2);
            string2 = "gmax";
            int n8 = jSONObject.getInt(string2);
            this.g = n8;
            string2 = "gmin";
            n8 = jSONObject.getInt(string2);
            this.f = n8;
            string2 = "mi";
            n8 = jSONObject.getInt(string2);
            this.j = n8;
            string2 = "nf";
            n8 = jSONObject.getInt(string2);
            this.e = n8;
            string2 = "pd";
            long l8 = jSONObject.getLong(string2);
            this.d = l8;
            string2 = "se";
            l8 = jSONObject.getLong(string2);
            this.l = l8;
            string2 = "urhash";
            n8 = jSONObject.getInt(string2);
            this.b = n8;
            string2 = "frq";
            n8 = jSONObject.getInt(string2);
            l8 = n8;
            this.m = l8;
            string2 = "ct";
            int n9 = 0;
            n8 = jSONObject.optInt(string2, 0);
            this.a = n8;
            string2 = "pr";
            n8 = jSONObject.optInt(string2, 0);
            this.n = n8;
            string2 = "upct";
            n9 = 1;
            n8 = jSONObject.optInt(string2, n9);
            this.c = n8;
            string2 = "gpct";
            n8 = jSONObject.optInt(string2, n9);
            try {
                this.h = n8;
            }
            catch (Exception exception) {
                string2 = Log.getStackTraceString(exception);
                aethna.b(string2);
            }
        }
    }

    public long b() {
        return this.m;
    }

    public void b(int n8) {
        this.g = n8;
    }

    public void b(long l8) {
        this.d = l8;
    }

    public int c() {
        return this.g;
    }

    public void c(int n8) {
        this.f = n8;
    }

    public void c(long l8) {
        this.i = l8;
    }

    public int d() {
        return this.f;
    }

    public void d(int n8) {
        this.h = n8;
    }

    public void d(long l8) {
        this.l = l8;
    }

    public int e() {
        return this.h;
    }

    public void e(int n8) {
        this.j = n8;
    }

    public int f() {
        return this.j;
    }

    public void f(int n8) {
        this.e = n8;
    }

    public int g() {
        return this.e;
    }

    public void g(int n8) {
        this.n = n8;
    }

    public int h() {
        return this.n;
    }

    public void h(int n8) {
        this.a = n8;
    }

    public long i() {
        long l8;
        block6: {
            l8 = this.d;
            boolean bl = ehanat.v();
            if (!bl) break block6;
            Object object = AthenaAnalytics.J();
            CharSequence charSequence = "debug.athena.push_during";
            long l9 = this.d;
            object = anehat.a((Context)object, (String)charSequence, l9);
            try {
                l8 = (Long)object;
            }
            catch (Exception exception) {
                charSequence = new StringBuilder();
                String string2 = "SystemPropertiesProxy.getLong ";
                ((StringBuilder)charSequence).append(string2);
                String string3 = exception.getMessage();
                ((StringBuilder)charSequence).append(string3);
                string3 = ((StringBuilder)charSequence).toString();
                aethna.b(string3);
            }
        }
        return l8;
    }

    public void i(int n8) {
        this.c = n8;
    }

    public long j() {
        return this.i;
    }

    public void j(int n8) {
        this.b = n8;
    }

    public long k() {
        return this.l;
    }

    public int l() {
        return this.c;
    }

    public int m() {
        return this.b;
    }

    JSONObject n() {
        String string2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            string2 = "ci";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return null;
        }
        int n8 = this.k;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "gmax";
        n8 = this.g;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "gmin";
        n8 = this.f;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "mi";
        n8 = this.j;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "nf";
        n8 = this.e;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "pd";
        long l8 = this.i();
        jSONObject = jSONObject.put(string2, l8);
        string2 = "pt";
        l8 = this.i;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "se";
        l8 = this.l;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "urhash";
        n8 = this.b;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "frq";
        l8 = this.m;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "ct";
        n8 = this.a;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "pr";
        n8 = this.n;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "upct";
        n8 = this.c;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "gpct";
        n8 = this.h;
        return jSONObject.put(string2, n8);
    }

    public String o() {
        String string2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            string2 = "gmax";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return null;
        }
        int n8 = this.g;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "gmin";
        n8 = this.f;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "mi";
        n8 = this.j;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "nf";
        n8 = this.e;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "pd";
        long l8 = this.i();
        jSONObject = jSONObject.put(string2, l8);
        string2 = "se";
        l8 = this.l;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "urhash";
        n8 = this.b;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "frq";
        l8 = this.m;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "ct";
        n8 = this.a;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "pr";
        n8 = this.n;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "upct";
        n8 = this.c;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "gpct";
        n8 = this.h;
        jSONObject = jSONObject.put(string2, n8);
        return jSONObject.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TidConfig { pushTime=");
        long l8 = this.i;
        stringBuilder.append(l8);
        stringBuilder.append(", pushDuration=");
        l8 = this.d;
        stringBuilder.append(l8);
        stringBuilder.append(", maxCachedItems=");
        int n8 = this.j;
        stringBuilder.append(n8);
        stringBuilder.append(", cachedItems=");
        n8 = this.k;
        stringBuilder.append(n8);
        stringBuilder.append(", netWorkFlag=");
        n8 = this.e;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

