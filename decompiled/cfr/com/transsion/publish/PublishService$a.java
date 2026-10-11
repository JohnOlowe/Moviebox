/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.content.Context;
import android.content.Intent;
import com.transsion.publish.PublishService;
import com.transsion.publish.api.bean.RequestPostEntity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PublishService$a {
    private PublishService$a() {
    }

    public /* synthetic */ PublishService$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, RequestPostEntity requestPostEntity, int n8) {
        Intrinsics.h(context, "context");
        String string2 = "entity";
        Intrinsics.h(requestPostEntity, string2);
        Intent intent = new Intent(context, PublishService.class);
        intent.putExtra(string2, requestPostEntity);
        intent.putExtra("sourceType", n8);
        context.startService(intent);
    }
}

