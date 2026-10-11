/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GifImagePreviewActivity$a {
    private GifImagePreviewActivity$a() {
    }

    public /* synthetic */ GifImagePreviewActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, int n8, List object) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, GifImagePreviewActivity.class);
        Bundle bundle = new Bundle();
        Intrinsics.f(object, "null cannot be cast to non-null type java.io.Serializable");
        object = (Serializable)object;
        bundle.putSerializable("image_list", (Serializable)object);
        bundle.putInt("CURRENT_ITEM", n8);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}

