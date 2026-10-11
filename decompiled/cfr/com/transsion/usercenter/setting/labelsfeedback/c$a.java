/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.usercenter.setting.labelsfeedback.c;
import fw.f0;
import kotlin.jvm.internal.Intrinsics;

public final class c$a
extends RecyclerView$b0 {
    private final ConstraintLayout a;
    private final AppCompatTextView b;
    private final AppCompatCheckBox c;
    private final View d;
    private final View e;
    final /* synthetic */ c f;

    public c$a(c object, f0 f02) {
        Intrinsics.h(f02, "binding");
        this.f = object;
        object = f02.b();
        super((View)object);
        object = f02.b();
        Intrinsics.g(object, "getRoot(...)");
        this.a = object;
        object = f02.e;
        Intrinsics.g(object, "textView");
        this.b = object;
        object = f02.d;
        Intrinsics.g(object, "radioButton");
        this.c = object;
        object = f02.b;
        Intrinsics.g(object, "bgView");
        this.d = object;
        object = f02.c;
        Intrinsics.g(object, "divider");
        this.e = object;
    }

    public final View f() {
        return this.d;
    }

    public final View g() {
        return this.e;
    }

    public final AppCompatCheckBox h() {
        return this.c;
    }

    public final AppCompatTextView i() {
        return this.b;
    }
}

