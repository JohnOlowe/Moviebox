/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.transsion.shorttv.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv.order.BasePayLoadingDialog$bindingInflater$1;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.c;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ms.a;

public class BasePayLoadingDialog
extends BaseViewBindingDialog {
    private b c;

    protected final String getClassTag() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public void i0(Context context, String string2) {
        super.i0(context, string2);
    }

    public Function3 l0() {
        return BasePayLoadingDialog$bindingInflater$1.INSTANCE;
    }

    protected final void n0(boolean n8) {
        n8 = n8 != 0 ? 0 : 8;
        Object object = (a)this.m0();
        if (object != null && (object = ((a)object).c) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (a)this.m0()) != null && (object = ((a)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (a)this.m0()) != null && (object = ((a)object).b) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    protected final b o0() {
        return this.c;
    }

    public void onConfigurationChanged(Configuration object) {
        int n8;
        Object object2 = "newConfig";
        Intrinsics.h(object, (String)object2);
        super.onConfigurationChanged((Configuration)object);
        int n9 = ((Configuration)object).orientation;
        object = n9 != 0 ? (n9 != (n8 = 1) ? (n9 != (n8 = 2) ? "\u672a\u77e5" : "\u6a2a\u5c4f") : "\u7ad6\u5c4f") : "\u672a\u5b9a\u4e49";
        object2 = com.transsion.shorttv.order.c.a;
        String string2 = this.getClassTag();
        b b9 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onConfigurationChanged() --> tag = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" --> callback = ");
        stringBuilder.append(b9);
        object = stringBuilder.toString();
        ((c)object2).a((String)object);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.transsion.shorttv.order.c.a.a("PaynicornGetPayOrderIdDialog --> onCreate()");
    }

    public void onViewCreated(View object, Bundle bundle) {
        int n8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, bundle);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = 17170445;
            ((Window)object).setBackgroundDrawableResource(n8);
        }
        if ((object = this.getDialog()) != null) {
            n8 = 0;
            bundle = null;
            ((Dialog)object).setCancelable(false);
        }
    }

    public final BasePayLoadingDialog p0(b b9) {
        this.c = b9;
        return this;
    }
}

