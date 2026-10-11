/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.ad.bidding.base.r;

public final class q
implements Runnable {
    public final /* synthetic */ AppCompatTextView a;

    public /* synthetic */ q(AppCompatTextView appCompatTextView) {
        this.a = appCompatTextView;
    }

    public final void run() {
        r.a(this.a);
    }
}

