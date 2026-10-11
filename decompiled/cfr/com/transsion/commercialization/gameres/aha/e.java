/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.view.View;
import com.transsion.commercialization.gameres.aha.AHAGameResView;
import mk.a;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ AHAGameResView a;
    public final /* synthetic */ a b;

    public /* synthetic */ e(AHAGameResView aHAGameResView, a a9) {
        this.a = aHAGameResView;
        this.b = a9;
    }

    public final void onClick(View view) {
        AHAGameResView aHAGameResView = this.a;
        a a9 = this.b;
        AHAGameResView.h(aHAGameResView, a9, view);
    }
}

