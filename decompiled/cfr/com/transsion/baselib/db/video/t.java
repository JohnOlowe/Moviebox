/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCCollectionVideoGroup;
import com.transsion.baselib.db.video.u;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class t
implements Function1 {
    public final /* synthetic */ u a;
    public final /* synthetic */ UGCCollectionVideoGroup b;

    public /* synthetic */ t(u u8, UGCCollectionVideoGroup uGCCollectionVideoGroup) {
        this.a = u8;
        this.b = uGCCollectionVideoGroup;
    }

    public final Object invoke(Object object) {
        u u8 = this.a;
        UGCCollectionVideoGroup uGCCollectionVideoGroup = this.b;
        object = (b)object;
        return u.f(u8, uGCCollectionVideoGroup, (b)object);
    }
}

