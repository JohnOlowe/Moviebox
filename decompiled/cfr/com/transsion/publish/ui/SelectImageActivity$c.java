/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.view.View;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.transsion.publish.ui.SelectImageActivity;
import jg.c;

public final class SelectImageActivity$c
implements PermissionUtils$b {
    final /* synthetic */ SelectImageActivity a;

    SelectImageActivity$c(SelectImageActivity selectImageActivity) {
        this.a = selectImageActivity;
    }

    public void onDenied() {
        View view = SelectImageActivity.q0(this.a);
        if (view != null) {
            view.setVisibility(0);
        }
        if ((view = SelectImageActivity.t0(this.a)) != null) {
            c.g(view);
        }
    }

    public void onGranted() {
        LinearLayout linearLayout = SelectImageActivity.q0(this.a);
        if (linearLayout != null) {
            int n8 = 8;
            linearLayout.setVisibility(n8);
        }
        SelectImageActivity.w0(this.a);
    }
}

