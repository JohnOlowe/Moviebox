/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.a;
import com.transsion.json.b.n;
import com.transsion.json.b.p;
import com.transsion.json.d;
import com.transsion.json.f;
import com.transsion.json.h$a;
import com.transsion.json.j;
import com.transsion.json.q;
import com.transsion.json.r;
import com.transsion.json.t;
import com.transsion.json.u;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class h {
    private static final ThreadLocal n;
    private String a;
    private com.transsion.json.p b;
    private boolean c = false;
    private final Stack d;
    private int e;
    private p f;
    private Map g;
    private List h;
    private t i;
    private f j;
    private final LinkedList k;
    private final q l;
    private boolean m;

    static {
        h$a h$a = new h$a();
        n = h$a;
    }

    public h() {
        Object object;
        Collection collection;
        this.d = collection = new Collection();
        this.e = 0;
        this.i = object = t.b;
        collection = Collections.EMPTY_SET;
        super((Set)collection);
        this.j = object;
        super();
        this.k = object;
        super();
        this.l = object;
    }

    private void I() {
        boolean bl = this.m;
        if (bl) {
            com.transsion.json.p p8 = this.b;
            String string2 = ",";
            p8.a(string2);
            bl = this.c;
            if (bl) {
                p8 = this.b;
                string2 = "\n";
                p8.a(string2);
            }
            bl = false;
            p8 = null;
            this.m = false;
        }
    }

    private void J() {
        this.m = false;
    }

    private n K() {
        Map map2 = this.g;
        q q8 = this.l;
        return (n)map2.get(q8);
    }

    public static void c() {
        n.remove();
    }

    private void d(char c9) {
        int n8;
        com.transsion.json.p p8 = this.b;
        String string2 = "\\u";
        p8.a(string2);
        p8 = null;
        for (int i8 = 0; i8 < (n8 = 4); ++i8) {
            char c10 = (0xF000 & c9) >> 12;
            com.transsion.json.p p9 = this.b;
            char[] cArray = com.transsion.json.j.f;
            c10 = cArray[c10];
            String string3 = String.valueOf(c10);
            p9.a(string3);
            c9 = (char)(c9 << n8);
        }
    }

    private n p(Object object) {
        return this.f.a(object);
    }

    public static h q() {
        return (h)n.get();
    }

    public u A() {
        Stack stack = this.d;
        boolean bl = ((AbstractCollection)stack).isEmpty();
        if (!bl) {
            return (u)this.d.peek();
        }
        return null;
    }

    public void B() {
        this.d.pop();
    }

    public void C() {
        this.J();
        int n8 = this.c;
        if (n8 != 0) {
            com.transsion.json.p p8 = this.b;
            String string2 = "\n";
            p8.a(string2);
            this.e = n8 = this.e + -4;
            this.F();
        }
        this.b.a("]");
        this.B();
    }

    public void D() {
        this.J();
        int n8 = this.c;
        if (n8 != 0) {
            com.transsion.json.p p8 = this.b;
            String string2 = "\n";
            p8.a(string2);
            this.e = n8 = this.e + -4;
            this.F();
        }
        this.b.a("}");
        this.B();
    }

    public void E() {
        this.m = true;
    }

    public void F() {
        int n8;
        for (int i8 = 0; i8 < (n8 = this.e); ++i8) {
            com.transsion.json.p p8 = this.b;
            String string2 = " ";
            p8.a(string2);
        }
    }

    public u G() {
        Object object;
        Object object2;
        this.I();
        boolean bl = this.c;
        if (bl && (object2 = this.A()) != null && (object2 = object2.c()) == (object = com.transsion.json.a.b)) {
            this.F();
        }
        object = com.transsion.json.a.b;
        object2 = new u((a)((Object)object));
        this.i((u)object2);
        object = this.b;
        String string2 = "[";
        object.a(string2);
        int n8 = this.c;
        if (n8 != 0) {
            this.e = n8 = this.e + 4;
            object = this.b;
            string2 = "\n";
            object.a(string2);
        }
        return object2;
    }

    public u H() {
        Object object;
        Object object2;
        this.I();
        boolean bl = this.c;
        if (bl && (object2 = this.A()) != null && (object2 = object2.c()) == (object = com.transsion.json.a.b)) {
            this.F();
        }
        object = com.transsion.json.a.a;
        object2 = new u((a)((Object)object));
        this.i((u)object2);
        object = this.b;
        String string2 = "{";
        object.a(string2);
        int n8 = this.c;
        if (n8 != 0) {
            this.e = n8 = this.e + 4;
            object = this.b;
            string2 = "\n";
            object.a(string2);
        }
        return object2;
    }

    public n a(d d9, Object object) {
        n n8 = this.K();
        if (n8 == null) {
            if (d9 != null) {
                n8 = d9.j();
            }
            if (n8 == null) {
                n8 = this.p(object);
            }
        }
        return n8;
    }

    protected r b(List object) {
        boolean bl;
        object = object.iterator();
        while (bl = object.hasNext()) {
            q q8;
            r r8 = (r)object.next();
            boolean bl2 = r8.b(q8 = this.l);
            if (!bl2) continue;
            return r8;
        }
        return null;
    }

    public void e(p p8) {
        this.f = p8;
    }

    public void f(f f9) {
        this.j = f9;
    }

    public void g(com.transsion.json.p p8) {
        this.b = p8;
    }

    public void h(t t8) {
        this.i = t8;
    }

    public void i(u u8) {
        this.d.push(u8);
    }

    public void j(Object object) {
        n n8 = this.K();
        if (n8 == null) {
            n8 = this.p(object);
        }
        n8.a(object);
    }

    public void k(String string2) {
        this.a = string2;
    }

    public void l(Map map2) {
        this.g = map2;
    }

    public void m(boolean bl) {
        this.c = bl;
    }

    public boolean n(d object) {
        Object object2 = this.h;
        if ((object2 = this.b((List)object2)) != null) {
            return ((r)object2).a();
        }
        object2 = ((d)object).l();
        if (object2 != null) {
            return (Boolean)object2;
        }
        object2 = ((d)object).o();
        boolean bl = (Boolean)object2;
        boolean bl2 = false;
        if (bl) {
            return false;
        }
        object2 = this.i;
        t t8 = t.b;
        boolean bl3 = true;
        if (object2 == t8) {
            boolean bl4;
            bl = ((Class)(object = ((d)object).h())).isArray();
            if (!(bl || (bl = ((Class)(object2 = Iterable.class)).isAssignableFrom((Class<?>)object)) || (bl4 = ((Class)(object2 = Map.class)).isAssignableFrom((Class<?>)object)))) {
                bl2 = bl3;
            }
            return bl2;
        }
        return bl3;
    }

    public boolean o(String clazz, Object clazz2) {
        boolean bl;
        boolean bl2;
        int n8;
        t t8;
        Object object;
        clazz = this.h;
        if ((clazz = this.b((List)((Object)clazz))) != null) {
            return ((r)((Object)clazz)).a();
        }
        clazz = ((h)n.get()).y();
        int n9 = 1;
        if (clazz2 != null && ((object = this.i) == (t8 = t.b) && clazz != null && (n8 = ((q)(object = this.l)).c()) > n9 || (object = this.i) == t8 && clazz == null) && ((bl2 = (clazz = clazz2.getClass()).isArray()) || (bl = (clazz2 = Iterable.class).isAssignableFrom(clazz)))) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public void r(String string2) {
        a a9;
        this.I();
        Object object = this.A();
        if (object != null && (object = object.c()) == (a9 = com.transsion.json.a.b)) {
            this.F();
        }
        this.b.a(string2);
    }

    public void s(List list2) {
        this.h = list2;
    }

    public LinkedList t() {
        return this.k;
    }

    public void u(String object) {
        this.I();
        boolean bl = this.c;
        if (bl) {
            this.F();
        }
        if (object != null) {
            this.w((String)object);
        } else {
            object = "null";
            this.r((String)object);
        }
        object = this.b;
        String string2 = ":";
        object.a(string2);
        boolean bl2 = this.c;
        if (bl2) {
            object = this.b;
            string2 = " ";
            object.a(string2);
        }
    }

    public com.transsion.json.p v() {
        return this.b;
    }

    public void w(String string2) {
        int n8;
        Object object;
        Object object2;
        this.I();
        int n9 = this.c;
        if (n9 != 0 && (object2 = this.A()) != null && (object2 = ((u)object2).c()) == (object = com.transsion.json.a.b)) {
            this.F();
        }
        object2 = this.b;
        object = "\"";
        object2.a((String)object);
        n9 = string2.length();
        int n10 = 0;
        for (n8 = 0; n8 < n9; ++n8) {
            Object object3;
            com.transsion.json.p p8;
            int n11;
            int n12 = string2.charAt(n8);
            if (n12 == (n11 = 34)) {
                p8 = this.b;
                object3 = "\\u0022";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 38;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\u0026";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 39;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\u0027";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 60;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\u003c";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 62;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\u003e";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 92;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\\\";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 8;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\b";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 12;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\f";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 10;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\n";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 13;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\r";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = 9;
            if (n12 == n11) {
                p8 = this.b;
                object3 = "\\t";
                n10 = p8.b(string2, n10, n8, (String)object3);
                continue;
            }
            n11 = Character.isISOControl((char)n12) ? 1 : 0;
            if (n11 == 0) continue;
            object3 = this.b;
            n10 = object3.a(string2, n10, n8) + 1;
            this.d((char)n12);
        }
        n9 = string2.length();
        if (n10 < n9) {
            object2 = this.b;
            n8 = string2.length();
            object2.a(string2, n10, n8);
        }
        this.b.a((String)object);
    }

    public q x() {
        return this.l;
    }

    public String y() {
        return this.a;
    }

    public f z() {
        return this.j;
    }
}

