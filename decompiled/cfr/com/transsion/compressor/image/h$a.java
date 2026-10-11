/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.content.Context;
import com.transsion.compressor.image.a;
import com.transsion.compressor.image.e;
import com.transsion.compressor.image.f;
import com.transsion.compressor.image.h;
import com.transsion.compressor.image.h$a$a;
import com.transsion.compressor.image.j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class h$a {
    private final Context a;
    private String b;
    private boolean c;
    private int d = 100;
    private e e;
    private a f;
    private final List g;

    h$a(Context arrayList) {
        this.a = arrayList;
        this.g = arrayList = new ArrayList();
    }

    static /* bridge */ /* synthetic */ boolean a(h$a h$a) {
        return h$a.c;
    }

    static /* bridge */ /* synthetic */ e b(h$a h$a) {
        return h$a.e;
    }

    static /* bridge */ /* synthetic */ a c(h$a h$a) {
        return h$a.f;
    }

    static /* bridge */ /* synthetic */ int d(h$a h$a) {
        return h$a.d;
    }

    static /* bridge */ /* synthetic */ f e(h$a h$a) {
        h$a.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ List f(h$a h$a) {
        return h$a.g;
    }

    static /* bridge */ /* synthetic */ String g(h$a h$a) {
        return h$a.b;
    }

    private h h() {
        h h9 = new h(this, null);
        return h9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void i() {
        Object object;
        block8: {
            try {
                object = this.a;
            }
            catch (Exception exception) {
                return;
            }
            object = j.e((Context)object);
            if (object == null) break block8;
            object = ((File)object).getAbsolutePath();
            this.b = object;
        }
        String string2 = this.b;
        object = new File(string2);
        j.d((File)object);
    }

    public h$a j(a a9) {
        this.f = a9;
        return this;
    }

    public void k() {
        h h9 = this.h();
        Context context = this.a;
        h.b(h9, context);
    }

    public h$a l(String string2) {
        List list2 = this.g;
        h$a$a h$a$a = new h$a$a(this, string2);
        list2.add(h$a$a);
        return this;
    }

    public h$a m(e e9) {
        this.e = e9;
        return this;
    }
}

