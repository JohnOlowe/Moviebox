/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.functions.Function4;

public final class ClaimRewardFragment$d
implements TextWatcher {
    final /* synthetic */ Function4 a;

    public ClaimRewardFragment$d(Function4 function4) {
        this.a = function4;
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        Function4 function4 = this.a;
        Integer n11 = n8;
        Integer n12 = n9;
        Integer n13 = n10;
        function4.invoke(charSequence, n11, n12, n13);
    }
}

