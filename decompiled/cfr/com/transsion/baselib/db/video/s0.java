/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class s0
implements Function1 {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ VideoDetailPlayBean b;

    public /* synthetic */ s0(d1 d12, VideoDetailPlayBean videoDetailPlayBean) {
        this.a = d12;
        this.b = videoDetailPlayBean;
    }

    public final Object invoke(Object object) {
        d1 d12 = this.a;
        VideoDetailPlayBean videoDetailPlayBean = this.b;
        object = (b)object;
        return d1.t(d12, videoDetailPlayBean, (b)object);
    }
}

