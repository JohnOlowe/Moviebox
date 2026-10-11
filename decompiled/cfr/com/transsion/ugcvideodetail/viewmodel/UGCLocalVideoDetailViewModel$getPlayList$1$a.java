/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCLocalVideoDetailViewModel$getPlayList$1$a
implements c {
    final /* synthetic */ UGCLocalVideoDetailViewModel a;

    UGCLocalVideoDetailViewModel$getPlayList$1$a(UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel) {
        this.a = uGCLocalVideoDetailViewModel;
    }

    public final Object a(List list2, Continuation object) {
        object = UGCLocalVideoDetailViewModel.d(this.a);
        list2 = list2 != null ? CollectionsKt.U0(list2) : null;
        ((b0)object).q(list2);
        return Unit.a;
    }
}

