/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.view.View;
import com.transsion.commercialization.task.treasure.TreasureAdView;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ TreasureAdView a;

    public /* synthetic */ f(TreasureAdView treasureAdView) {
        this.a = treasureAdView;
    }

    public final void onClick(View view) {
        TreasureAdView.c(this.a, view);
    }
}

