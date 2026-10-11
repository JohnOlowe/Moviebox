/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.player.longvideo.ui.TestLongVodFragment;
import com.transsion.postdetail.R$id;
import ho.n;
import kotlin.jvm.internal.Intrinsics;

public final class TestLongVodActivity
extends BaseActivity {
    public n e0() {
        n n8 = n.c(this.getLayoutInflater());
        Intrinsics.g(n8, "inflate(...)");
        return n8;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return false;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = new TestLongVodFragment();
        w w8 = this.getSupportFragmentManager().p();
        int n8 = R$id.container;
        w8.s(n8, (Fragment)object).j();
    }

    public int statusColor() {
        return R$color.base_color_black;
    }
}

