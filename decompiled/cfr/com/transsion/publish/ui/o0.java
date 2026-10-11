/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.ui.SelectImageActivity;
import kotlin.jvm.functions.Function1;

public final class o0
implements Function1 {
    public final /* synthetic */ SelectImageActivity a;

    public /* synthetic */ o0(SelectImageActivity selectImageActivity) {
        this.a = selectImageActivity;
    }

    public final Object invoke(Object object) {
        SelectImageActivity selectImageActivity = this.a;
        object = (PreviewMediaConfirmEvent)object;
        return SelectImageActivity.i0(selectImageActivity, (PreviewMediaConfirmEvent)object);
    }
}

