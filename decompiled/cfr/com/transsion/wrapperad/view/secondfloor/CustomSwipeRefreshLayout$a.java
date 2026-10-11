/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import sm.f;

public final class CustomSwipeRefreshLayout$a {
    private CustomSwipeRefreshLayout$a() {
    }

    public /* synthetic */ CustomSwipeRefreshLayout$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a() {
        Object object = f.c.a();
        String string2 = "second_floor_exp_config";
        int n8 = 1;
        object = (object = ((f)object).c(string2, n8 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        boolean bl = false;
        string2 = null;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    public final boolean b() {
        return (Boolean)CustomSwipeRefreshLayout.access$isAbSelected$delegate$cp().getValue();
    }
}

