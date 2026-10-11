package com.transsion.push.feature.activate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import java.util.concurrent.CancellationException;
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
import org.json.JSONObject;

/* compiled from: source */
public final class ActivateNotificationRenderer extends AbsNotificationRenderer {

    /* renamed from: f  reason: collision with root package name */
    public static final a f59688f = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final n0 f59689e = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void L(Context context, RemoteViews remoteViews, PsActivateBean psActivateBean, LocalPushMessage localPushMessage, Bitmap bitmap) {
        String str;
        String str2;
        String str3;
        int i11 = R$id.notification_title_tv;
        int i12 = R$string.notification_activate_title;
        if (psActivateBean == null || (str = psActivateBean.getAppName()) == null) {
            str = localPushMessage.getTitle();
        }
        remoteViews.setTextViewText(i11, context.getString(i12, new Object[]{str}));
        int i13 = R$id.notification_content_tv;
        int i14 = R$string.notification_activate_content;
        if (psActivateBean == null || (str2 = psActivateBean.getAppName()) == null) {
            str2 = localPushMessage.getTitle();
        }
        remoteViews.setTextViewText(i13, context.getString(i14, new Object[]{str2}));
        int i15 = R$id.btn_activate_cta;
        if (psActivateBean == null || (str3 = psActivateBean.getButtonText()) == null) {
            str3 = "OPEN";
        }
        remoteViews.setTextViewText(i15, str3);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(R$id.iv_activate_icon, bitmap);
        }
    }

    private final Bitmap M(Bitmap bitmap, float f11) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight()), f11, f11, paint);
        return createBitmap;
    }

    private final String O(String str, String str2) {
        try {
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("clickArea", str2);
            String jSONObject2 = jSONObject.toString();
            Intrinsics.e(jSONObject2);
            return jSONObject2;
        } catch (Exception unused) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("clickArea", str2);
            String jSONObject4 = jSONObject3.toString();
            Intrinsics.e(jSONObject4);
            return jSONObject4;
        }
    }

    /* access modifiers changed from: private */
    public final void P(Context context, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        PsActivateBean psActivateBean;
        String str;
        Context context2 = context;
        LocalPushMessage localPushMessage2 = localPushMessage;
        Object obj2 = obj;
        String d11 = d(context2, "push_sdk_activate_channel", new a(this, context2));
        NotificationCompat.m a11 = a(context2, d11);
        a11.J(g());
        if (localPushMessage.isRefresh()) {
            a11.F(true);
            a11.t(0);
            a11.K((Uri) null);
            a11.N(new long[]{0});
        } else {
            a11.t(-1);
        }
        a11.q(localPushMessage.getTitle());
        a11.p(localPushMessage.getDesc());
        int intValue = v(localPushMessage2).intValue();
        int intValue2 = w(localPushMessage2).intValue();
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), intValue);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), intValue2);
        a11.s(remoteViews);
        a11.r(remoteViews2);
        a11.L(new NotificationCompat.o());
        q(context, remoteViews, remoteViews2, localPushMessage, bitmap, obj);
        int e11 = e(localPushMessage.getMessageId());
        PendingIntent s11 = s(context, localPushMessage);
        if (s11 == null) {
            Intent b11 = b(context2, localPushMessage2, e11, d11);
            if (obj2 instanceof PsActivateBean) {
                psActivateBean = (PsActivateBean) obj2;
            } else {
                psActivateBean = null;
            }
            if (psActivateBean != null) {
                str = psActivateBean.getPackageName();
            } else {
                str = null;
            }
            if (str != null) {
                S(b11, str, "content", localPushMessage2);
            }
            s11 = m(context2, b11, e11, false);
        }
        a11.o(s11);
        i(context2, e11, a11);
        F(context, localPushMessage);
        E(context2, localPushMessage2, d11, (String) null);
    }

    /* access modifiers changed from: private */
    public static final Unit Q(ActivateNotificationRenderer activateNotificationRenderer, Context context) {
        activateNotificationRenderer.r(context, "push_sdk_activate_channel");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final Bitmap R(Bitmap bitmap, int i11) {
        if (bitmap == null) {
            return null;
        }
        float f11 = (float) i11;
        float min = Math.min(f11 / ((float) bitmap.getWidth()), f11 / ((float) bitmap.getHeight()));
        if (min >= 1.0f) {
            return bitmap;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * min), (int) (((float) bitmap.getHeight()) * min), true);
    }

    private final void S(Intent intent, String str, String str2, LocalPushMessage localPushMessage) {
        Intent intent2 = intent;
        String str3 = str2;
        String O = O(localPushMessage.getExtraMap(), str3);
        intent2.putExtra("target_package_name", str);
        intent2.putExtra("clickArea", str3);
        intent2.putExtra("msg_extra_map", O);
        String deeplink = localPushMessage.getDeeplink();
        if (deeplink != null) {
            intent2.putExtra("deeplink", deeplink);
        }
        intent2.putExtra("push_message", LocalPushMessage.copy$default(localPushMessage, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, false, false, O, false, 0, 229375, (Object) null));
    }

    public void E(Context context, LocalPushMessage localPushMessage, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        super.E(context, localPushMessage, str, str2);
        ActivatePushFeature.f59690d.b(context);
    }

    public final void N() {
        o0.d(this.f59689e, (CancellationException) null, 1, (Object) null);
    }

    public final void T(Context context, LocalPushMessage localPushMessage, PsActivateBean psActivateBean) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Intrinsics.h(psActivateBean, "adBean");
        String iconUrl = psActivateBean.getIconUrl();
        if (iconUrl == null || iconUrl.length() == 0) {
            P(context, localPushMessage, (Bitmap) null, psActivateBean);
            return;
        }
        t1 unused = k.d(this.f59689e, (CoroutineContext) null, (CoroutineStart) null, new ActivateNotificationRenderer$show$1(this, context, iconUrl, localPushMessage, psActivateBean, (Continuation<? super ActivateNotificationRenderer$show$1>) null), 3, (Object) null);
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        PsActivateBean psActivateBean;
        String packageName;
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Bitmap bitmap2 = null;
        if (obj instanceof PsActivateBean) {
            psActivateBean = (PsActivateBean) obj;
        } else {
            psActivateBean = null;
        }
        if (bitmap != null) {
            bitmap2 = M(bitmap, (float) a0.a(8.0f));
        }
        if (remoteViews != null) {
            L(context, remoteViews, psActivateBean, localPushMessage, bitmap2);
        }
        if (remoteViews2 != null) {
            L(context, remoteViews2, psActivateBean, localPushMessage, bitmap2);
        }
        if (psActivateBean != null && (packageName = psActivateBean.getPackageName()) != null) {
            int e11 = e(localPushMessage.getMessageId()) + 1;
            Intent b11 = b(context, localPushMessage, e11, t());
            S(b11, packageName, "button", localPushMessage);
            PendingIntent m11 = m(context, b11, e11, false);
            if (remoteViews != null) {
                remoteViews.setOnClickPendingIntent(R$id.btn_activate_cta, m11);
            }
            if (remoteViews2 != null) {
                remoteViews2.setOnClickPendingIntent(R$id.btn_activate_cta, m11);
            }
        }
    }

    public void show(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        a.C0299a.z(lg.a.f27369a, "ActivateNotificationRenderer", "不应直接调用，请使用 show(context, message, adBean)", false, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public String t() {
        return "push_sdk_activate_channel";
    }

    /* access modifiers changed from: protected */
    public String u() {
        return "激活广告推送";
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return Integer.valueOf(R$layout.notification_activate);
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return Integer.valueOf(R$layout.notification_activate);
    }
}
