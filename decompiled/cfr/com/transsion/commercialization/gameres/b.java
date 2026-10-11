/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres;

import android.content.Context;
import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.a;
import com.transsion.commercializationapi.IGameResApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class b
implements IGameResApi {
    public void a(Context context, String string2, GameInfoType gameInfoType, String string3, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h((Object)gameInfoType, "type");
        Intrinsics.h(string3, "itemId");
        Intrinsics.h(function1, "callback");
        a.a.a(gameInfoType).a(context, string2, string3, function1);
    }
}

