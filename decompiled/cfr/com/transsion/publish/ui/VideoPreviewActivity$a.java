/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.ui.VideoPreviewActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoPreviewActivity$a {
    private VideoPreviewActivity$a() {
    }

    public /* synthetic */ VideoPreviewActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, VsMediaInfo vsMediaInfo, int n8) {
        Intrinsics.h(context, "context");
        String string2 = "data";
        Intrinsics.h(vsMediaInfo, string2);
        Intent intent = new Intent(context, VideoPreviewActivity.class);
        intent.setFlags(0x10000000);
        intent.putExtra(string2, vsMediaInfo);
        intent.putExtra("sourceType", n8);
        context.startActivity(intent);
    }
}

