package com.transsion.json;

import com.transsion.json.b.n;
import com.transsion.json.b.p;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* compiled from: source */
public class h {

    /* renamed from: n  reason: collision with root package name */
    private static final ThreadLocal f1889n = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f1890a;

    /* renamed from: b  reason: collision with root package name */
    private p f1891b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1892c = false;

    /* renamed from: d  reason: collision with root package name */
    private final Stack f1893d = new Stack();

    /* renamed from: e  reason: collision with root package name */
    private int f1894e = 0;

    /* renamed from: f  reason: collision with root package name */
    private p f1895f;

    /* renamed from: g  reason: collision with root package name */
    private Map f1896g;

    /* renamed from: h  reason: collision with root package name */
    private List f1897h;

    /* renamed from: i  reason: collision with root package name */
    private t f1898i = t.SHALLOW;

    /* renamed from: j  reason: collision with root package name */
    private f f1899j = new f(Collections.EMPTY_SET);

    /* renamed from: k  reason: collision with root package name */
    private final LinkedList f1900k = new LinkedList();

    /* renamed from: l  reason: collision with root package name */
    private final q f1901l = new q();

    /* renamed from: m  reason: collision with root package name */
    private boolean f1902m;

    /* compiled from: source */
    static class a extends ThreadLocal {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public h initialValue() {
            return new h();
        }
    }

    private void I() {
        if (this.f1902m) {
            this.f1891b.a(",");
            if (this.f1892c) {
                this.f1891b.a("\n");
            }
            this.f1902m = false;
        }
    }

    private void J() {
        this.f1902m = false;
    }

    private n K() {
        return (n) this.f1896g.get(this.f1901l);
    }

    public static void c() {
        f1889n.remove();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: char} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(char r6) {
        /*
            r5 = this;
            com.transsion.json.p r0 = r5.f1891b
            java.lang.String r1 = "\\u"
            r0.a(r1)
            r0 = 0
        L_0x0008:
            r1 = 4
            if (r0 >= r1) goto L_0x0022
            r2 = 61440(0xf000, float:8.6096E-41)
            r2 = r2 & r6
            int r2 = r2 >> 12
            com.transsion.json.p r3 = r5.f1891b
            char[] r4 = com.transsion.json.j.f1905f
            char r2 = r4[r2]
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r3.a(r2)
            int r6 = r6 << r1
            int r0 = r0 + 1
            goto L_0x0008
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.json.h.d(char):void");
    }

    private n p(Object obj) {
        return this.f1895f.a(obj);
    }

    public static h q() {
        return (h) f1889n.get();
    }

    public u A() {
        if (!this.f1893d.isEmpty()) {
            return (u) this.f1893d.peek();
        }
        return null;
    }

    public void B() {
        this.f1893d.pop();
    }

    public void C() {
        J();
        if (this.f1892c) {
            this.f1891b.a("\n");
            this.f1894e -= 4;
            F();
        }
        this.f1891b.a("]");
        B();
    }

    public void D() {
        J();
        if (this.f1892c) {
            this.f1891b.a("\n");
            this.f1894e -= 4;
            F();
        }
        this.f1891b.a("}");
        B();
    }

    public void E() {
        this.f1902m = true;
    }

    public void F() {
        for (int i11 = 0; i11 < this.f1894e; i11++) {
            this.f1891b.a(" ");
        }
    }

    public u G() {
        u A;
        I();
        if (this.f1892c && (A = A()) != null && A.c() == a.ARRAY) {
            F();
        }
        u uVar = new u(a.ARRAY);
        i(uVar);
        this.f1891b.a("[");
        if (this.f1892c) {
            this.f1894e += 4;
            this.f1891b.a("\n");
        }
        return uVar;
    }

    public u H() {
        u A;
        I();
        if (this.f1892c && (A = A()) != null && A.c() == a.ARRAY) {
            F();
        }
        u uVar = new u(a.OBJECT);
        i(uVar);
        this.f1891b.a("{");
        if (this.f1892c) {
            this.f1894e += 4;
            this.f1891b.a("\n");
        }
        return uVar;
    }

    public n a(d dVar, Object obj) {
        n K = K();
        if (K != null) {
            return K;
        }
        if (dVar != null) {
            K = dVar.j();
        }
        if (K == null) {
            return p(obj);
        }
        return K;
    }

    /* access modifiers changed from: protected */
    public r b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            if (rVar.b(this.f1901l)) {
                return rVar;
            }
        }
        return null;
    }

    public void e(p pVar) {
        this.f1895f = pVar;
    }

    public void f(f fVar) {
        this.f1899j = fVar;
    }

    public void g(p pVar) {
        this.f1891b = pVar;
    }

    public void h(t tVar) {
        this.f1898i = tVar;
    }

    public void i(u uVar) {
        this.f1893d.push(uVar);
    }

    public void j(Object obj) {
        n K = K();
        if (K == null) {
            K = p(obj);
        }
        K.a(obj);
    }

    public void k(String str) {
        this.f1890a = str;
    }

    public void l(Map map) {
        this.f1896g = map;
    }

    public void m(boolean z10) {
        this.f1892c = z10;
    }

    public boolean n(d dVar) {
        r b11 = b(this.f1897h);
        if (b11 != null) {
            return b11.a();
        }
        Boolean l11 = dVar.l();
        if (l11 != null) {
            return l11.booleanValue();
        }
        if (dVar.o().booleanValue()) {
            return false;
        }
        if (this.f1898i != t.SHALLOW) {
            return true;
        }
        Class h11 = dVar.h();
        if (h11.isArray() || Iterable.class.isAssignableFrom(h11) || Map.class.isAssignableFrom(h11)) {
            return false;
        }
        return true;
    }

    public boolean o(String str, Object obj) {
        r b11 = b(this.f1897h);
        if (b11 != null) {
            return b11.a();
        }
        String y10 = ((h) f1889n.get()).y();
        if (obj == null) {
            return true;
        }
        t tVar = this.f1898i;
        t tVar2 = t.SHALLOW;
        if ((tVar != tVar2 || y10 == null || this.f1901l.c() <= 1) && (this.f1898i != tVar2 || y10 != null)) {
            return true;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray() || Iterable.class.isAssignableFrom(cls)) {
            return false;
        }
        return true;
    }

    public void r(String str) {
        I();
        u A = A();
        if (A != null && A.c() == a.ARRAY) {
            F();
        }
        this.f1891b.a(str);
    }

    public void s(List list) {
        this.f1897h = list;
    }

    public LinkedList t() {
        return this.f1900k;
    }

    public void u(String str) {
        I();
        if (this.f1892c) {
            F();
        }
        if (str != null) {
            w(str);
        } else {
            r("null");
        }
        this.f1891b.a(":");
        if (this.f1892c) {
            this.f1891b.a(" ");
        }
    }

    public p v() {
        return this.f1891b;
    }

    public void w(String str) {
        u A;
        I();
        if (this.f1892c && (A = A()) != null && A.c() == a.ARRAY) {
            F();
        }
        this.f1891b.a("\"");
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '\"') {
                i11 = this.f1891b.b(str, i11, i12, "\\u0022");
            } else if (charAt == '&') {
                i11 = this.f1891b.b(str, i11, i12, "\\u0026");
            } else if (charAt == '\'') {
                i11 = this.f1891b.b(str, i11, i12, "\\u0027");
            } else if (charAt == '<') {
                i11 = this.f1891b.b(str, i11, i12, "\\u003c");
            } else if (charAt == '>') {
                i11 = this.f1891b.b(str, i11, i12, "\\u003e");
            } else if (charAt == '\\') {
                i11 = this.f1891b.b(str, i11, i12, "\\\\");
            } else if (charAt == 8) {
                i11 = this.f1891b.b(str, i11, i12, "\\b");
            } else if (charAt == 12) {
                i11 = this.f1891b.b(str, i11, i12, "\\f");
            } else if (charAt == 10) {
                i11 = this.f1891b.b(str, i11, i12, "\\n");
            } else if (charAt == 13) {
                i11 = this.f1891b.b(str, i11, i12, "\\r");
            } else if (charAt == 9) {
                i11 = this.f1891b.b(str, i11, i12, "\\t");
            } else if (Character.isISOControl(charAt)) {
                i11 = this.f1891b.a(str, i11, i12) + 1;
                d(charAt);
            }
        }
        if (i11 < str.length()) {
            this.f1891b.a(str, i11, str.length());
        }
        this.f1891b.a("\"");
    }

    public q x() {
        return this.f1901l;
    }

    public String y() {
        return this.f1890a;
    }

    public f z() {
        return this.f1899j;
    }
}
