/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.view.View;
import com.transsion.moviedetail.view.WatchModeTipsView;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ WatchModeTipsView a;

    public /* synthetic */ w(WatchModeTipsView watchModeTipsView) {
        this.a = watchModeTipsView;
    }

    public final Object invoke(Object object) {
        WatchModeTipsView watchModeTipsView = this.a;
        object = (View)object;
        return WatchModeTipsView.j(watchModeTipsView, (View)object);
    }
}

