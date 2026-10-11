/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.view.View;
import com.transsion.commercialization.task.treasure.TreasureAdView;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ TreasureAdView a;

    public /* synthetic */ e(TreasureAdView treasureAdView) {
        this.a = treasureAdView;
    }

    public final void onClick(View view) {
        TreasureAdView.b(this.a, view);
    }
}

