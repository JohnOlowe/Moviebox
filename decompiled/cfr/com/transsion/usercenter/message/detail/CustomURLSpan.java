/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.detail;

import ak.k;
import android.text.style.URLSpan;
import android.view.View;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import kotlin.jvm.internal.Intrinsics;

public final class CustomURLSpan
extends URLSpan {
    public CustomURLSpan(String string2) {
        Intrinsics.h(string2, "url");
        super(string2);
    }

    public void onClick(View object) {
        Intrinsics.h(object, "widget");
        object = TheRouter.c("/web/web");
        String string2 = this.getURL();
        k.p(((Navigator)object).K("url", string2));
    }
}

