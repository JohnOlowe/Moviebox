package com.transsion.mpush.core.renderer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushImageLoader;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.MsgShowStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public abstract class AbsNotificationRenderer extends i implements INotificationRenderer {

    /* renamed from: d  reason: collision with root package name */
    public static final a f56434d = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final n0 f56435c = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements IPushImageLoader.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalPushMessage f56436a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AbsNotificationRenderer f56437b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f56438c;

        b(LocalPushMessage localPushMessage, AbsNotificationRenderer absNotificationRenderer, Context context) {
            this.f56436a = localPushMessage;
            this.f56437b = absNotificationRenderer;
            this.f56438c = context;
        }

        public void onFailed(Exception exc) {
            a.C0299a aVar = lg.a.f27369a;
            String messageId = this.f56436a.getMessageId();
            a.C0299a.l(aVar, "M_PUSH_SDK", "【渲染层】图片加载失败，消息ID：" + messageId + "，异常：" + exc, false, 4, (Object) null);
            AbsNotificationRenderer.A(this.f56437b, this.f56438c, this.f56436a, (Bitmap) null, (Object) null, 8, (Object) null);
        }

        public void onSuccess(Bitmap bitmap) {
            Intrinsics.h(bitmap, "bitmap");
            a.C0299a aVar = lg.a.f27369a;
            String messageId = this.f56436a.getMessageId();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【渲染层】图片加载成功，消息ID：" + messageId + "，图片尺寸：" + width + "x" + height}, false, 4, (Object) null);
            AbsNotificationRenderer.A(this.f56437b, this.f56438c, this.f56436a, bitmap, (Object) null, 8, (Object) null);
        }
    }

    public static /* synthetic */ void A(AbsNotificationRenderer absNotificationRenderer, Context context, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj, int i11, Object obj2) {
        if (obj2 == null) {
            if ((i11 & 8) != 0) {
                obj = null;
            }
            absNotificationRenderer.z(context, localPushMessage, bitmap, obj);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: internalShow");
    }

    /* access modifiers changed from: private */
    public static final Unit B(AbsNotificationRenderer absNotificationRenderer, Context context, String str) {
        absNotificationRenderer.r(context, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G(AbsNotificationRenderer absNotificationRenderer, Context context, String str) {
        absNotificationRenderer.r(context, str);
        return Unit.f74408a;
    }

    public void C(Context context, LocalPushMessage localPushMessage, String str, Exception exc) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Intrinsics.h(exc, "e");
    }

    public void D(NotificationCompat.m mVar, LocalPushMessage localPushMessage, Bitmap bitmap) {
        Intrinsics.h(mVar, "builder");
        Intrinsics.h(localPushMessage, "message");
    }

    public void E(Context context, LocalPushMessage localPushMessage, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        ln.b.f62645a.k(context, localPushMessage, str, str2);
    }

    /* access modifiers changed from: protected */
    public void F(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "msgBean");
        t1 unused = k.d(this.f56435c, (CoroutineContext) null, (CoroutineStart) null, new AbsNotificationRenderer$updateMsgStatus$1(localPushMessage, context, (Continuation<? super AbsNotificationRenderer$updateMsgStatus$1>) null), 3, (Object) null);
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
        String t11 = t();
        d(context, t11, new b(this, context, t11));
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
    }

    /* access modifiers changed from: protected */
    public void r(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        c(context, str, u(), 4, context.getString(R$string.push_channel_standard_desc));
    }

    public PendingIntent s(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    public void show(Context context, LocalPushMessage localPushMessage) {
        Context context2 = context;
        LocalPushMessage localPushMessage2 = localPushMessage;
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage2, "message");
        a.C0299a aVar = lg.a.f27369a;
        String messageId = localPushMessage.getMessageId();
        String style = localPushMessage.getStyle();
        String title = localPushMessage.getTitle();
        a.C0299a.l(aVar, "M_PUSH_SDK", "【渲染层】开始渲染通知，消息ID：" + messageId + "，消息类型：" + style + "，标题：" + title, false, 4, (Object) null);
        String x10 = x(localPushMessage2);
        int y10 = y(context, localPushMessage);
        if (x10 == null || x10.length() == 0) {
            String messageId2 = localPushMessage.getMessageId();
            a.C0299a.f(aVar, "M_PUSH_SDK", "【渲染层】消息无图片，直接展示，消息ID：" + messageId2, false, 4, (Object) null);
            A(this, context, localPushMessage, (Bitmap) null, (Object) null, 8, (Object) null);
            return;
        }
        String messageId3 = localPushMessage.getMessageId();
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【渲染层】开始加载图片，消息ID：" + messageId3 + "，图片URL：" + x10}, false, 4, (Object) null);
        ln.a.f62636a.f().loadImage(context, x10, Integer.valueOf(y10), new b(localPushMessage2, this, context));
    }

    /* access modifiers changed from: protected */
    public String t() {
        return "push_sdk_standard_channel";
    }

    /* access modifiers changed from: protected */
    public String u() {
        String string = Utils.a().getString(R$string.push_channel_standard_name);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    /* access modifiers changed from: protected */
    public String x(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        List<String> imageArray = localPushMessage.getImageArray();
        if (!imageArray.isEmpty()) {
            return imageArray.get(0);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int y(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        if (Intrinsics.c(localPushMessage.getStyle(), LocalPushMessage.STYLE_VERTICAL_TYPE)) {
            return a0.a(100.0f);
        }
        return y.e() - a0.a(80.0f);
    }

    public final void z(Context context, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        boolean z10;
        RemoteViews remoteViews;
        String str;
        RemoteViews remoteViews2;
        RemoteViews remoteViews3;
        Context context2 = context;
        LocalPushMessage localPushMessage2 = localPushMessage;
        Bitmap bitmap2 = bitmap;
        Intrinsics.h(context2, "context");
        Intrinsics.h(localPushMessage2, "message");
        a.C0299a aVar = lg.a.f27369a;
        if (bitmap2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, "M_PUSH_SDK", "[AbsNotificationRenderer] internalShow -> Start. Bitmap Present: " + z10, false, 4, (Object) null);
        String t11 = t();
        try {
            String d11 = d(context2, t11, new a(this, context2, t11));
            try {
                NotificationCompat.m J = a(context2, d11).J(g());
                Intrinsics.g(J, "setSmallIcon(...)");
                String str2 = null;
                if (localPushMessage.isRefresh()) {
                    a.C0299a.f(aVar, "M_PUSH_SDK", "【渲染层】静默刷新模式，关闭声音和震动，消息ID：" + localPushMessage.getMessageId(), false, 4, (Object) null);
                    J.F(true);
                    J.t(0);
                    str2 = null;
                    J.K((Uri) null);
                    J.N(new long[]{0});
                } else {
                    J.t(-1);
                }
                Integer v11 = v(localPushMessage2);
                Integer w11 = w(localPushMessage2);
                if (v11 == null && w11 == null) {
                    remoteViews = str2;
                    a.C0299a.f(aVar, "M_PUSH_SDK", "【渲染层】使用默认样式，消息ID：" + localPushMessage.getMessageId(), false, 4, (Object) null);
                    D(J, localPushMessage2, bitmap2);
                } else {
                    remoteViews = str2;
                    a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【渲染层】使用自定义布局，消息ID：" + localPushMessage.getMessageId() + "，收起态ID：" + v11 + "，展开态ID：" + w11}, false, 4, (Object) null);
                    String packageName = context.getPackageName();
                    if (v11 != null) {
                        RemoteViews remoteViews4 = new RemoteViews(packageName, v11.intValue());
                        J.s(remoteViews4);
                        remoteViews2 = remoteViews4;
                    } else {
                        remoteViews2 = remoteViews;
                    }
                    if (w11 != null) {
                        RemoteViews remoteViews5 = new RemoteViews(packageName, w11.intValue());
                        J.r(remoteViews5);
                        remoteViews3 = remoteViews5;
                    } else {
                        remoteViews3 = remoteViews;
                    }
                    J.L(new NotificationCompat.o());
                    q(context, remoteViews2, remoteViews3, localPushMessage, bitmap, obj);
                }
                PendingIntent s11 = s(context, localPushMessage);
                if (s11 == null) {
                    int e11 = e(localPushMessage.getMessageId());
                    s11 = i.n(this, context, b(context2, localPushMessage2, e11, d11), e11, false, 8, (Object) null);
                }
                J.o(s11);
                int e12 = e(localPushMessage.getMessageId());
                a.C0299a.l(aVar, "M_PUSH_SDK", "【渲染层】通知发送成功，消息ID：" + localPushMessage.getMessageId() + "，通知ID：" + e12, false, 4, (Object) null);
                i(context2, e12, J);
                if (localPushMessage.getMessageId() != null) {
                    F(context, localPushMessage);
                }
                a.C0299a.f(aVar, "M_PUSH_SDK", "[AbsNotificationRenderer] internalShow ->refresh msg can:" + localPushMessage.isRefresh(), false, 4, (Object) null);
                if (!localPushMessage.isRefresh()) {
                    if (bitmap2 == null) {
                        str = MsgShowStatus.STATUS_IMG_ERROR;
                    } else {
                        str = remoteViews;
                    }
                    E(context2, localPushMessage2, d11, str);
                    if (ln.a.f62636a.i().getEnableRefresh()) {
                        Intent intent = new Intent("com.transsion.mpush.action.NEW_MESSAGE");
                        intent.putExtra("message", localPushMessage2);
                        r1.a.b(context).d(intent);
                        a.C0299a.f(aVar, "M_PUSH_SDK", "[AbsNotificationRenderer] internalShow -> Broadcast sent for refresh", false, 4, (Object) null);
                    }
                }
            } catch (Exception e13) {
                e = e13;
                t11 = d11;
                a.C0299a.l(lg.a.f27369a, "M_PUSH_SDK", "[AbsNotificationRenderer] internalShow -> Failed: " + e, false, 4, (Object) null);
                e.printStackTrace();
                C(context2, localPushMessage2, t11, e);
            }
        } catch (Exception e14) {
            e = e14;
            a.C0299a.l(lg.a.f27369a, "M_PUSH_SDK", "[AbsNotificationRenderer] internalShow -> Failed: " + e, false, 4, (Object) null);
            e.printStackTrace();
            C(context2, localPushMessage2, t11, e);
        }
    }
}
