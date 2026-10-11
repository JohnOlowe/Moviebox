/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1$a
implements c {
    final /* synthetic */ DownloadResourcesDetectorViewModel a;

    DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1$a(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        this.a = downloadResourcesDetectorViewModel;
    }

    public final Object a(DubsInfoData dubsInfoData, Continuation continuation) {
        this.a.n().q(dubsInfoData);
        return Unit.a;
    }
}

