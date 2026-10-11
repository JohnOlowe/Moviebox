/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import android.widget.TextView;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.e;
import kotlin.jvm.functions.Function0;

public final class e$a
extends e7.e {
    final /* synthetic */ e f;
    final /* synthetic */ ShortTvPlayerOverlayAdContainer g;
    final /* synthetic */ Function0 h;

    e$a(e e9, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, Function0 function0, long l8) {
        this.f = e9;
        this.g = shortTvPlayerOverlayAdContainer;
        this.h = function0;
        super(l8, 1000L);
    }

    public void e() {
        e e9 = this.f;
        Function0 function0 = this.h;
        e.e(e9, function0);
    }

    public void f(long l8) {
        float f9 = l8;
        float f10 = 1000.0f;
        double d9 = Math.ceil(f9 / f10);
        f9 = (float)d9;
        l8 = (long)f9;
        Object object = this.f;
        Comparable<Long> comparable = l8;
        e.d((e)object, (Long)comparable);
        object = this.g.getCountdownView();
        if (object != null) {
            comparable = new Comparable<Long>();
            ((StringBuilder)comparable).append(l8);
            ((StringBuilder)comparable).append("s");
            String string2 = ((StringBuilder)comparable).toString();
            ((TextView)object).setText(string2);
        }
    }
}

