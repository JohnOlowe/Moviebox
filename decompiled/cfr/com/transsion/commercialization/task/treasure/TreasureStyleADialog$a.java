/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.commercialization.task.treasure.c;
import ok.b;

public final class TreasureStyleADialog$a
implements c {
    final /* synthetic */ TreasureStyleADialog a;

    TreasureStyleADialog$a(TreasureStyleADialog treasureStyleADialog) {
        this.a = treasureStyleADialog;
    }

    public void a() {
        b b9 = TreasureStyleADialog.s0(this.a);
        if (b9 != null) {
            b9.onSuccess();
        }
        this.a.dismissAllowingStateLoss();
        TreasureStyleADialog.r0(this.a, "typeAdInstall");
    }

    public void b() {
        TreasureStyleADialog.r0(this.a, "typeAdChange");
    }
}

