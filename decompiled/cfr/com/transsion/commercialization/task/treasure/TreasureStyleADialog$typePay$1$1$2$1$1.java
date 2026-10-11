/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import androidx.lifecycle.v;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog$typePay$1$1$2$1$1$success$1;
import com.transsion.payment.lib.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import ok.c;

public final class TreasureStyleADialog$typePay$1$1$2$1$1
implements b {
    final /* synthetic */ TreasureStyleADialog a;

    TreasureStyleADialog$typePay$1$1$2$1$1(TreasureStyleADialog treasureStyleADialog) {
        this.a = treasureStyleADialog;
    }

    public void a(Integer object, String string2, boolean bl, String string3) {
        c c9 = c.a;
        string3 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> error(\u652f\u4ed8\u5931\u8d25) --> Payment failed ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        c9.a((String)object);
    }

    public void b(boolean bl) {
    }

    public void c(int n8, String string2, String string3) {
        Intrinsics.h(string2, "balance");
        Object object = c.a;
        string2 = this.a.getClassTag();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" --> success(\u652f\u4ed8\u6210\u529f) --> 1.\u6fc0\u52b1\u4efb\u52a1\u5b8c\u6210 -- 2. \u652f\u4ed8\u6210\u529f\uff0c\u8bf7\u6c42\u5927\u8f6c\u76d8\u4fe1\u606f");
        string2 = ((StringBuilder)object2).toString();
        ((c)object).a(string2);
        object = TreasureStyleADialog.s0(this.a);
        if (object != null) {
            object.onSuccess();
        }
        object2 = v.a(this.a);
        object = this.a;
        TreasureStyleADialog$typePay$1$1$2$1$1$success$1 treasureStyleADialog$typePay$1$1$2$1$1$success$1 = new TreasureStyleADialog$typePay$1$1$2$1$1$success$1(string3, (TreasureStyleADialog)object, null);
        i.d((n0)object2, null, null, treasureStyleADialog$typePay$1$1$2$1$1$success$1, 3, null);
    }
}

