/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import com.transsion.publish.ui.GalleryActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GalleryActivity$a {
    private GalleryActivity$a() {
    }

    public /* synthetic */ GalleryActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, List object, int n8, int n9, int n10) {
        Intrinsics.h(context, "context");
        String string2 = "select";
        Intrinsics.h(object, string2);
        Intent intent = new Intent(context, GalleryActivity.class);
        intent.setFlags(0x10000000);
        object = (Serializable)object;
        intent.putExtra(string2, (Serializable)object);
        intent.putExtra("index", n8);
        intent.putExtra("from", n9);
        intent.putExtra("key_list", n10);
        context.startActivity(intent);
    }
}

