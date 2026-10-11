/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import kotlin.jvm.functions.Function1;

public final class i6
implements Function1 {
    public final /* synthetic */ VideoFragment a;

    public /* synthetic */ i6(VideoFragment videoFragment) {
        this.a = videoFragment;
    }

    public final Object invoke(Object object) {
        VideoFragment videoFragment = this.a;
        object = (PostSubjectBean)object;
        return VideoFragment.d0(videoFragment, (PostSubjectBean)object);
    }
}

