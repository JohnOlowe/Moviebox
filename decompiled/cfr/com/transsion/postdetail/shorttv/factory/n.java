/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import android.content.Context;
import android.view.View;
import com.tn.lib.view.NoNetworkBigView;
import kotlin.jvm.internal.Intrinsics;
import qs.l;

public final class n
implements l {
    public View a(Context context) {
        Intrinsics.h(context, "context");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(context);
        return noNetworkBigView;
    }
}

