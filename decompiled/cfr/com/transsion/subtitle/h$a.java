/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.subtitle.VideoSubtitleManagerImp;
import com.transsion.subtitle.g;
import com.transsion.subtitle.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

public final class h$a {
    static final /* synthetic */ h$a a;
    private static final Lazy b;

    static {
        Object object = new h$a();
        a = object;
        object = new g();
        b = LazyKt.b((Function0)object);
    }

    private h$a() {
    }

    public static /* synthetic */ VideoSubtitleManagerImp a() {
        return h$a.c();
    }

    private static final VideoSubtitleManagerImp c() {
        VideoSubtitleManagerImp videoSubtitleManagerImp = new VideoSubtitleManagerImp();
        return videoSubtitleManagerImp;
    }

    public final h b() {
        return (h)b.getValue();
    }
}

