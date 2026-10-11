/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.view.View;
import com.transsion.baseui.activity.BaseNewActivity;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ BaseNewActivity a;

    public /* synthetic */ j(BaseNewActivity baseNewActivity) {
        this.a = baseNewActivity;
    }

    public final void onClick(View view) {
        BaseNewActivity.Z(this.a, view);
    }
}

