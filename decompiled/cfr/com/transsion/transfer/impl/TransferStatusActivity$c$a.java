/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.transfer.impl.TransferStatusActivity;
import gv.b;

public final class TransferStatusActivity$c$a
extends f {
    final /* synthetic */ TransferStatusActivity e;
    final /* synthetic */ int f;

    TransferStatusActivity$c$a(TransferStatusActivity transferStatusActivity, int n8) {
        this.e = transferStatusActivity;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View view) {
        view = ((b)this.e.getMViewBinding()).m;
        int n8 = this.f;
        ((ViewPager2)view).setCurrentItem(n8, true);
    }
}

