/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import com.transsion.shorttv.subtitle.manager.a;
import com.transsion.shorttv.subtitle.manager.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

public final class b$a {
    static final /* synthetic */ b$a a;
    private static final Lazy b;

    static {
        Object object = new b$a();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private b$a() {
    }

    public static /* synthetic */ ShortTvVideoSubtitleManagerImp a() {
        return b$a.c();
    }

    private static final ShortTvVideoSubtitleManagerImp c() {
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = new ShortTvVideoSubtitleManagerImp();
        return shortTvVideoSubtitleManagerImp;
    }

    public final b b() {
        return (b)b.getValue();
    }
}

