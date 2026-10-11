/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.ui.SelectImageActivity;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ SelectImageActivity a;

    public /* synthetic */ l0(SelectImageActivity selectImageActivity) {
        this.a = selectImageActivity;
    }

    public final Object invoke(Object object) {
        SelectImageActivity selectImageActivity = this.a;
        object = (BigImageBean)object;
        return SelectImageActivity.k0(selectImageActivity, (BigImageBean)object);
    }
}

