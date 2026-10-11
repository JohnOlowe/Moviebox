/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class VideoImmersiveDataLoader$loadDataFromService$1$a
implements c {
    final /* synthetic */ VideoImmersiveDataLoader a;

    VideoImmersiveDataLoader$loadDataFromService$1$a(VideoImmersiveDataLoader videoImmersiveDataLoader) {
        this.a = videoImmersiveDataLoader;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation continuation) {
        this.a.d(postSubjectBean);
        return Unit.a;
    }
}

