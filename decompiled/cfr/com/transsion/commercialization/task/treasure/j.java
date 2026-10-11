/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.view.View;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.memberapi.PayModule;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ TreasureStyleADialog a;
    public final /* synthetic */ PayModule b;

    public /* synthetic */ j(TreasureStyleADialog treasureStyleADialog, PayModule payModule) {
        this.a = treasureStyleADialog;
        this.b = payModule;
    }

    public final void onClick(View view) {
        TreasureStyleADialog treasureStyleADialog = this.a;
        PayModule payModule = this.b;
        TreasureStyleADialog.p0(treasureStyleADialog, payModule, view);
    }
}

