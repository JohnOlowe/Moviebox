/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import dk.a;
import j00.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import tj.a$a;
import tj.c;

public final class UGCDownloadMainTabTitleView
extends AppCompatTextView
implements d,
tj.a {
    private int a;
    private int b;
    private final c c;

    public UGCDownloadMainTabTitleView(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object);
        int n9 = R$color.text_02;
        this.b = n9 = androidx.core.content.b.getColor(object, n9);
        n9 = R$color.text_01;
        this.a = n8 = androidx.core.content.b.getColor(object, n9);
        this.setTextSize(14.0f);
        this.setGravity(17);
        n8 = dk.a.b(12);
        n9 = dk.a.b(10);
        ((View)this).setPadding(n8, 0, n9, 0);
        this.setSingleLine();
        object = TextUtils.TruncateAt.END;
        this.setEllipsize((TextUtils.TruncateAt)((Object)object));
        super(this);
        this.c = object;
    }

    public void changeLocal() {
        this.c.changeLocal();
    }

    public final int getNormalColor() {
        return this.b;
    }

    public final int getSelectedColor() {
        return this.a;
    }

    public void onDeselected(int n8, int n9) {
        n8 = this.b;
        this.setTextColor(n8);
        this.setTextSize(14.0f);
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        this.setTypeface((Typeface)object);
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
    }

    public void onSelected(int n8, int n9) {
        n8 = this.a;
        this.setTextColor(n8);
        this.setTextSize(16.0f);
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        this.setTypeface((Typeface)object);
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

    public final void setNormalColor(int n8) {
        this.b = n8;
    }

    public final void setSelectedColor(int n8) {
        this.a = n8;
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

