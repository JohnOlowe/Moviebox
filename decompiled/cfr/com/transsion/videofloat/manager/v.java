/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import kotlin.jvm.functions.Function1;
import px.a;

public final class v
implements Function1 {
    public final /* synthetic */ VideoPipManagerImp a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ a c;
    public final /* synthetic */ FloatActionType d;

    public /* synthetic */ v(VideoPipManagerImp videoPipManagerImp, FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType) {
        this.a = videoPipManagerImp;
        this.b = fragmentActivity;
        this.c = a9;
        this.d = floatActionType;
    }

    public final Object invoke(Object object) {
        VideoPipManagerImp videoPipManagerImp = this.a;
        FragmentActivity fragmentActivity = this.b;
        a a9 = this.c;
        FloatActionType floatActionType = this.d;
        boolean bl = (Boolean)object;
        return VideoPipManagerImp.l(videoPipManagerImp, fragmentActivity, a9, floatActionType, bl);
    }
}

