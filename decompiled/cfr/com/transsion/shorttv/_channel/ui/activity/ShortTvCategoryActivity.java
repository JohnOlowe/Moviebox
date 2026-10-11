/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv._channel.ShortTvCategoryFragment;
import com.transsion.shorttv._channel.ShortTvCategoryFragment$a;
import com.transsion.shorttv.base.activity.BaseActivity;
import ds.g;
import kotlin.jvm.internal.Intrinsics;
import ms.m;

public final class ShortTvCategoryActivity
extends BaseActivity {
    public String g;
    public String h = "1";

    public final void Z(boolean bl) {
        g g9;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (bl && !(bl = (g9 = ds.g.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2).init();
    }

    public m a0() {
        m m8 = m.c(this.getLayoutInflater());
        Intrinsics.g(m8, "inflate(...)");
        return m8;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            Object object2 = ShortTvCategoryFragment.p;
            String string2 = this.g;
            String string3 = this.h;
            object2 = ((ShortTvCategoryFragment$a)object2).a(string2, string3);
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

