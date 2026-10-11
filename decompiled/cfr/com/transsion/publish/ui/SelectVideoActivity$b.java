/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.widget.LinearLayout;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.transsion.publish.ui.SelectVideoActivity;

public final class SelectVideoActivity$b
implements PermissionUtils$b {
    final /* synthetic */ SelectVideoActivity a;

    SelectVideoActivity$b(SelectVideoActivity selectVideoActivity) {
        this.a = selectVideoActivity;
    }

    public void onDenied() {
        LinearLayout linearLayout = SelectVideoActivity.m0(this.a);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public void onGranted() {
        LinearLayout linearLayout = SelectVideoActivity.m0(this.a);
        if (linearLayout != null) {
            int n8 = 8;
            linearLayout.setVisibility(n8);
        }
        SelectVideoActivity.q0(this.a);
    }
}

