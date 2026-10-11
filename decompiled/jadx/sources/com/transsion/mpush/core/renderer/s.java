package com.transsion.mpush.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.mpush.R$id;
import com.transsion.mpush.R$layout;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.utils.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ln.a;

/* compiled from: source */
public final class s extends AbsNotificationRenderer {

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f56464e = LazyKt.b(new l());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f56465f = LazyKt.b(new m());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56466g = LazyKt.b(new n());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f56467h = LazyKt.b(new o());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56468i = LazyKt.b(new p());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f56469j = LazyKt.b(new q());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f56470k = LazyKt.b(new r(this));

    /* access modifiers changed from: private */
    public static final int O() {
        return a0.a(100.0f);
    }

    /* access modifiers changed from: private */
    public static final int P() {
        return a0.a(168.0f);
    }

    /* access modifiers changed from: private */
    public static final int Q() {
        return a0.a(40.0f);
    }

    /* access modifiers changed from: private */
    public static final float R() {
        return (float) a0.a(4.0f);
    }

    /* access modifiers changed from: private */
    public static final int S() {
        return a0.a(56.0f);
    }

    /* access modifiers changed from: private */
    public static final int T() {
        return a0.a(71.0f);
    }

    private final Bitmap U(Context context, Bitmap bitmap, boolean z10) {
        int b02;
        int W;
        if (z10) {
            b02 = a0();
        } else {
            b02 = b0();
        }
        int i11 = b02;
        if (z10) {
            W = V();
        } else {
            W = W();
        }
        Bitmap b11 = c.b(c.f56514a, context, bitmap, i11, W, a.f62636a.i().getDefaultImgRes(), (int) X(), false, 64, (Object) null);
        if (b11 == null) {
            return bitmap;
        }
        return b11;
    }

    private final int V() {
        return ((Number) this.f56464e.getValue()).intValue();
    }

    private final int W() {
        return ((Number) this.f56465f.getValue()).intValue();
    }

    private final float X() {
        return ((Number) this.f56466g.getValue()).floatValue();
    }

    private final int Y() {
        return ((Number) this.f56467h.getValue()).intValue();
    }

    private final int Z() {
        return ((Number) this.f56468i.getValue()).intValue();
    }

    private final int a0() {
        return ((Number) this.f56469j.getValue()).intValue();
    }

    private final int b0() {
        return ((Number) this.f56470k.getValue()).intValue();
    }

    private final Bitmap c0(Context context, Bitmap bitmap, boolean z10) {
        int V;
        if (z10) {
            V = Y();
        } else {
            V = V();
        }
        int i11 = V;
        Context context2 = context;
        Bitmap bitmap2 = bitmap;
        Bitmap b11 = c.b(c.f56514a, context2, bitmap2, i11, Z(), a.f62636a.i().getDefaultImgRes(), (int) X(), false, 64, (Object) null);
        if (b11 == null) {
            return bitmap;
        }
        return b11;
    }

    private final boolean d0(LocalPushMessage localPushMessage) {
        return !Intrinsics.c(localPushMessage.getStyle(), "101");
    }

    /* access modifiers changed from: private */
    public static final int e0(s sVar) {
        return y.e() - sVar.V();
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        String str;
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        boolean d02 = d0(localPushMessage);
        a.C0299a aVar = lg.a.f27369a;
        String messageId = localPushMessage.getMessageId();
        if (d02) {
            str = "竖屏";
        } else {
            str = "横屏";
        }
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【本地渲染】开始绑定自定义视图，消息ID：" + messageId + "，类型：" + str}, false, 4, (Object) null);
        if (remoteViews2 != null) {
            remoteViews2.setTextViewText(R$id.push_notification_title, localPushMessage.getTitle());
            remoteViews2.setTextViewText(R$id.push_notification_content, localPushMessage.getDesc());
            remoteViews2.setImageViewBitmap(R$id.push_notification_cimage, U(context, bitmap, d02));
        }
        if (remoteViews != null) {
            remoteViews.setTextViewText(R$id.push_notification_title, localPushMessage.getTitle());
            remoteViews.setImageViewBitmap(R$id.push_notification_cimage, c0(context, bitmap, d02));
        }
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【本地渲染】视图绑定完成"}, false, 4, (Object) null);
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        if (d0(localPushMessage)) {
            return Integer.valueOf(R$layout.push_sdk_notification_portrait_collapsed);
        }
        return Integer.valueOf(R$layout.push_sdk_notification_collapsed);
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        if (d0(localPushMessage)) {
            return Integer.valueOf(R$layout.push_sdk_notification_portrait);
        }
        return Integer.valueOf(R$layout.push_sdk_notification_landscape);
    }
}
