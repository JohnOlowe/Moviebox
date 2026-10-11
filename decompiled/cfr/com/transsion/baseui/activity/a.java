/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.baseui.activity.BaseActivity;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ BaseActivity a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ a(BaseActivity baseActivity, DefaultView defaultView) {
        this.a = baseActivity;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        BaseActivity baseActivity = this.a;
        DefaultView defaultView = this.b;
        BaseActivity.Z(baseActivity, defaultView, view);
    }
}

