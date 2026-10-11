/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.os.Bundle;
import com.transsion.web.share.WebShareDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class WebShareDialog$a {
    private WebShareDialog$a() {
    }

    public /* synthetic */ WebShareDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final WebShareDialog a(String string2) {
        Intrinsics.h(string2, "jsonObject");
        WebShareDialog webShareDialog = new WebShareDialog();
        Bundle bundle = new Bundle();
        bundle.putString("json", string2);
        webShareDialog.setArguments(bundle);
        return webShareDialog;
    }
}

