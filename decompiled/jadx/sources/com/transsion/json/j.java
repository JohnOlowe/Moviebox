package com.transsion.json;

import com.transsion.json.b.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: source */
public class j {

    /* renamed from: f  reason: collision with root package name */
    public static final char[] f1905f = "0123456789ABCDEF".toCharArray();

    /* renamed from: a  reason: collision with root package name */
    private final p f1906a = new p(w.a());

    /* renamed from: b  reason: collision with root package name */
    private final Map f1907b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final List f1908c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f1909d;

    /* renamed from: e  reason: collision with root package name */
    private String f1910e;

    public j a(boolean z10) {
        this.f1909d = z10;
        return this;
    }

    public j b(String... strArr) {
        for (String e11 : strArr) {
            e(e11);
        }
        return this;
    }

    public String c(Object obj) {
        return d(obj, t.SHALLOW, new s(new StringBuilder()));
    }

    /* access modifiers changed from: protected */
    public String d(Object obj, t tVar, p pVar) {
        h q11 = h.q();
        q11.k(this.f1910e);
        q11.m(this.f1909d);
        q11.g(pVar);
        q11.h(tVar);
        q11.e(this.f1906a);
        q11.l(this.f1907b);
        q11.s(this.f1908c);
        try {
            String y10 = q11.y();
            if (y10 != null) {
                if (!y10.trim().equals("")) {
                    q11.H();
                    q11.u(y10);
                    q11.j(obj);
                    q11.D();
                    String obj2 = q11.v().toString();
                    h.c();
                    return obj2;
                }
            }
            q11.j(obj);
            String obj22 = q11.v().toString();
            h.c();
            return obj22;
        } catch (Throwable th2) {
            h.c();
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public void e(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf > 0) {
            r rVar = new r(str.substring(0, lastIndexOf), true);
            if (!rVar.c()) {
                this.f1908c.add(rVar);
            }
        }
        this.f1908c.add(new r(str, false));
    }
}
