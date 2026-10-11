/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCImmVideoDetailViewModel$loadImmHistory$1$a
implements c {
    final /* synthetic */ UGCImmVideoDetailViewModel a;
    final /* synthetic */ boolean b;

    UGCImmVideoDetailViewModel$loadImmHistory$1$a(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, boolean bl) {
        this.a = uGCImmVideoDetailViewModel;
        this.b = bl;
    }

    public final Object a(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation object) {
        object = this.a;
        boolean bl = this.b;
        ((UGCImmVideoDetailViewModel)object).c1(bl);
        this.a.Y().q(uGCVideoDetailPlayBean);
        this.a.H().q(uGCVideoDetailPlayBean);
        return Unit.a;
    }
}

