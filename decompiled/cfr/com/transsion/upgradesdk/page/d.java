/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import androidx.fragment.app.DialogFragment;
import com.transsion.upgradesdk.bean.UpgradeData;
import com.transsion.upgradesdk.page.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

public final class d
extends Lambda
implements Function0 {
    public final /* synthetic */ f a;

    public d(f f9) {
        this.a = f9;
        super(0);
    }

    public final Object invoke() {
        boolean bl;
        Object object = this.a.h;
        if (object == null) {
            Intrinsics.z("upgradeData");
            bl = false;
            object = null;
        }
        if (!(bl = ((UpgradeData)object).isForceUpdate())) {
            object = this.a;
            ((DialogFragment)object).dismiss();
        }
        return Unit.a;
    }
}

