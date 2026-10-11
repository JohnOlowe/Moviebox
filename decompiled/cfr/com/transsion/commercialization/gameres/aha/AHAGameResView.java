/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.gameres.aha.c;
import com.transsion.commercialization.gameres.aha.e;
import kotlin.jvm.internal.Intrinsics;
import mk.a;

public final class AHAGameResView
extends GameResView {
    public AHAGameResView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public AHAGameResView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public AHAGameResView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public static /* synthetic */ void h(AHAGameResView aHAGameResView, a a9, View view) {
        AHAGameResView.j(aHAGameResView, a9, view);
    }

    private final void i(a object) {
        Object object2 = ((a)object).a();
        if (object2 != null && (object2 = ((c)object2).a()) != null) {
            Object object3 = nk.a.a;
            String string2 = this.getGamePageStyle();
            ((nk.a)object3).d((a)object, string2);
            object3 = "android.intent.action.VIEW";
            object = new Intent((String)object3);
            object2 = Uri.parse((String)object2);
            ((Intent)object).setData((Uri)object2);
            object2 = this.getContext();
            ((Context)object2).startActivity((Intent)object);
        }
    }

    private static final void j(AHAGameResView aHAGameResView, a a9, View view) {
        aHAGameResView.i(a9);
    }

    public void setContent(a a9) {
        Intrinsics.h(a9, "info");
        super.setContent(a9);
        View view = this.getViewBinding().e;
        Intrinsics.g(view, "tvPsBtn");
        jg.c.h(view);
        view = this.getViewBinding().c;
        Intrinsics.g(view, "tvAhaBtn");
        jg.c.k(view);
        view = this.getViewBinding().c;
        e e9 = new e(this, a9);
        view.setOnClickListener(e9);
    }
}

