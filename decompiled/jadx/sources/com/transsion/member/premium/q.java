package com.transsion.member.premium;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class q implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f55555a;

    public /* synthetic */ q(Function0 function0) {
        this.f55555a = function0;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        PremiumProvider.I(this.f55555a, dialogInterface);
    }
}
