/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import com.transsion.baseui.activity.BaseActivity;
import ho.a;
import kotlin.jvm.internal.Intrinsics;

public final class ResolutionUnlockActivity
extends BaseActivity {
    public a e0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 != n9) {
            n8 = 1;
            this.setRequestedOrientation(n8);
        }
        object = this.getWindow();
        n9 = -1;
        ((Window)object).setLayout(n9, n9);
        this.setFinishOnTouchOutside(false);
    }
}

