/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.b;
import com.transsion.publish.ui.ClippingImageActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClippingImageActivity$a {
    private ClippingImageActivity$a() {
    }

    public /* synthetic */ ClippingImageActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void b(ClippingImageActivity$a clippingImageActivity$a, Activity activity, String string2, int n8, b b9, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            b9 = null;
        }
        clippingImageActivity$a.a(activity, string2, n8, b9);
    }

    public final void a(Activity activity, String string2, int n8, b b9) {
        Intrinsics.h(activity, "context");
        String string3 = "uri";
        Intrinsics.h(string2, string3);
        Class<ClippingImageActivity> clazz = ClippingImageActivity.class;
        Intent intent = new Intent(activity, clazz);
        intent.putExtra(string3, string2);
        string2 = "source";
        intent.putExtra(string2, n8);
        if (b9 != null) {
            b9.a(intent);
        } else {
            int n9 = 10002;
            activity.startActivityForResult(intent, n9);
        }
    }
}

