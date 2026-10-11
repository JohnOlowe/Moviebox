/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ ShortTvVideoSubtitleManagerImp a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ e(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Function1 function1) {
        this.a = shortTvVideoSubtitleManagerImp;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this.a;
        Function1 function1 = this.b;
        boolean bl = (Boolean)object;
        return ShortTvVideoSubtitleManagerImp.j(shortTvVideoSubtitleManagerImp, function1, bl);
    }
}

