/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.category.fragment.CategoryFragment;
import com.transsion.home.category.fragment.CategoryFragment$a;
import gl.a;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryActivity
extends BaseActivity {
    public String a;
    public String b = "1";

    public final void e0(boolean bl) {
        x x8;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (bl && !(bl = (x8 = x.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2).init();
    }

    public a f0() {
        a a9 = gl.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            Object object2 = CategoryFragment.h;
            String string2 = this.a;
            String string3 = this.b;
            object2 = ((CategoryFragment$a)object2).a(string2, string3);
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

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }
}

