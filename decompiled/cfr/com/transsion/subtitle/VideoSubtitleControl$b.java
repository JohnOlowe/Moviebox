/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.a;
import hu.c;
import hu.c$a;
import kotlin.jvm.internal.Intrinsics;

public final class VideoSubtitleControl$b
implements c {
    final /* synthetic */ VideoSubtitleControl a;

    VideoSubtitleControl$b(VideoSubtitleControl videoSubtitleControl) {
        this.a = videoSubtitleControl;
    }

    public void J(boolean bl, DownloadBean object) {
        Object object2;
        Intrinsics.h(object, "bean");
        object = ((DownloadBean)object).getResourceId();
        Object object3 = VideoSubtitleControl.j(this.a);
        object3 = object3 != null ? ((DownloadBean)object3).getResourceId() : null;
        boolean bl2 = Intrinsics.c(object, object3);
        if (!bl2) {
            return;
        }
        if (bl && (bl = (object2 = VideoSubtitleControl.p(this.a)).isEmpty())) {
            object2 = com.transsion.subtitle.a.a;
            object = this.a.getClass().getSimpleName();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" --> -------- \u68c0\u6d4b\u5230\u6709\u5b57\u5e55\u4f46\u662f\u5728\u4e0b\u8f7d\u4e2d");
            object = ((StringBuilder)object3).toString();
            ((a)object2).a((String)object);
        }
    }

    public void g(eu.a a9) {
        c$a.b(this, a9);
    }
}

