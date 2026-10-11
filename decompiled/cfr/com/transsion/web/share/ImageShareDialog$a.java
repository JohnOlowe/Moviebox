/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.net.Uri;
import android.os.Bundle;
import com.transsion.web.share.ImageShareDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ImageShareDialog$a {
    private ImageShareDialog$a() {
    }

    public /* synthetic */ ImageShareDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ImageShareDialog a(Uri uri) {
        String string2 = "imageUrl";
        Intrinsics.h(uri, string2);
        ImageShareDialog imageShareDialog = new ImageShareDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable(string2, uri);
        imageShareDialog.setArguments(bundle);
        return imageShareDialog;
    }
}

