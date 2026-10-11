/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.widget.LinearLayout;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.transsion.publish.ui.SelectMusicActivity;

public final class SelectMusicActivity$d
implements PermissionUtils$b {
    final /* synthetic */ SelectMusicActivity a;

    SelectMusicActivity$d(SelectMusicActivity selectMusicActivity) {
        this.a = selectMusicActivity;
    }

    public void onDenied() {
        LinearLayout linearLayout = SelectMusicActivity.j0(this.a);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public void onGranted() {
        LinearLayout linearLayout = SelectMusicActivity.j0(this.a);
        if (linearLayout != null) {
            int n8 = 8;
            linearLayout.setVisibility(n8);
        }
        SelectMusicActivity.q0(this.a);
    }
}

