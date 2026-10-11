/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.auth;

import com.transsion.upload.auth.AuthCheckManager;
import com.transsion.upload.auth.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class AuthCheckManager$requestAuth$1$1$2
extends Lambda
implements Function1 {
    final /* synthetic */ a $callBack;

    AuthCheckManager$requestAuth$1$1$2(a a9) {
        this.$callBack = a9;
        super(1);
    }

    public final void invoke(String string2) {
        Object object = ew.a.a;
        AuthCheckManager authCheckManager = AuthCheckManager.a;
        String string3 = AuthCheckManager.a(authCheckManager);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> requestAuth() --> it = ");
        stringBuilder.append(string2);
        string3 = stringBuilder.toString();
        ((ew.a)object).c(string3);
        AuthCheckManager.d(null);
        object = this.$callBack;
        if (object != null) {
            object.onFail(string2);
        }
        AuthCheckManager.c(authCheckManager);
    }
}

