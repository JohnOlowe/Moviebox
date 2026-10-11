/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment$a;
import com.transsion.shorttv.base.activity.BaseActivity;
import ds.g;
import kotlin.jvm.internal.Intrinsics;
import ms.o;

public final class ShortTvPlayListActivity
extends BaseActivity {
    public String g;
    public String h;
    public String i;

    public final void Z(boolean bl) {
        g g9;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (bl && !(bl = (g9 = ds.g.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2).init();
    }

    public o a0() {
        o o8 = o.c(this.getLayoutInflater());
        Intrinsics.g(o8, "inflate(...)");
        return o8;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            Object object2 = ShortTvPlayListFragment.t;
            String string2 = this.getIntent().getStringExtra("label");
            String string3 = this.getIntent().getStringExtra("category");
            String string4 = this.getIntent().getStringExtra("recType");
            String string5 = this.getIntent().getStringExtra("topIds");
            Intent intent = this.getIntent();
            String string6 = "tab_id";
            int n9 = intent.getIntExtra(string6, 0);
            object2 = ((ShortTvPlayListFragment$a)object2).a(string2, string3, string4, string5, n9);
            object = ((w)object).s(n8, (Fragment)object2);
            ((w)object).k();
        }
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }
}

