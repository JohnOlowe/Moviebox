/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;

final class ToolbarNotificationUtils$loadImageAsBitmap$2$a
implements Function1 {
    final /* synthetic */ n a;

    ToolbarNotificationUtils$loadImageAsBitmap$2$a(n n8) {
        this.a = n8;
    }

    public final void a(Bitmap bitmap2) {
        this.a.resume((Object)bitmap2, (Function1)null);
    }
}

