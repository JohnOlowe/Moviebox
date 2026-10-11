/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$a;
import kotlin.jvm.functions.Function3;

public final class c
implements Function3 {
    public final /* synthetic */ AppCompatImageView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ View c;

    public /* synthetic */ c(AppCompatImageView appCompatImageView, String string2, View view) {
        this.a = appCompatImageView;
        this.b = string2;
        this.c = view;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        AppCompatImageView appCompatImageView = this.a;
        String string2 = this.b;
        View view = this.c;
        boolean bl = (Boolean)object;
        boolean bl2 = (Boolean)object2;
        long l8 = (Long)object3;
        return CategoryDiscoverDialog$a.B1(appCompatImageView, string2, view, bl, bl2, l8);
    }
}

