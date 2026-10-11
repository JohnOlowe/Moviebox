/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.content.DialogInterface;
import com.google.android.material.bottomsheet.c;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment;

public final class p
implements DialogInterface.OnShowListener {
    public final /* synthetic */ c a;

    public /* synthetic */ p(c c9) {
        this.a = c9;
    }

    public final void onShow(DialogInterface dialogInterface) {
        PhoneBottomSheetFragment.b0(this.a, dialogInterface);
    }
}

