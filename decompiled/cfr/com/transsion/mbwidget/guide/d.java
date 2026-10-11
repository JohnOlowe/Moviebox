/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.view.View;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ AddWidgetDialog a;

    public /* synthetic */ d(AddWidgetDialog addWidgetDialog) {
        this.a = addWidgetDialog;
    }

    public final Object invoke(Object object) {
        AddWidgetDialog addWidgetDialog = this.a;
        object = (View)object;
        return AddWidgetDialog.i0(addWidgetDialog, (View)object);
    }
}

