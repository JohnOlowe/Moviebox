/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import android.view.View;
import android.widget.PopupWindow;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.ugc.util.h;
import kotlin.jvm.functions.Function1;
import p6.d;

public final class g
implements d {
    public final /* synthetic */ PopupWindow a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ g(PopupWindow popupWindow, Function1 function1) {
        this.a = popupWindow;
        this.b = function1;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PopupWindow popupWindow = this.a;
        Function1 function1 = this.b;
        h.a(popupWindow, function1, baseQuickAdapter, view, n8);
    }
}

