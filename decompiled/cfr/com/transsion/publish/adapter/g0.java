/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.k0;
import com.transsion.publish.adapter.m0;
import com.transsion.publish.api.VsMediaInfo;
import kotlin.jvm.functions.Function1;

public final class g0
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k0 d;
    public final /* synthetic */ m0 e;
    public final /* synthetic */ VsMediaInfo f;

    public /* synthetic */ g0(boolean bl, boolean bl2, boolean bl3, k0 k02, m0 m02, VsMediaInfo vsMediaInfo) {
        this.a = bl;
        this.b = bl2;
        this.c = bl3;
        this.d = k02;
        this.e = m02;
        this.f = vsMediaInfo;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        boolean bl2 = this.b;
        boolean bl3 = this.c;
        k0 k02 = this.d;
        m0 m02 = this.e;
        VsMediaInfo vsMediaInfo = this.f;
        Object object2 = object;
        object2 = (View)object;
        return k0.g(bl, bl2, bl3, k02, m02, vsMediaInfo, (View)object2);
    }
}

