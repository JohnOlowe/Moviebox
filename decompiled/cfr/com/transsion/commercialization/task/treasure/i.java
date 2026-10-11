/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.transsion.commercialization.task.treasure.TreasureAdView;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ TreasureAdView a;
    public final /* synthetic */ TreasureStyleADialog b;

    public /* synthetic */ i(TreasureAdView treasureAdView, TreasureStyleADialog treasureStyleADialog) {
        this.a = treasureAdView;
        this.b = treasureStyleADialog;
    }

    public final Object invoke(Object object) {
        TreasureAdView treasureAdView = this.a;
        TreasureStyleADialog treasureStyleADialog = this.b;
        boolean bl = (Boolean)object;
        return TreasureStyleADialog.o0(treasureAdView, treasureStyleADialog, bl);
    }
}

