/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.tn.lib.view.indicator.BaseIndicator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.TransferGuideDialog;
import py.o;

public final class TransferGuideDialog$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ TransferGuideDialog a;

    TransferGuideDialog$c(TransferGuideDialog transferGuideDialog) {
        this.a = transferGuideDialog;
    }

    public void onPageSelected(int n8) {
        int n9;
        int n10;
        Integer[] integerArray;
        super.onPageSelected(n8);
        Object object = TransferGuideDialog.q0(this.a);
        if (object != null && (object = ((o)object).b) != null) {
            integerArray = this.a;
            Integer n11 = TransferGuideDialog.r0((TransferGuideDialog)integerArray)[n8];
            n10 = n11;
            integerArray = integerArray.getString(n10);
            ((TextView)object).setText((CharSequence)integerArray);
        }
        if (n8 == (n9 = ((Integer[])(object = TransferGuideDialog.s0(this.a))).length + -1)) {
            object = TransferGuideDialog.q0(this.a);
            if (object != null && (object = ((o)object).f) != null) {
                integerArray = this.a;
                n10 = R$string.download_tab_transfer_tips_get;
                integerArray = integerArray.getString(n10);
                ((TextView)object).setText((CharSequence)integerArray);
            }
        } else {
            object = TransferGuideDialog.q0(this.a);
            if (object != null && (object = ((o)object).f) != null) {
                integerArray = this.a;
                n10 = R$string.download_tab_transfer_tips_next;
                integerArray = integerArray.getString(n10);
                ((TextView)object).setText((CharSequence)integerArray);
            }
        }
        if ((object = TransferGuideDialog.q0(this.a)) != null && (object = ((o)object).d) != null) {
            integerArray = TransferGuideDialog.s0(this.a);
            int n12 = integerArray.length;
            ((BaseIndicator)object).onPageSelected(n8 %= n12);
        }
    }
}

