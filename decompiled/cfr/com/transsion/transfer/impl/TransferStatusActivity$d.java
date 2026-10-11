/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.transfer.impl.TransferReceivedFragment;
import com.transsion.transfer.impl.TransferSentFragment;
import com.transsion.transfer.impl.TransferStatusActivity;

public final class TransferStatusActivity$d
extends FragmentStateAdapter {
    final /* synthetic */ TransferStatusActivity a;

    TransferStatusActivity$d(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
        super(transferStatusActivity);
    }

    public Fragment createFragment(int n8) {
        BaseFragment baseFragment;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                baseFragment = TransferSentFragment.d.a();
                TransferStatusActivity transferStatusActivity = this.a;
                TransferStatusActivity.K0(transferStatusActivity, (TransferSentFragment)baseFragment);
            } else {
                baseFragment = TransferSentFragment.d.a();
                TransferStatusActivity transferStatusActivity = this.a;
                TransferStatusActivity.K0(transferStatusActivity, (TransferSentFragment)baseFragment);
            }
        } else {
            baseFragment = TransferReceivedFragment.d.a();
            TransferStatusActivity transferStatusActivity = this.a;
            TransferStatusActivity.I0(transferStatusActivity, baseFragment);
        }
        return baseFragment;
    }

    public int getItemCount() {
        return TransferStatusActivity.E0(this.a).length;
    }
}

