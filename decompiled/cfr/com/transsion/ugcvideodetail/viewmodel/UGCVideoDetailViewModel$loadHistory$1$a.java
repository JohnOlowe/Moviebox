/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCVideoDetailViewModel$loadHistory$1$a
implements c {
    final /* synthetic */ UGCVideoDetailViewModel a;

    UGCVideoDetailViewModel$loadHistory$1$a(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        this.a = uGCVideoDetailViewModel;
    }

    public final Object a(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        this.a.Y().q(uGCVideoDetailPlayBean);
        this.a.H().q(uGCVideoDetailPlayBean);
        return Unit.a;
    }
}

