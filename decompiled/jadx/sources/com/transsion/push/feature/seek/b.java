package com.transsion.push.feature.seek;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.renderer.s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends AbsNotificationRenderer {

    /* renamed from: f  reason: collision with root package name */
    public static final a f59701f = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f59702e = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final s I() {
        return (s) this.f59702e.getValue();
    }

    /* access modifiers changed from: private */
    public static final s J() {
        return new s();
    }

    public void E(Context context, LocalPushMessage localPushMessage, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        super.E(context, localPushMessage, str, str2);
        SeekPushFeature.f59697d.b(context);
    }

    /* access modifiers changed from: protected */
    public NotificationCompat.m a(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        NotificationCompat.m l11 = super.a(context, str).E(true).l(false);
        Intrinsics.g(l11, "setAutoCancel(...)");
        return l11;
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        I().q(context, remoteViews, remoteViews2, localPushMessage, bitmap, obj);
    }

    /* access modifiers changed from: protected */
    public String t() {
        return "push_sdk_seek_channel";
    }

    /* access modifiers changed from: protected */
    public String u() {
        return "求片推送";
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return I().v(localPushMessage);
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return I().w(localPushMessage);
    }
}
