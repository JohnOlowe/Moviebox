/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.graphics.Bitmap;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final /* synthetic */ Pair a;

    public /* synthetic */ b(Pair pair) {
        this.a = pair;
    }

    public final Object invoke(Object object, Object object2) {
        Pair pair = this.a;
        object = (Bitmap)object;
        object2 = (Bitmap)object2;
        return ToolbarNotificationUtils.b(pair, (Bitmap)object, (Bitmap)object2);
    }
}

