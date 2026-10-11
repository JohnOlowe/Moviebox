/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.view;

import android.content.Context;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import tj.a;
import tj.a$a;
import tj.c;

public final class TabTitleView
extends SimplePagerTitleView
implements a {
    private final c c;

    public TabTitleView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        int n8 = R$color.text_02;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.setNormalColor(n8);
        n8 = R$color.text_01;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        this.setSelectedColor(n9);
        this.setTextSize(16.0f);
        this.setGravity(17);
        this.c = object = new c(this);
    }

    public void changeLocal() {
        this.c.changeLocal();
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        this.getPaint().setFakeBoldText(false);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        this.getPaint().setFakeBoldText(true);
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

