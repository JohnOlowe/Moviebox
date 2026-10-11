/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class VideoImmersiveDataLoaderV2$loadDataFromService$1$a
implements c {
    final /* synthetic */ VideoImmersiveDataLoaderV2 a;

    VideoImmersiveDataLoaderV2$loadDataFromService$1$a(VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2) {
        this.a = videoImmersiveDataLoaderV2;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation continuation) {
        this.a.d(postSubjectBean);
        return Unit.a;
    }
}

