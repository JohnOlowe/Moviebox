/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import tj.a;
import tj.a$a;
import tj.c;

public final class ShortTVTabTitleView
extends SimplePagerTitleView
implements a {
    private int c;
    private final c d;

    public ShortTVTabTitleView(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object);
        this.c = n8 = a0.a(12.0f);
        n8 = R$color.text_02;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.setNormalColor(n8);
        n8 = R$color.text_01;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        this.setSelectedColor(n9);
        this.setTextSize(16.0f);
        this.setGravity(17);
        n9 = this.c;
        ((View)this).setPadding(n9, 0, n9, 0);
        this.d = object = new c(this);
    }

    public void changeLocal() {
        this.d.changeLocal();
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        this.getPaint().setFakeBoldText(true);
        TextPaint textPaint = this.getPaint();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        textPaint.setTypeface((Typeface)object);
        n8 = this.c;
        ((View)this).setPadding(n8, 0, n8, 0);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        TextPaint textPaint = this.getPaint();
        n9 = 1;
        textPaint.setFakeBoldText(n9 != 0);
        textPaint = this.getPaint();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        textPaint.setTypeface((Typeface)object);
        n8 = this.c;
        int n10 = n8 + -1;
        ((View)this).setPadding(n10, 0, n8 -= n9, 0);
    }

    public void setHintById(int n8) {
        this.d.b(n8);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.d.c(charSequence);
    }

    public void setLocalChangeListener(Function0 function0) {
        a$a.a(this, function0);
    }

    public void setTextAction(Function0 function0) {
        this.d.e(function0);
    }

    public void setTextById(int n8) {
        this.d.f(n8);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.d.g(charSequence);
    }
}

