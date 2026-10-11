/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.view.View;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ AddWidgetDialog a;

    public /* synthetic */ e(AddWidgetDialog addWidgetDialog) {
        this.a = addWidgetDialog;
    }

    public final Object invoke(Object object) {
        AddWidgetDialog addWidgetDialog = this.a;
        object = (View)object;
        return AddWidgetDialog.j0(addWidgetDialog, (View)object);
    }
}

