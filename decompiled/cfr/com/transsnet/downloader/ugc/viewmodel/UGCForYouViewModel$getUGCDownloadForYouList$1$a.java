/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCForYouViewModel$getUGCDownloadForYouList$1$a
implements c {
    final /* synthetic */ UGCForYouViewModel a;

    UGCForYouViewModel$getUGCDownloadForYouList$1$a(UGCForYouViewModel uGCForYouViewModel) {
        this.a = uGCForYouViewModel;
    }

    public final Object a(UGCContentList uGCContentList, Continuation object) {
        if (uGCContentList != null && (object = uGCContentList.getPager()) != null && (object = ((Pager)object).getNextPage()) != null) {
            UGCForYouViewModel uGCForYouViewModel = this.a;
            uGCForYouViewModel.k((String)object);
        }
        UGCForYouViewModel.e(this.a).q(uGCContentList);
        return Unit.a;
    }
}

