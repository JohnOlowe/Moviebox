/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import ok.b;
import ok.c;

public final class TreasureStyleADialog$typeMember$1$1$1$1$a
implements zm.b {
    final /* synthetic */ TreasureStyleADialog a;

    TreasureStyleADialog$typeMember$1$1$1$1$a(TreasureStyleADialog treasureStyleADialog) {
        this.a = treasureStyleADialog;
    }

    public void a() {
        c c9 = c.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> typeMember() --> \u5f00\u901a\u4f1a\u5458\u5931\u8d25");
        string2 = stringBuilder.toString();
        c9.a(string2);
    }

    public void onSuccess() {
        b b9 = TreasureStyleADialog.s0(this.a);
        if (b9 != null) {
            b9.onSuccess();
        }
        this.a.dismissAllowingStateLoss();
    }
}

