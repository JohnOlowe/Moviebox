package com.transsion.commercialization.gameres;

import android.content.Context;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b implements IGameResApi {
    public void a(Context context, String str, GameInfoType gameInfoType, String str2, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "pageName");
        Intrinsics.h(gameInfoType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(str2, "itemId");
        Intrinsics.h(function1, "callback");
        a.f52966a.a(gameInfoType).a(context, str, str2, function1);
    }
}
