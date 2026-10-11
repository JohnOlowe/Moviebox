/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.ui.SelectVideoActivity;
import kotlin.jvm.functions.Function1;

public final class e1
implements Function1 {
    public final /* synthetic */ SelectVideoActivity a;

    public /* synthetic */ e1(SelectVideoActivity selectVideoActivity) {
        this.a = selectVideoActivity;
    }

    public final Object invoke(Object object) {
        SelectVideoActivity selectVideoActivity = this.a;
        object = (PreviewMediaConfirmEvent)object;
        return SelectVideoActivity.f0(selectVideoActivity, (PreviewMediaConfirmEvent)object);
    }
}

