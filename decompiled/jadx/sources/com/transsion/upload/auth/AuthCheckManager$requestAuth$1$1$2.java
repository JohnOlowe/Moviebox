package com.transsion.upload.auth;

import ew.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class AuthCheckManager$requestAuth$1$1$2 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ a $callBack;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AuthCheckManager$requestAuth$1$1$2(a aVar) {
        super(1);
        this.$callBack = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f74408a;
    }

    public final void invoke(String str) {
        a aVar = a.f72997a;
        AuthCheckManager authCheckManager = AuthCheckManager.f68768a;
        String a11 = authCheckManager.g();
        aVar.c(a11 + " --> requestAuth() --> it = " + str);
        AuthCheckManager.f68769b = null;
        a aVar2 = this.$callBack;
        if (aVar2 != null) {
            aVar2.onFail(str);
        }
        authCheckManager.i();
    }
}
