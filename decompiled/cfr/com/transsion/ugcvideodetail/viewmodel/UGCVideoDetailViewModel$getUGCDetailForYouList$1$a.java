/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCVideoDetailViewModel$getUGCDetailForYouList$1$a
implements c {
    final /* synthetic */ UGCVideoDetailViewModel a;

    UGCVideoDetailViewModel$getUGCDetailForYouList$1$a(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        this.a = uGCVideoDetailViewModel;
    }

    public final Object a(UGCContentList uGCContentList, Continuation object) {
        if (uGCContentList != null && (object = uGCContentList.getPager()) != null && (object = ((Pager)object).getNextPage()) != null) {
            UGCVideoDetailViewModel uGCVideoDetailViewModel = this.a;
            UGCVideoDetailViewModel.s(uGCVideoDetailViewModel, (String)object);
        }
        UGCVideoDetailViewModel.k(this.a).q(uGCContentList);
        return Unit.a;
    }
}

