/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import cf.f;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import java.util.List;
import ze.b;

public final class w
implements b {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ VideoPipManagerImp b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ w(boolean bl, VideoPipManagerImp videoPipManagerImp, String string2, String string3) {
        this.a = bl;
        this.b = videoPipManagerImp;
        this.c = string2;
        this.d = string3;
    }

    public final void a(f f9, List list2, boolean bl, boolean bl2) {
        boolean bl3 = this.a;
        VideoPipManagerImp videoPipManagerImp = this.b;
        String string2 = this.c;
        String string3 = this.d;
        VideoPipManagerImp.p(bl3, videoPipManagerImp, string2, string3, f9, list2, bl, bl2);
    }
}

