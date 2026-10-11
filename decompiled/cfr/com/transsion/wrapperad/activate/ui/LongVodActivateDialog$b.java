/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.activate.ui;

import com.transsion.wrapperad.activate.ui.LongVodActivateDialog;
import lg.a;
import lg.a$a;
import zx.e;

public final class LongVodActivateDialog$b
implements e {
    final /* synthetic */ LongVodActivateDialog a;

    LongVodActivateDialog$b(LongVodActivateDialog longVodActivateDialog) {
        this.a = longVodActivateDialog;
    }

    public void a(boolean bl) {
        a$a a$a = lg.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showAd() --> onActivate{open App \u72b6\u6001\u56de\u8c03} --> isActivate = ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        a$a.g(a$a, string2, false, 2, null);
        LongVodActivateDialog.p0(this.a, bl);
        this.a.dismissAllowingStateLoss();
    }
}

