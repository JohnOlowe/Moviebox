/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.activate.ui;

import com.transsion.wrapperad.activate.ui.LongVodActivateDialog;
import lg.a;
import lg.a$a;
import zm.b;

public final class LongVodActivateDialog$a
implements b {
    final /* synthetic */ LongVodActivateDialog a;

    LongVodActivateDialog$a(LongVodActivateDialog longVodActivateDialog) {
        this.a = longVodActivateDialog;
    }

    public void a() {
        a$a a$a = lg.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onResolutionTipFailed() --> onFailed() --> \u5f00\u901a\u4f1a\u5458\u5931\u8d25");
        string2 = stringBuilder.toString();
        a$a.g(a$a, string2, false, 2, null);
    }

    public void onSuccess() {
        LongVodActivateDialog.p0(this.a, true);
        this.a.dismissAllowingStateLoss();
    }
}

