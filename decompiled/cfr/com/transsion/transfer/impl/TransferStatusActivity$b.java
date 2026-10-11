/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.transfer.impl.TransferReceivedFragment;
import com.transsion.transfer.impl.TransferSentFragment;
import com.transsion.transfer.impl.TransferStatusActivity;
import gv.b;

public final class TransferStatusActivity$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ TransferStatusActivity a;

    TransferStatusActivity$b(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        ((b)this.a.getMViewBinding()).f.onPageScrollStateChanged(n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        ((b)this.a.getMViewBinding()).f.onPageScrolled(n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        ((b)this.a.getMViewBinding()).f.onPageSelected(n8);
        TransferStatusActivity transferStatusActivity = this.a;
        TransferStatusActivity.J0(transferStatusActivity, n8);
        if (n8 == 0) {
            TransferReceivedFragment transferReceivedFragment = TransferStatusActivity.A0(this.a);
            if (transferReceivedFragment != null) {
                transferReceivedFragment.u0();
            }
        } else {
            TransferSentFragment transferSentFragment = TransferStatusActivity.B0(this.a);
            if (transferSentFragment != null) {
                transferSentFragment.p0();
            }
        }
    }
}

