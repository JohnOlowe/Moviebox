/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.subroom.activity.SecondFloorHelper;
import kotlin.jvm.functions.Function1;

public final class h0
implements Function1 {
    public final /* synthetic */ SecondFloorHelper a;

    public /* synthetic */ h0(SecondFloorHelper secondFloorHelper) {
        this.a = secondFloorHelper;
    }

    public final Object invoke(Object object) {
        SecondFloorHelper secondFloorHelper = this.a;
        boolean bl = (Boolean)object;
        return SecondFloorHelper.a(secondFloorHelper, bl);
    }
}

