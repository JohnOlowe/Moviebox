/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.view.View;
import com.transsion.commercialization.gameres.ps.PSGameResView;
import mk.a;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ PSGameResView a;
    public final /* synthetic */ a b;

    public /* synthetic */ c(PSGameResView pSGameResView, a a9) {
        this.a = pSGameResView;
        this.b = a9;
    }

    public final void onClick(View view) {
        PSGameResView pSGameResView = this.a;
        a a9 = this.b;
        PSGameResView.h(pSGameResView, a9, view);
    }
}

