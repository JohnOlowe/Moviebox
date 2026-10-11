/*
 * Decompiled with CFR 0.152.
 */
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
import android.os.Parcelable;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.NotificationCompat$o;
import androidx.core.app.NotificationCompat$p;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.push.feature.activate.ActivateNotificationRenderer$a;
import com.transsion.push.feature.activate.ActivateNotificationRenderer$show$1;
import com.transsion.push.feature.activate.ActivatePushFeature;
import com.transsion.push.feature.activate.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import org.json.JSONObject;

public final class ActivateNotificationRenderer
extends AbsNotificationRenderer {
    public static final ActivateNotificationRenderer$a f;
    private final n0 e;

    static {
        ActivateNotificationRenderer$a activateNotificationRenderer$a;
        f = activateNotificationRenderer$a = new ActivateNotificationRenderer$a(null);
    }

    public ActivateNotificationRenderer() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.e = object = o0.a(object.plus(i02));
    }

    public static /* synthetic */ Unit H(ActivateNotificationRenderer activateNotificationRenderer, Context context) {
        return ActivateNotificationRenderer.Q(activateNotificationRenderer, context);
    }

    public static final /* synthetic */ void I(ActivateNotificationRenderer activateNotificationRenderer, Context context, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        activateNotificationRenderer.P(context, localPushMessage, bitmap2, object);
    }

    public static final /* synthetic */ Bitmap J(ActivateNotificationRenderer activateNotificationRenderer, Bitmap bitmap2, int n8) {
        return activateNotificationRenderer.R(bitmap2, n8);
    }

    public static final /* synthetic */ Object K(ActivateNotificationRenderer activateNotificationRenderer, Context context, String string2, Integer n8, Continuation continuation) {
        return activateNotificationRenderer.j(context, string2, n8, continuation);
    }

    private final void L(Context object, RemoteViews remoteViews, PsActivateBean object2, LocalPushMessage objectArray, Bitmap bitmap2) {
        String string2;
        int n8 = 1;
        int n9 = R$id.notification_title_tv;
        int n10 = R$string.notification_activate_title;
        if (object2 == null || (string2 = ((PsActivateBean)object2).getAppName()) == null) {
            string2 = objectArray.getTitle();
        }
        Object[] objectArray2 = new Object[n8];
        objectArray2[0] = string2;
        String string3 = ((Context)object).getString(n10, objectArray2);
        remoteViews.setTextViewText(n9, string3);
        n9 = R$id.notification_content_tv;
        n10 = R$string.notification_activate_content;
        if (object2 == null || (string2 = ((PsActivateBean)object2).getAppName()) == null) {
            string2 = objectArray.getTitle();
        }
        objectArray = new Object[n8];
        objectArray[0] = string2;
        object = ((Context)object).getString(n10, objectArray);
        remoteViews.setTextViewText(n9, (CharSequence)object);
        int n11 = R$id.btn_activate_cta;
        if (object2 == null || (object2 = ((PsActivateBean)object2).getButtonText()) == null) {
            object2 = "OPEN";
        }
        remoteViews.setTextViewText(n11, (CharSequence)object2);
        if (bitmap2 != null) {
            n11 = R$id.iv_activate_icon;
            remoteViews.setImageViewBitmap(n11, bitmap2);
        }
    }

    private final Bitmap M(Bitmap bitmap2, float f9) {
        int n8 = bitmap2.getWidth();
        int n9 = bitmap2.getHeight();
        Object object = Bitmap.Config.ARGB_8888;
        Bitmap bitmap3 = Bitmap.createBitmap(n8, n9, (Bitmap.Config)((Object)object));
        Canvas canvas = new Canvas(bitmap3);
        object = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        Object object2 = new BitmapShader(bitmap2, tileMode, tileMode);
        ((Paint)object).setShader((Shader)object2);
        float f10 = bitmap2.getWidth();
        float f11 = bitmap2.getHeight();
        object2 = new RectF(0.0f, 0.0f, f10, f11);
        canvas.drawRoundRect((RectF)object2, f9, f9, (Paint)object);
        return bitmap3;
    }

    private final String O(String object, String string2) {
        String string3 = "clickArea";
        if (object == null) {
            object = "{}";
        }
        JSONObject jSONObject = new JSONObject((String)object);
        jSONObject.put(string3, string2);
        object = jSONObject.toString();
        try {
            Intrinsics.e(object);
        }
        catch (Exception exception) {
            object = new JSONObject();
            ((JSONObject)object).put(string3, string2);
            object = ((JSONObject)object).toString();
            Intrinsics.e(object);
        }
        return object;
    }

    private final void P(Context context, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        Object object2;
        Context context2 = context;
        LocalPushMessage localPushMessage2 = localPushMessage;
        Object object3 = object;
        int n8 = 1;
        Object object4 = new a(this, context);
        Object object5 = "push_sdk_activate_channel";
        String string2 = this.d(context, (String)object5, (Function0)object4);
        NotificationCompat$m notificationCompat$m = this.a(context, string2);
        int n9 = this.g();
        notificationCompat$m.J(n9);
        n9 = localPushMessage.isRefresh() ? 1 : 0;
        if (n9 != 0) {
            notificationCompat$m.F(n8 != 0);
            notificationCompat$m.t(0);
            notificationCompat$m.K(null);
            object2 = new long[n8];
            long l8 = 0L;
            object2[0] = l8;
            notificationCompat$m.N((long[])object2);
        } else {
            n8 = -1;
            notificationCompat$m.t(n8);
        }
        object2 = localPushMessage.getTitle();
        notificationCompat$m.q((CharSequence)object2);
        object2 = localPushMessage.getDesc();
        notificationCompat$m.p((CharSequence)object2);
        n8 = this.v(localPushMessage2);
        n9 = this.w(localPushMessage2);
        Object object6 = context.getPackageName();
        object5 = new RemoteViews((String)object6, n8);
        object2 = context.getPackageName();
        object6 = new RemoteViews((String)object2, n9);
        notificationCompat$m.s((RemoteViews)object5);
        notificationCompat$m.r((RemoteViews)object6);
        object2 = new NotificationCompat$o();
        notificationCompat$m.L((NotificationCompat$p)object2);
        object2 = this;
        object4 = context;
        this.q(context, (RemoteViews)object5, (RemoteViews)object6, localPushMessage, bitmap2, object);
        object2 = localPushMessage.getMessageId();
        n8 = this.e((String)object2);
        object4 = this.s(context, localPushMessage);
        if (object4 == null) {
            object4 = this.b(context2, localPushMessage2, n8, string2);
            boolean bl = object3 instanceof PsActivateBean;
            if (bl) {
                object5 = object3;
                object5 = (PsActivateBean)object3;
            } else {
                bl = false;
                object5 = null;
            }
            if (object5 != null) {
                object5 = ((PsActivateBean)object5).getPackageName();
            } else {
                bl = false;
                object5 = null;
            }
            if (object5 != null) {
                object6 = "content";
                this.S((Intent)object4, (String)object5, (String)object6, localPushMessage2);
            }
            object4 = this.m(context2, (Intent)object4, n8, false);
        }
        notificationCompat$m.o((PendingIntent)object4);
        this.i(context2, n8, notificationCompat$m);
        this.F(context, localPushMessage);
        this.E(context2, localPushMessage2, string2, null);
    }

    private static final Unit Q(ActivateNotificationRenderer activateNotificationRenderer, Context context) {
        activateNotificationRenderer.r(context, "push_sdk_activate_channel");
        return Unit.a;
    }

    private final Bitmap R(Bitmap bitmap2, int n8) {
        if (bitmap2 == null) {
            return null;
        }
        float f9 = n8;
        float f10 = bitmap2.getWidth();
        f10 = f9 / f10;
        int n9 = bitmap2.getHeight();
        float f11 = n9;
        f9 /= f11;
        float f12 = (f9 = Math.min(f10, f9)) - (f10 = 1.0f);
        float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f13 >= 0) {
            return bitmap2;
        }
        f13 = (int)((float)bitmap2.getWidth() * f9);
        n8 = (int)((float)bitmap2.getHeight() * f9);
        return Bitmap.createScaledBitmap(bitmap2, (int)f13, n8, true);
    }

    private final void S(Intent intent, String string2, String string3, LocalPushMessage localPushMessage) {
        Intent intent2 = intent;
        Object object = string3;
        String string4 = localPushMessage.getExtraMap();
        string4 = this.O(string4, string3);
        intent.putExtra("target_package_name", string2);
        Object object2 = "clickArea";
        intent.putExtra((String)object2, string3);
        intent.putExtra("msg_extra_map", string4);
        object = localPushMessage.getDeeplink();
        if (object != null) {
            object2 = "deeplink";
            intent.putExtra((String)object2, (String)object);
        }
        object2 = localPushMessage;
        object = LocalPushMessage.copy$default(localPushMessage, 0, null, null, null, null, null, null, null, null, null, 0L, 0, 0L, false, false, string4, false, 0, 229375, null);
        intent2.putExtra("push_message", (Parcelable)object);
    }

    public void E(Context context, LocalPushMessage localPushMessage, String string2, String string3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        super.E(context, localPushMessage, string2, string3);
        ActivatePushFeature.d.b(context);
    }

    public final void N() {
        o0.d(this.e, null, 1, null);
    }

    public final void T(Context context, LocalPushMessage localPushMessage, PsActivateBean psActivateBean) {
        int n8;
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Object object = "adBean";
        Intrinsics.h(psActivateBean, (String)object);
        String string2 = psActivateBean.getIconUrl();
        if (string2 != null && (n8 = string2.length()) != 0) {
            object = this.e;
            ActivateNotificationRenderer$show$1 activateNotificationRenderer$show$1 = new ActivateNotificationRenderer$show$1(this, context, string2, localPushMessage, psActivateBean, null);
            int n9 = 3;
            i.d((n0)object, null, null, activateNotificationRenderer$show$1, n9, null);
        } else {
            n8 = 0;
            object = null;
            this.P(context, localPushMessage, null, psActivateBean);
        }
    }

    public void q(Context object, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap object2, Object object3) {
        int n8;
        Intrinsics.h(object, "context");
        Object object4 = "message";
        Intrinsics.h(localPushMessage, (String)object4);
        int n9 = object3 instanceof PsActivateBean;
        Object object5 = null;
        if (n9 != 0) {
            object3 = (PsActivateBean)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object2 != null) {
            n9 = a0.a(8.0f);
            float f9 = n9;
            object5 = this.M((Bitmap)object2, f9);
        }
        if (remoteViews != null) {
            this.L((Context)object, remoteViews, (PsActivateBean)object3, localPushMessage, (Bitmap)object5);
        }
        if (remoteViews2 != null) {
            this.L((Context)object, remoteViews2, (PsActivateBean)object3, localPushMessage, (Bitmap)object5);
        }
        if (object3 != null && (object2 = ((PsActivateBean)object3).getPackageName()) != null) {
            object3 = localPushMessage.getMessageId();
            n8 = this.e((String)object3) + 1;
            object4 = this.t();
            object4 = this.b((Context)object, localPushMessage, n8, (String)object4);
            object5 = "button";
            this.S((Intent)object4, (String)object2, (String)object5, localPushMessage);
            int n10 = 0;
            localPushMessage = null;
            object = this.m((Context)object, (Intent)object4, n8, false);
            if (remoteViews != null) {
                n10 = R$id.btn_activate_cta;
                remoteViews.setOnClickPendingIntent(n10, (PendingIntent)object);
            }
            if (remoteViews2 != null) {
                int n11 = R$id.btn_activate_cta;
                remoteViews2.setOnClickPendingIntent(n11, (PendingIntent)object);
            }
        }
    }

    public void show(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        a$a.z(lg.a.a, "ActivateNotificationRenderer", "\u4e0d\u5e94\u76f4\u63a5\u8c03\u7528\uff0c\u8bf7\u4f7f\u7528 show(context, message, adBean)", false, 4, null);
    }

    protected String t() {
        return "push_sdk_activate_channel";
    }

    protected String u() {
        return "\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001";
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return R$layout.notification_activate;
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return R$layout.notification_activate;
    }
}

