/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import tj.a;
import tj.a$a;
import tj.c;

public final class ResolutionEpTabTitleView
extends SimplePagerTitleView
implements a {
    private final c c;

    public ResolutionEpTabTitleView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        int n8 = a0.a(8.0f);
        int n9 = R$color.main;
        n9 = androidx.core.content.b.getColor((Context)object, n9);
        this.setSelectedColor(n9);
        n9 = R$color.text_02;
        n9 = androidx.core.content.b.getColor((Context)object, n9);
        this.setNormalColor(n9);
        this.setTextSize(16.0f);
        this.setGravity(17);
        object = jg.a.c((Context)object);
        this.setTypeface((Typeface)object);
        ((View)this).setPadding(n8, 0, n8, 0);
        int n10 = R$drawable.selector_download_resolution_bg;
        this.setBackgroundResource(n10);
        this.c = object = new c(this);
    }

    public void changeLocal() {
        this.c.changeLocal();
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        this.setBackgroundColor(0);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        n8 = R$drawable.bg_res_ep_tab;
        this.setBackgroundResource(n8);
    }

    public void setHintById(int n8) {
        this.c.b(n8);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.c.c(charSequence);
    }

    public void setLocalChangeListener(Function0 function0) {
        a$a.a(this, function0);
    }

    public void setTextAction(Function0 function0) {
        this.c.e(function0);
    }

    public void setTextById(int n8) {
        this.c.f(n8);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.c.g(charSequence);
    }
}

