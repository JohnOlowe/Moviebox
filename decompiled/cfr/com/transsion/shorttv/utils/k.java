/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import android.view.View;
import android.widget.PopupWindow;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.utils.l;
import kotlin.jvm.functions.Function1;
import p6.d;

public final class k
implements d {
    public final /* synthetic */ PopupWindow a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ k(PopupWindow popupWindow, Function1 function1) {
        this.a = popupWindow;
        this.b = function1;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PopupWindow popupWindow = this.a;
        Function1 function1 = this.b;
        l.a(popupWindow, function1, baseQuickAdapter, view, n8);
    }
}

