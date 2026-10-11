/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.ImmScaleView;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ ImmScaleView a;

    public /* synthetic */ a(ImmScaleView immScaleView) {
        this.a = immScaleView;
    }

    public final Object invoke(Object object) {
        ImmScaleView immScaleView = this.a;
        object = (View)object;
        return ImmScaleView.a(immScaleView, (View)object);
    }
}

