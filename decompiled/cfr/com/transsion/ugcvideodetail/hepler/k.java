/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager;
import go.a;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ a a;
    public final /* synthetic */ px.a b;
    public final /* synthetic */ a c;

    public /* synthetic */ k(a a9, px.a a10, a a11) {
        this.a = a9;
        this.b = a10;
        this.c = a11;
    }

    public final Object invoke(Object object) {
        a a9 = this.a;
        px.a a10 = this.b;
        a a11 = this.c;
        object = (UGCVideoPlayInfo)object;
        return UGCVideoFloatManager.d(a9, a10, a11, (UGCVideoPlayInfo)object);
    }
}

