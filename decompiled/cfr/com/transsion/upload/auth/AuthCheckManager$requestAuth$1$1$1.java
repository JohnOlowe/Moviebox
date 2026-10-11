/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.auth;

import com.transsion.upload.auth.AuthCheckManager;
import com.transsion.upload.auth.a;
import com.transsion.upload.bean.TstTokenEntity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class AuthCheckManager$requestAuth$1$1$1
extends Lambda
implements Function1 {
    final /* synthetic */ a $callBack;

    AuthCheckManager$requestAuth$1$1$1(a a9) {
        this.$callBack = a9;
        super(1);
    }

    public final void invoke(TstTokenEntity tstTokenEntity) {
        if (tstTokenEntity != null) {
            a a9 = this.$callBack;
            ew.a a10 = ew.a.a;
            AuthCheckManager authCheckManager = AuthCheckManager.a;
            String string2 = AuthCheckManager.a(authCheckManager);
            TstTokenEntity tstTokenEntity2 = AuthCheckManager.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> requestAuth() --> tstToken = ");
            stringBuilder.append(tstTokenEntity2);
            string2 = stringBuilder.toString();
            a10.b(string2);
            if (a9 != null) {
                a9.a(tstTokenEntity);
            }
            AuthCheckManager.c(authCheckManager);
        }
    }
}

