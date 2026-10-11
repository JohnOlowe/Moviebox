/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.athena.jsbridge.AthenaJsInterface;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.g;

public final class WebFragmentV2$b
extends AthenaJsInterface {
    final /* synthetic */ WebFragmentV2 b;

    WebFragmentV2$b(WebFragmentV2 webFragmentV2, Context context) {
        this.b = webFragmentV2;
        super(context);
    }

    public static /* synthetic */ void a() {
        WebFragmentV2$b.b();
    }

    private static final void b() {
    }

    public void track(int n8, String object, String string2) {
        super.track(n8, (String)object, string2);
        ConstraintLayout constraintLayout = this.b.h0().b();
        object = new g();
        constraintLayout.post((Runnable)object);
    }
}

