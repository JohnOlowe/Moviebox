/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.api.IPushImageLoader$Callback;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class AbsNotificationRenderer$b
implements IPushImageLoader$Callback {
    final /* synthetic */ LocalPushMessage a;
    final /* synthetic */ AbsNotificationRenderer b;
    final /* synthetic */ Context c;

    AbsNotificationRenderer$b(LocalPushMessage localPushMessage, AbsNotificationRenderer absNotificationRenderer, Context context) {
        this.a = localPushMessage;
        this.b = absNotificationRenderer;
        this.c = context;
    }

    public void onFailed(Exception exception) {
        a$a a$a = lg.a.a;
        String string2 = this.a.getMessageId();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u3010\u6e32\u67d3\u5c42\u3011\u56fe\u7247\u52a0\u8f7d\u5931\u8d25\uff0c\u6d88\u606fID\uff1a");
        charSequence.append(string2);
        charSequence.append("\uff0c\u5f02\u5e38\uff1a");
        charSequence.append(exception);
        charSequence = charSequence.toString();
        a$a.l(a$a, "M_PUSH_SDK", (String)charSequence, false, 4, null);
        AbsNotificationRenderer absNotificationRenderer = this.b;
        Context context = this.c;
        LocalPushMessage localPushMessage = this.a;
        AbsNotificationRenderer.A(absNotificationRenderer, context, localPushMessage, null, null, 8, null);
    }

    public void onSuccess(Bitmap bitmap2) {
        Intrinsics.h(bitmap2, "bitmap");
        a$a a$a = lg.a.a;
        String string2 = this.a.getMessageId();
        int n8 = bitmap2.getWidth();
        int n9 = bitmap2.getHeight();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u6e32\u67d3\u5c42\u3011\u56fe\u7247\u52a0\u8f7d\u6210\u529f\uff0c\u6d88\u606fID\uff1a");
        stringBuilder.append(string2);
        stringBuilder.append("\uff0c\u56fe\u7247\u5c3a\u5bf8\uff1a");
        stringBuilder.append(n8);
        stringBuilder.append("x");
        stringBuilder.append(n9);
        string2 = stringBuilder.toString();
        String[] stringArray = new String[]{string2};
        a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
        AbsNotificationRenderer absNotificationRenderer = this.b;
        Context context = this.c;
        LocalPushMessage localPushMessage = this.a;
        AbsNotificationRenderer.A(absNotificationRenderer, context, localPushMessage, bitmap2, null, 8, null);
    }
}

