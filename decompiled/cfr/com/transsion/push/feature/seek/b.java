/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.seek;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.renderer.s;
import com.transsion.push.feature.seek.SeekPushFeature;
import com.transsion.push.feature.seek.a;
import com.transsion.push.feature.seek.b$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends AbsNotificationRenderer {
    public static final b$a f;
    private final Lazy e;

    static {
        b$a b$a;
        f = b$a = new b$a(null);
    }

    public b() {
        Object object = new a();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ s H() {
        return b.J();
    }

    private final s I() {
        return (s)this.e.getValue();
    }

    private static final s J() {
        s s8 = new s();
        return s8;
    }

    public void E(Context context, LocalPushMessage localPushMessage, String string2, String string3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        super.E(context, localPushMessage, string2, string3);
        SeekPushFeature.d.b(context);
    }

    protected NotificationCompat$m a(Context object, String string2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(string2, "channelId");
        object = super.a((Context)object, string2).E(true).l(false);
        Intrinsics.g(object, "setAutoCancel(...)");
        return object;
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        this.I().q(context, remoteViews, remoteViews2, localPushMessage, bitmap2, object);
    }

    protected String t() {
        return "push_sdk_seek_channel";
    }

    protected String u() {
        return "\u6c42\u7247\u63a8\u9001";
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

