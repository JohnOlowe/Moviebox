/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import com.transsion.baselib.helper.ScreenRotationHelper;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ ScreenRotationHelper a;

    public /* synthetic */ j(ScreenRotationHelper screenRotationHelper) {
        this.a = screenRotationHelper;
    }

    public final Object invoke(Object object) {
        ScreenRotationHelper screenRotationHelper = this.a;
        boolean bl = (Boolean)object;
        return ScreenRotationHelper.b(screenRotationHelper, bl);
    }
}

