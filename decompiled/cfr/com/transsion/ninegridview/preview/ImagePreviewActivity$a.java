/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ImagePreviewActivity$a {
    private ImagePreviewActivity$a() {
    }

    public /* synthetic */ ImagePreviewActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, int n8, List object) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, ImagePreviewActivity.class);
        Bundle bundle = new Bundle();
        object = (Serializable)object;
        bundle.putSerializable("IMAGE_INFO", (Serializable)object);
        bundle.putInt("CURRENT_ITEM", n8);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}

