/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import com.transsion.web.share.ImageShareDialog;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ImageShareDialog a;
    public final /* synthetic */ String b;

    public /* synthetic */ d(ImageShareDialog imageShareDialog, String string2) {
        this.a = imageShareDialog;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        ImageShareDialog imageShareDialog = this.a;
        String string2 = this.b;
        boolean bl = (Boolean)object;
        return ImageShareDialog.j0(imageShareDialog, string2, bl);
    }
}

