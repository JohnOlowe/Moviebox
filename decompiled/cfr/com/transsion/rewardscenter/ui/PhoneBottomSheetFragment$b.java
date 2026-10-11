/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment;

public final class PhoneBottomSheetFragment$b
implements TextWatcher {
    final /* synthetic */ PhoneBottomSheetFragment a;

    public PhoneBottomSheetFragment$b(PhoneBottomSheetFragment phoneBottomSheetFragment) {
        this.a = phoneBottomSheetFragment;
    }

    public void afterTextChanged(Editable editable) {
        PhoneBottomSheetFragment.k0(this.a, false, 1, null);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

