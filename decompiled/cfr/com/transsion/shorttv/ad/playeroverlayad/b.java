/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import android.view.View;
import com.transsion.shorttv.ad.playeroverlayad.e;
import kotlin.jvm.functions.Function0;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ e a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b(e e9, Function0 function0) {
        this.a = e9;
        this.b = function0;
    }

    public final void onClick(View view) {
        e e9 = this.a;
        Function0 function0 = this.b;
        e.c(e9, function0, view);
    }
}

