/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.log;

import com.transsion.core.log.ObjectLogUtils;

public class ObjectLogUtils$a {
    private boolean a = false;
    private boolean b;
    private String c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private int h;
    private int i;
    private String j;
    private String k;

    public ObjectLogUtils$a() {
        int n8;
        boolean bl;
        this.b = bl = true;
        this.c = null;
        this.d = bl;
        this.e = bl;
        this.f = false;
        this.g = bl;
        this.h = n8 = 2;
        this.i = n8;
    }

    static /* synthetic */ int a(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.i;
    }

    static /* synthetic */ boolean b(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.d;
    }

    static /* synthetic */ boolean c(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.e;
    }

    static /* synthetic */ boolean d(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.g;
    }

    static /* synthetic */ String e(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.j;
    }

    static /* synthetic */ String f(ObjectLogUtils$a objectLogUtils$a, String string2) {
        objectLogUtils$a.j = string2;
        return string2;
    }

    static /* synthetic */ String g(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.k;
    }

    static /* synthetic */ String h(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.c;
    }

    static /* synthetic */ boolean i(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.a;
    }

    static /* synthetic */ boolean j(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.b;
    }

    static /* synthetic */ boolean k(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.f;
    }

    static /* synthetic */ int l(ObjectLogUtils$a objectLogUtils$a) {
        return objectLogUtils$a.h;
    }

    public ObjectLogUtils m() {
        ObjectLogUtils objectLogUtils = new ObjectLogUtils(this, null);
        return objectLogUtils;
    }

    public ObjectLogUtils$a n(boolean bl) {
        this.g = bl;
        return this;
    }

    public ObjectLogUtils$a o(boolean bl) {
        this.b = bl;
        return this;
    }

    public ObjectLogUtils$a p(String string2) {
        boolean bl = ObjectLogUtils.a(string2);
        if (bl) {
            boolean bl2;
            this.c = string2 = "";
            this.d = bl2 = true;
        } else {
            this.c = string2;
            boolean bl3 = false;
            string2 = null;
            this.d = false;
        }
        return this;
    }

    public ObjectLogUtils$a q(boolean bl) {
        this.e = bl;
        return this;
    }

    public ObjectLogUtils$a r(boolean bl) {
        this.a = bl;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("switch: ");
        boolean c9 = this.a;
        stringBuilder.append(c9);
        Object object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("console: ");
        boolean bl = this.b;
        stringBuilder.append(bl);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        object = "tag: ";
        stringBuilder.append((String)object);
        boolean bl2 = this.d;
        object = bl2 ? "null" : this.c;
        stringBuilder.append((String)object);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("head: ");
        boolean bl3 = this.e;
        stringBuilder.append(bl3);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("file: ");
        boolean bl4 = this.f;
        stringBuilder.append(bl4);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("dir: ");
        object = this.k;
        if (object == null) {
            object = this.j;
        }
        stringBuilder.append((String)object);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("border: ");
        boolean bl5 = this.g;
        stringBuilder.append(bl5);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("consoleFilter: ");
        object = ObjectLogUtils.c();
        int n8 = this.h + -2;
        Object object2 = object[n8];
        stringBuilder.append((char)object2);
        object = ObjectLogUtils.b();
        stringBuilder.append((String)object);
        stringBuilder.append("fileFilter: ");
        object = ObjectLogUtils.c();
        n8 = this.i + -2;
        Object object3 = object[n8];
        stringBuilder.append((char)object3);
        return stringBuilder.toString();
    }
}

