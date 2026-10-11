/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import com.blankj.utilcode.util.Utils;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.MsgShowStatus;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.renderer.j;
import com.transsion.mpush.core.renderer.k$a;
import com.transsion.mpush.core.renderer.s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ln.b;

public class k
extends AbsNotificationRenderer {
    public static final k$a f;
    private final Lazy e;

    static {
        k$a k$a;
        f = k$a = new k$a(null);
    }

    public k() {
        Object object = new j();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ s H() {
        return k.J();
    }

    private final s I() {
        return (s)this.e.getValue();
    }

    private static final s J() {
        s s8 = new s();
        return s8;
    }

    public void C(Context object, LocalPushMessage object2, String charSequence, Exception exception) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "message");
        Intrinsics.h(exception, "e");
        a$a a$a = a.a;
        object = ((LocalPushMessage)object2).getMessageId();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("\u3010FCM\u6e32\u67d3\u3011\u6d88\u606f\u56fe\u7247\u52a0\u8f7d\u5931\u8d25\uff0c\u6d88\u606fID\uff1a");
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append("\uff0c\u5f02\u5e38\uff1a");
        ((StringBuilder)charSequence).append(exception);
        String string2 = ((StringBuilder)charSequence).toString();
        a$a.l(a$a, "M_PUSH_SDK", string2, false, 4, null);
        object = b.a;
        object2 = ((LocalPushMessage)object2).getMessageId();
        ((b)object).d((String)object2, false);
    }

    public void D(NotificationCompat$m notificationCompat$m, LocalPushMessage localPushMessage, Bitmap bitmap2) {
        Intrinsics.h(notificationCompat$m, "builder");
        Intrinsics.h(localPushMessage, "message");
        this.I().D(notificationCompat$m, localPushMessage, bitmap2);
    }

    public void E(Context object, LocalPushMessage object2, String object3, String string2) {
        object3 = "context";
        Intrinsics.h(object, (String)object3);
        object = "message";
        Intrinsics.h(object2, (String)object);
        if (string2 == null) {
            string2 = "200";
        }
        boolean bl = MsgShowStatus.INSTANCE.isShowStatus(string2);
        a$a a$a = a.a;
        object3 = ((LocalPushMessage)object2).getMessageId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010FCM\u6e32\u67d3\u3011\u6d88\u606f\u5c55\u793a\u57cb\u70b9\u4e0a\u62a5\uff0c\u6d88\u606fID\uff1a");
        stringBuilder.append((String)object3);
        stringBuilder.append("\uff0cshowStatus\uff1a");
        stringBuilder.append(string2);
        stringBuilder.append("\uff0c\u6210\u529f\uff1a");
        stringBuilder.append(bl);
        object3 = stringBuilder.toString();
        String[] stringArray = new String[]{object3};
        a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
        object3 = b.a;
        object2 = ((LocalPushMessage)object2).getMessageId();
        ((b)object3).d((String)object2, bl);
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        this.I().q(context, remoteViews, remoteViews2, localPushMessage, bitmap2, object);
    }

    protected String t() {
        return "push_sdk_fcm_channel";
    }

    protected String u() {
        Object object = Utils.a();
        int n8 = R$string.push_channel_fcm_name;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return object;
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return this.I().v(localPushMessage);
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return this.I().w(localPushMessage);
    }
}

