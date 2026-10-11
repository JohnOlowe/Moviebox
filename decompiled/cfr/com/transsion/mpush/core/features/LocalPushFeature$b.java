/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.graphics.Bitmap;
import com.transsion.mpush.api.IPushImageLoader$Callback;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class LocalPushFeature$b
implements IPushImageLoader$Callback {
    final /* synthetic */ String a;

    LocalPushFeature$b(String string2) {
        this.a = string2;
    }

    public void onFailed(Exception object) {
        a$a a$a = lg.a.a;
        object = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u56fe\u7247\u9884\u52a0\u8f7d\u5931\u8d25\uff1a");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "M_PUSH_SDK", string2, false, 4, null);
    }

    public void onSuccess(Bitmap object) {
        Intrinsics.h(object, "bitmap");
        a$a a$a = lg.a.a;
        object = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u56fe\u7247\u9884\u52a0\u8f7d\u6210\u529f\uff1a");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "M_PUSH_SDK", string2, false, 4, null);
    }
}

