/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dev;

import com.transsion.usercenter.setting.dev.DevFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ DevFragment a;

    public /* synthetic */ c(DevFragment devFragment) {
        this.a = devFragment;
    }

    public final Object invoke(Object object) {
        DevFragment devFragment = this.a;
        object = (List)object;
        return DevFragment.Q0(devFragment, (List)object);
    }
}

