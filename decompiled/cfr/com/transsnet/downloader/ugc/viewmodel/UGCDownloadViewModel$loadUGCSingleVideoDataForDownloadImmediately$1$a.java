/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadList;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$a
implements c {
    final /* synthetic */ UGCDownloadViewModel a;

    UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$a(UGCDownloadViewModel uGCDownloadViewModel) {
        this.a = uGCDownloadViewModel;
    }

    public final Object a(BaseDto object, Continuation arrayList) {
        boolean bl;
        object = object != null ? (UGCVideoDownloadList)((BaseDto)object).getData() : null;
        if (object == null || (object = ((UGCVideoDownloadList)object).getItems()) == null) {
            object = CollectionsKt.l();
        }
        object = (Iterable)object;
        arrayList = new ArrayList();
        object = object.iterator();
        while (bl = object.hasNext()) {
            boolean bl2;
            Object t8 = object.next();
            Object object2 = t8;
            object2 = ((UGCVideoDownload)t8).getResources();
            if (object2 != null && !(bl2 = object2.isEmpty())) {
                bl2 = false;
                object2 = null;
            } else {
                bl2 = true;
            }
            if (bl2) continue;
            arrayList.add(t8);
        }
        object = (UGCVideoDownload)CollectionsKt.k0(arrayList);
        UGCDownloadViewModel.j(this.a).q(object);
        return Unit.a;
    }
}

