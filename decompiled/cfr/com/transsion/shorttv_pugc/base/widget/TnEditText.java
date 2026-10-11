/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.noober.background.BackgroundFactory;
import ft.a;
import ft.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class TnEditText
extends AppCompatEditText
implements a {
    private final c a;

    public TnEditText(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.a = object = new c(this);
    }

    public TnEditText(Context context, AttributeSet attributeSet) {
        c c9;
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.a = c9 = new c(this);
        this.a(context, attributeSet, 0);
    }

    public TnEditText(Context context, AttributeSet attributeSet, int n8) {
        c c9;
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.a = c9 = new c(this);
        this.a(context, attributeSet, n8);
    }

    private final void a(Context context, AttributeSet attributeSet, int n8) {
        BackgroundFactory.setViewBackground(context, attributeSet, this);
        this.a.a(context, attributeSet, n8);
    }

    public void changeLocal() {
        this.a.changeLocal();
    }

    public void setHintById(int n8) {
        this.a.b(n8);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.a.c(charSequence);
    }

    public void setLocalChangeListener(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.a.d(function0);
    }

    public void setTextAction(Function0 function0) {
        this.a.e(function0);
    }

    public void setTextById(int n8) {
        this.a.f(n8);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.a.g(charSequence);
    }
}

