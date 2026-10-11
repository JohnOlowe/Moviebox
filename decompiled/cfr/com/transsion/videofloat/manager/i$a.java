/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.videofloat.manager.a0;
import com.transsion.videofloat.manager.i;
import sx.a;

public final class i$a
implements a {
    final /* synthetic */ a a;
    final /* synthetic */ i b;

    i$a(a a9, i i8) {
        this.a = a9;
        this.b = i8;
    }

    public boolean a(px.a a9) {
        boolean bl;
        a a10 = this.a;
        if (a10 != null) {
            bl = a10.a(a9);
        } else {
            bl = false;
            a9 = null;
        }
        return bl;
    }

    public void b(px.a a9) {
        Object object;
        if (a9 != null) {
            object = this.b;
            String string2 = a9.r();
            Object object2 = a9.v();
            object2 = object2 != null ? ((UGCVideo)object2).getUgcVideoId() : null;
            String string3 = a9.h();
            String string4 = a9.e();
            i.k((i)object, string2, (String)object2, string3, string4);
        }
        if ((object = this.a) != null) {
            object.b(a9);
        }
    }

    public void c(px.a object) {
        i.l(this.b, false);
        Object object2 = this.a;
        if (object2 != null) {
            object2.c((px.a)object);
        }
        object2 = this.b;
        i.m((i)object2, null);
        if (object != null && (object = ((px.a)object).k()) != null) {
            object2 = a0.a;
            ((a0)object2).e((String)object);
        }
    }
}

