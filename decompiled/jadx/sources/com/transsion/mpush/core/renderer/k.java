package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.MsgShowStatus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ln.b;

/* compiled from: source */
public class k extends AbsNotificationRenderer {

    /* renamed from: f  reason: collision with root package name */
    public static final a f56461f = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f56462e = LazyKt.b(new j());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final s I() {
        return (s) this.f56462e.getValue();
    }

    /* access modifiers changed from: private */
    public static final s J() {
        return new s();
    }

    public void C(Context context, LocalPushMessage localPushMessage, String str, Exception exc) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Intrinsics.h(exc, "e");
        a.C0299a aVar = lg.a.f27369a;
        String messageId = localPushMessage.getMessageId();
        a.C0299a.l(aVar, "M_PUSH_SDK", "【FCM渲染】消息图片加载失败，消息ID：" + messageId + "，异常：" + exc, false, 4, (Object) null);
        b.f62645a.d(localPushMessage.getMessageId(), false);
    }

    public void D(NotificationCompat.m mVar, LocalPushMessage localPushMessage, Bitmap bitmap) {
        Intrinsics.h(mVar, "builder");
        Intrinsics.h(localPushMessage, "message");
        I().D(mVar, localPushMessage, bitmap);
    }

    public void E(Context context, LocalPushMessage localPushMessage, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        if (str2 == null) {
            str2 = MsgShowStatus.STATUS_OK;
        }
        boolean isShowStatus = MsgShowStatus.INSTANCE.isShowStatus(str2);
        a.C0299a aVar = lg.a.f27369a;
        String messageId = localPushMessage.getMessageId();
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【FCM渲染】消息展示埋点上报，消息ID：" + messageId + "，showStatus：" + str2 + "，成功：" + isShowStatus}, false, 4, (Object) null);
        b.f62645a.d(localPushMessage.getMessageId(), isShowStatus);
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        I().q(context, remoteViews, remoteViews2, localPushMessage, bitmap, obj);
    }

    /* access modifiers changed from: protected */
    public String t() {
        return "push_sdk_fcm_channel";
    }

    /* access modifiers changed from: protected */
    public String u() {
        String string = Utils.a().getString(R$string.push_channel_fcm_name);
        Intrinsics.g(string, "getString(...)");
        return string;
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
