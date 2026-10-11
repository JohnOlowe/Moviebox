/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.bean.PreviewVideoBean;
import com.transsion.publish.ui.SelectVideoActivity;
import kotlin.jvm.functions.Function1;

public final class j1
implements Function1 {
    public final /* synthetic */ SelectVideoActivity a;

    public /* synthetic */ j1(SelectVideoActivity selectVideoActivity) {
        this.a = selectVideoActivity;
    }

    public final Object invoke(Object object) {
        SelectVideoActivity selectVideoActivity = this.a;
        object = (PreviewVideoBean)object;
        return SelectVideoActivity.h0(selectVideoActivity, (PreviewVideoBean)object);
    }
}

