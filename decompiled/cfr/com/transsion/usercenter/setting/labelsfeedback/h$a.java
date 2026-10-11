/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.usercenter.setting.labelsfeedback.UCEditText;
import com.transsion.usercenter.setting.labelsfeedback.h;
import fw.g0;
import kotlin.jvm.internal.Intrinsics;

public final class h$a
extends RecyclerView$b0 {
    private final LinearLayout a;
    private final UCEditText b;
    private final AppCompatTextView c;
    private final ShapeableImageView d;
    private final AppCompatEditText e;
    private final AppCompatEditText f;
    final /* synthetic */ h g;

    public h$a(h object, g0 g02) {
        Intrinsics.h(g02, "binding");
        this.g = object;
        object = g02.b();
        super((View)object);
        object = g02.b();
        Intrinsics.g(object, "getRoot(...)");
        this.a = object;
        object = g02.d;
        Intrinsics.g(object, "editText");
        this.b = object;
        object = g02.b;
        Intrinsics.g(object, "countTextView");
        this.c = object;
        object = g02.e;
        Intrinsics.g(object, "imageView");
        this.d = object;
        object = g02.c;
        Intrinsics.g(object, "countryEditText");
        this.e = object;
        object = g02.f;
        Intrinsics.g(object, "phoneEditText");
        this.f = object;
    }

    public final AppCompatTextView f() {
        return this.c;
    }

    public final AppCompatEditText g() {
        return this.e;
    }

    public final UCEditText h() {
        return this.b;
    }

    public final ShapeableImageView i() {
        return this.d;
    }

    public final AppCompatEditText j() {
        return this.f;
    }

    public final LinearLayout k() {
        return this.a;
    }
}

