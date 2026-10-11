/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.usercenter.laboratory.MccActivity;

public final class e1
implements TextView.OnEditorActionListener {
    public final /* synthetic */ MccActivity a;

    public /* synthetic */ e1(MccActivity mccActivity) {
        this.a = mccActivity;
    }

    public final boolean onEditorAction(TextView textView, int n8, KeyEvent keyEvent) {
        return MccActivity.T(this.a, textView, n8, keyEvent);
    }
}

