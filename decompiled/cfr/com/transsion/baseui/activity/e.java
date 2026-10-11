/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import androidx.compose.runtime.i;
import com.transsion.baseui.activity.BaseCommonActivity;
import kotlin.jvm.functions.Function2;

public final class e
implements Function2 {
    public final /* synthetic */ BaseCommonActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(BaseCommonActivity baseCommonActivity, int n8) {
        this.a = baseCommonActivity;
        this.b = n8;
    }

    public final Object invoke(Object object, Object object2) {
        BaseCommonActivity baseCommonActivity = this.a;
        int n8 = this.b;
        object = (i)object;
        int n9 = (Integer)object2;
        return BaseCommonActivity.R(baseCommonActivity, n8, (i)object, n9);
    }
}

