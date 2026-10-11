/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class u
implements Function1 {
    public final /* synthetic */ RestrictTipsDialog a;
    public final /* synthetic */ StreamDetailFragment b;

    public /* synthetic */ u(RestrictTipsDialog restrictTipsDialog, StreamDetailFragment streamDetailFragment) {
        this.a = restrictTipsDialog;
        this.b = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        RestrictTipsDialog restrictTipsDialog = this.a;
        StreamDetailFragment streamDetailFragment = this.b;
        boolean bl = (Boolean)object;
        return StreamDetailFragment.I0(restrictTipsDialog, streamDetailFragment, bl);
    }
}

