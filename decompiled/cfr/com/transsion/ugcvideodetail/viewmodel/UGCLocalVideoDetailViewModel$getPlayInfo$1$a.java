/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCLocalVideoDetailViewModel$getPlayInfo$1$a
implements c {
    final /* synthetic */ UGCLocalVideoDetailViewModel a;

    UGCLocalVideoDetailViewModel$getPlayInfo$1$a(UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel) {
        this.a = uGCLocalVideoDetailViewModel;
    }

    public final Object a(DownloadBean downloadBean, Continuation continuation) {
        this.a.i().q(downloadBean);
        return Unit.a;
    }
}

