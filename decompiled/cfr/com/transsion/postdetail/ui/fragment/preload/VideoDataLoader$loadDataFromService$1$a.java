/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import qm.b;

final class VideoDataLoader$loadDataFromService$1$a
implements c {
    final /* synthetic */ VideoDataLoader a;

    VideoDataLoader$loadDataFromService$1$a(VideoDataLoader videoDataLoader) {
        this.a = videoDataLoader;
    }

    public final Object a(PostSubjectBean object, Continuation object2) {
        if (object == null) {
            object = this.a;
            object2 = null;
            ((b)object).c(null);
        } else {
            object2 = this.a;
            ((b)object2).d(object);
        }
        return Unit.a;
    }
}

