/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.home.preload.MainXMLPreloadControlImp;
import com.transsion.home.preload.a;
import com.transsion.home.preload.b;
import gl.d;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class OperateActivity
extends BaseActivity
implements a {
    public int a;
    public String b;
    public String c;
    private b d;

    public OperateActivity() {
        String string2;
        this.b = string2 = "";
        this.c = string2;
    }

    private final void g0() {
        TitleLayout titleLayout = ((d)this.getMViewBinding()).c;
        Object object = this.c;
        titleLayout.setTitleText((String)object);
        object = h.a;
        Context context = titleLayout.getContext();
        Intrinsics.g(context, "getContext(...)");
        int n8 = ((h)object).d(context);
        titleLayout.setPadding(0, n8, 0, 0);
        n8 = com.blankj.utilcode.util.h.a(R$color.transparent);
        titleLayout.setBackgroundColor(n8);
        titleLayout.setViewLineVisible(false);
    }

    public b d() {
        int n8;
        int n9;
        b b9 = this.d;
        if (b9 == null && (n9 = Build.VERSION.SDK_INT) > (n8 = 28)) {
            this.d = b9 = new MainXMLPreloadControlImp(this);
        }
        return this.d;
    }

    public final int e0() {
        h h9 = h.a;
        Context context = ((Context)this).getApplicationContext();
        Intrinsics.g(context, "getApplicationContext(...)");
        int n8 = h9.d(context);
        int n9 = a0.a(44.0f);
        return n8 + n9;
    }

    public d f0() {
        TheRouter.l(this);
        d d9 = gl.d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String getPageName() {
        SubTabFragment$a subTabFragment$a = SubTabFragment.u;
        int n8 = this.a;
        return subTabFragment$a.a(n8);
    }

    public void initView(Bundle object) {
        this.g0();
        object = SubTabFragment.u;
        int n8 = this.a;
        String string2 = this.b;
        object = ((SubTabFragment$a)object).b(n8, string2);
        w w8 = this.getSupportFragmentManager().p();
        int n9 = R$id.operate_page_container;
        w8.s(n9, (Fragment)object).j();
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onDestroy() {
        super.onDestroy();
        b b9 = this.d;
        if (b9 != null) {
            b9.reset();
        }
        this.d = null;
    }
}

