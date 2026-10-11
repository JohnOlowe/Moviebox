/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import com.transsion.baselib.helper.ScreenRotationHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class ScreenRotationHelper$orientationListener$2$1
extends FunctionReferenceImpl
implements Function1 {
    ScreenRotationHelper$orientationListener$2$1(Object object) {
        super(1, object, ScreenRotationHelper.class, "autoScreenRotation", "autoScreenRotation(Z)V", 0);
    }

    public final void invoke(boolean bl) {
        ScreenRotationHelper.d((ScreenRotationHelper)this.receiver, bl);
    }
}

