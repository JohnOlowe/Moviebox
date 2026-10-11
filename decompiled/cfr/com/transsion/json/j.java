/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.b.p;
import com.transsion.json.h;
import com.transsion.json.r;
import com.transsion.json.s;
import com.transsion.json.t;
import com.transsion.json.w;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class j {
    public static final char[] f = "0123456789ABCDEF".toCharArray();
    private final p a;
    private final Map b;
    private final List c;
    private boolean d;
    private String e;

    public j() {
        Serializable serializable;
        this.b = serializable = new Serializable();
        this.c = serializable;
        p p8 = w.a();
        super(p8);
        this.a = serializable;
    }

    public j a(boolean bl) {
        this.d = bl;
        return this;
    }

    public j b(String ... stringArray) {
        for (String string2 : stringArray) {
            this.e(string2);
        }
        return this;
    }

    public String c(Object object) {
        t t8 = t.b;
        StringBuilder stringBuilder = new StringBuilder();
        s s8 = new s(stringBuilder);
        return this.d(object, t8, s8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected String d(Object object, t object2, com.transsion.json.p object3) {
        Throwable throwable2;
        block4: {
            h h9;
            block3: {
                block2: {
                    h9 = h.q();
                    String string2 = this.e;
                    h9.k(string2);
                    boolean bl = this.d;
                    h9.m(bl);
                    h9.g((com.transsion.json.p)object3);
                    h9.h((t)((Object)object2));
                    object2 = this.a;
                    h9.e((p)object2);
                    object2 = this.b;
                    h9.l((Map)object2);
                    object2 = this.c;
                    h9.s((List)object2);
                    try {
                        boolean bl2;
                        object2 = h9.y();
                        if (object2 == null || (bl2 = ((String)(object3 = ((String)object2).trim())).equals(string2 = ""))) break block2;
                        h9.H();
                        h9.u((String)object2);
                        h9.j(object);
                        h9.D();
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                h9.j(object);
            }
            object = h9.v();
            object = object.toString();
            h.c();
            return object;
        }
        h.c();
        throw throwable2;
    }

    protected void e(String string2) {
        boolean bl;
        Object object;
        r r8;
        int n8 = string2.lastIndexOf(46);
        if (n8 > 0 && (n8 = (int)((r8 = new r((String)(object = string2.substring(0, n8)), bl = true)).c() ? 1 : 0)) == 0) {
            object = this.c;
            object.add(r8);
        }
        object = this.c;
        r8 = new r(string2, false);
        object.add(r8);
    }
}

