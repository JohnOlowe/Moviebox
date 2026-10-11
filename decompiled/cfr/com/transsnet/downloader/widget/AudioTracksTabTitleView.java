/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import ph.c;
import ph.c$a;
import tj.a;
import tj.a$a;

public final class AudioTracksTabTitleView
extends SimplePagerTitleView
implements a {
    private final String c;
    private final String d;
    private final tj.c e;

    public AudioTracksTabTitleView(Context object, String string2, String string3) {
        Intrinsics.h(object, "context");
        Intrinsics.h(string2, "title");
        Intrinsics.h(string3, "subTitle");
        super((Context)object);
        this.c = string2;
        this.d = string3;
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
        this.e = object = new tj.c(this);
    }

    public void changeLocal() {
        this.e.changeLocal();
    }

    /*
     * WARNING - void declaration
     */
    public final c getContent(boolean bl) {
        void var1_7;
        Object object;
        Object object2 = this.d;
        int n8 = object2.length();
        String string2 = "build(...)";
        if (n8 == 0) {
            void var1_4;
            object2 = ph.c.e();
            String string3 = this.c;
            object2 = ((c$a)object2).e(string3);
            if (bl) {
                int n9 = this.getSelectedColor();
            } else {
                int n10 = this.getNormalColor();
            }
            c c9 = ((c$a)object2).c((int)var1_4).b();
            Intrinsics.g(c9, string2);
            return c9;
        }
        object2 = ph.c.e();
        Object object3 = this.c;
        object2 = ((c$a)object2).e((CharSequence)object3);
        object3 = this.getContext();
        CharSequence charSequence = "getContext(...)";
        Intrinsics.g(object3, (String)charSequence);
        object3 = jg.a.c((Context)object3);
        object2 = ((c$a)object2).f((Typeface)object3);
        int n11 = bl ? this.getSelectedColor() : this.getNormalColor();
        object2 = ((c$a)object2).c(n11);
        object3 = this.d;
        charSequence = new StringBuilder();
        String string4 = " ";
        ((StringBuilder)charSequence).append(string4);
        ((StringBuilder)charSequence).append((String)object3);
        object3 = ((StringBuilder)charSequence).toString();
        object2 = ((c$a)object2).e((CharSequence)object3);
        n11 = 14;
        object2 = ((c$a)object2).d(n11);
        object3 = Typeface.DEFAULT;
        charSequence = null;
        object3 = Typeface.create((Typeface)object3, 0);
        object2 = ((c$a)object2).f((Typeface)object3);
        if (bl) {
            int n12 = this.getSelectedColor();
        } else {
            object = Utils.a();
            n11 = R$color.text_03;
            int n13 = androidx.core.content.b.getColor((Context)object, n11);
        }
        object = ((c$a)object2).c((int)var1_7).b();
        Intrinsics.g(object, string2);
        return object;
    }

    public final String getSubTitle() {
        return this.d;
    }

    public final String getTitle() {
        return this.c;
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        c c9 = this.getContent(false);
        this.setText(c9);
        this.setBackgroundColor(0);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        c c9 = this.getContent(true);
        this.setText(c9);
        n8 = R$drawable.bg_res_ep_tab;
        this.setBackgroundResource(n8);
    }

    public void setHintById(int n8) {
        this.e.b(n8);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.e.c(charSequence);
    }

    public void setLocalChangeListener(Function0 function0) {
        a$a.a(this, function0);
    }

    public void setTextAction(Function0 function0) {
        this.e.e(function0);
    }

    public void setTextById(int n8) {
        this.e.f(n8);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.e.g(charSequence);
    }
}

