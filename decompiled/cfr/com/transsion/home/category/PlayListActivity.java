/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.category.fragment.PlayListFragment;
import com.transsion.home.category.fragment.PlayListFragment$a;
import gl.e;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListActivity
extends BaseActivity {
    public String a;
    public String b;
    public String c;

    public final void e0(boolean bl) {
        x x8;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (bl && !(bl = (x8 = x.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2).init();
    }

    public e f0() {
        e e9 = e.c(this.getLayoutInflater());
        Intrinsics.g(e9, "inflate(...)");
        return e9;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            Object object2 = PlayListFragment.l;
            String string2 = this.getIntent().getStringExtra("label");
            String string3 = this.getIntent().getStringExtra("category");
            String string4 = this.getIntent().getStringExtra("recType");
            String string5 = this.getIntent().getStringExtra("topIds");
            Intent intent = this.getIntent();
            String string6 = "tabId";
            int n9 = intent.getIntExtra(string6, 0);
            object2 = ((PlayListFragment$a)object2).a(string2, string3, string4, string5, n9);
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

