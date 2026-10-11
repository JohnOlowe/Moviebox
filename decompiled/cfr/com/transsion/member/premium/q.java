/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.content.DialogInterface;
import com.transsion.member.premium.PremiumProvider;
import kotlin.jvm.functions.Function0;

public final class q
implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ q(Function0 function0) {
        this.a = function0;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        PremiumProvider.z(this.a, dialogInterface);
    }
}

