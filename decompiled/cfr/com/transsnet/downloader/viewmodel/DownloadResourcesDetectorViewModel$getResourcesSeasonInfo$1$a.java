/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1$a
implements c {
    final /* synthetic */ DownloadResourcesDetectorViewModel a;

    DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1$a(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        this.a = downloadResourcesDetectorViewModel;
    }

    public final Object a(ResourcesSeasonList resourcesSeasonList, Continuation continuation) {
        this.a.y().q(resourcesSeasonList);
        return Unit.a;
    }
}

