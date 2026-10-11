/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.os.Bundle;
import android.view.View;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.mbwidget.R$string;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import tm.a;

public final class WidgetGuideActivity
extends BaseActivity {
    public a e0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        object = ((a)this.getMViewBinding()).b;
        int n8 = R$string.widget_add_guide_title;
        ((TitleLayout)object).setTitleText(n8);
        object = ((a)this.getMViewBinding()).b;
        Intrinsics.g(object, "mTitleLayout");
        c.e((View)object);
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }
}

