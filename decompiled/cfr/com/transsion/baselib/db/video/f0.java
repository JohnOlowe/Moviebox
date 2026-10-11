/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.n0;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class f0
implements Function1 {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ UGCVideoDetailPlayBean b;

    public /* synthetic */ f0(n0 n02, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        this.a = n02;
        this.b = uGCVideoDetailPlayBean;
    }

    public final Object invoke(Object object) {
        n0 n02 = this.a;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.b;
        object = (b)object;
        return n0.O(n02, uGCVideoDetailPlayBean, (b)object);
    }
}

