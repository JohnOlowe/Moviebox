/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.NotificationCompat$o;
import androidx.core.app.NotificationCompat$p;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushImageLoader$Callback;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer$a;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer$b;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer$updateMsgStatus$1;
import com.transsion.mpush.core.renderer.a;
import com.transsion.mpush.core.renderer.b;
import com.transsion.mpush.core.renderer.i;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public abstract class AbsNotificationRenderer
extends i
implements INotificationRenderer {
    public static final AbsNotificationRenderer$a d;
    private final n0 c;

    static {
        AbsNotificationRenderer$a absNotificationRenderer$a;
        d = absNotificationRenderer$a = new AbsNotificationRenderer$a(null);
    }

    public AbsNotificationRenderer() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.c = object = o0.a(object.plus(i02));
    }

    public static /* synthetic */ void A(AbsNotificationRenderer object, Context context, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object2, int n8, Object object3) {
        if (object3 == null) {
            if ((n8 &= 8) != 0) {
                object2 = null;
            }
            ((AbsNotificationRenderer)object).z(context, localPushMessage, bitmap2, object2);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: internalShow");
        throw object;
    }

    private static final Unit B(AbsNotificationRenderer absNotificationRenderer, Context context, String string2) {
        absNotificationRenderer.r(context, string2);
        return Unit.a;
    }

    private static final Unit G(AbsNotificationRenderer absNotificationRenderer, Context context, String string2) {
        absNotificationRenderer.r(context, string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit o(AbsNotificationRenderer absNotificationRenderer, Context context, String string2) {
        return AbsNotificationRenderer.B(absNotificationRenderer, context, string2);
    }

    public static /* synthetic */ Unit p(AbsNotificationRenderer absNotificationRenderer, Context context, String string2) {
        return AbsNotificationRenderer.G(absNotificationRenderer, context, string2);
    }

    public void C(Context context, LocalPushMessage localPushMessage, String string2, Exception exception) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Intrinsics.h(exception, "e");
    }

    public void D(NotificationCompat$m notificationCompat$m, LocalPushMessage localPushMessage, Bitmap bitmap2) {
        Intrinsics.h(notificationCompat$m, "builder");
        Intrinsics.h(localPushMessage, "message");
    }

    public void E(Context context, LocalPushMessage localPushMessage, String string2, String string3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        ln.b.a.k(context, localPushMessage, string2, string3);
    }

    protected void F(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "msgBean");
        n0 n02 = this.c;
        AbsNotificationRenderer$updateMsgStatus$1 absNotificationRenderer$updateMsgStatus$1 = new AbsNotificationRenderer$updateMsgStatus$1(localPushMessage, context, null);
        kotlinx.coroutines.i.d(n02, null, null, absNotificationRenderer$updateMsgStatus$1, 3, null);
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
        String string2 = this.t();
        b b9 = new b(this, context, string2);
        this.d(context, string2, b9);
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
    }

    protected void r(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "channelId");
        String string3 = this.u();
        int n8 = R$string.push_channel_standard_desc;
        String string4 = context.getString(n8);
        this.c(context, string2, string3, 4, string4);
    }

    public PendingIntent s(Context context, LocalPushMessage localPushMessage) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    public void show(Context context, LocalPushMessage localPushMessage) {
        int n8;
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Object object = lg.a.a;
        String string2 = localPushMessage.getMessageId();
        Object object2 = localPushMessage.getStyle();
        Object object3 = localPushMessage.getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u6e32\u67d3\u5c42\u3011\u5f00\u59cb\u6e32\u67d3\u901a\u77e5\uff0c\u6d88\u606fID\uff1a");
        stringBuilder.append(string2);
        stringBuilder.append("\uff0c\u6d88\u606f\u7c7b\u578b\uff1a");
        stringBuilder.append((String)object2);
        stringBuilder.append("\uff0c\u6807\u9898\uff1a");
        stringBuilder.append((String)object3);
        String[] stringArray = stringBuilder.toString();
        int n9 = 4;
        String string3 = "M_PUSH_SDK";
        a$a.l((a$a)object, string3, (String)stringArray, false, n9, null);
        string2 = this.x(localPushMessage);
        int n10 = this.y(context, localPushMessage);
        if (string2 != null && (n8 = string2.length()) != 0) {
            object3 = localPushMessage.getMessageId();
            stringBuilder = new StringBuilder();
            stringBuilder.append("\u3010\u6e32\u67d3\u5c42\u3011\u5f00\u59cb\u52a0\u8f7d\u56fe\u7247\uff0c\u6d88\u606fID\uff1a");
            stringBuilder.append((String)object3);
            stringBuilder.append("\uff0c\u56fe\u7247URL\uff1a");
            stringBuilder.append(string2);
            object3 = stringBuilder.toString();
            stringArray = new String[]{object3};
            n9 = 4;
            string3 = "M_PUSH_SDK";
            a$a.r((a$a)object, string3, stringArray, false, n9, null);
            object = ln.a.a.f();
            object2 = n10;
            object3 = new AbsNotificationRenderer$b(localPushMessage, this, context);
            object.loadImage(context, string2, (Integer)object2, (IPushImageLoader$Callback)object3);
        } else {
            string2 = localPushMessage.getMessageId();
            object2 = new StringBuilder();
            object3 = "\u3010\u6e32\u67d3\u5c42\u3011\u6d88\u606f\u65e0\u56fe\u7247\uff0c\u76f4\u63a5\u5c55\u793a\uff0c\u6d88\u606fID\uff1a";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(string2);
            stringArray = ((StringBuilder)object2).toString();
            n9 = 4;
            string3 = "M_PUSH_SDK";
            a$a.f((a$a)object, string3, (String)stringArray, false, n9, null);
            n8 = 8;
            stringBuilder = null;
            string2 = null;
            n10 = 0;
            object2 = null;
            object = this;
            AbsNotificationRenderer.A(this, context, localPushMessage, null, null, n8, null);
        }
    }

    protected String t() {
        return "push_sdk_standard_channel";
    }

    protected String u() {
        Object object = Utils.a();
        int n8 = R$string.push_channel_standard_name;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return object;
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return null;
    }

    protected String x(LocalPushMessage object) {
        Intrinsics.h(object, "message");
        Object object2 = object = ((LocalPushMessage)object).getImageArray();
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        if (!bl) {
            bl = false;
            object2 = null;
            object = (String)object.get(0);
        } else {
            object = null;
        }
        return object;
    }

    protected int y(Context object, LocalPushMessage object2) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "message");
        object = ((LocalPushMessage)object2).getStyle();
        object2 = "102";
        int n8 = Intrinsics.c(object, object2);
        if (n8 != 0) {
            float f9 = 100.0f;
            n8 = a0.a(f9);
        } else {
            n8 = y.e();
            float f10 = 80.0f;
            int n9 = a0.a(f10);
            n8 -= n9;
        }
        return n8;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void z(Context context, LocalPushMessage localPushMessage, Bitmap bitmap2, Object object) {
        void var8_11;
        Object object2;
        int n8;
        int n9;
        Object object3;
        Object object4;
        Object object5;
        int n10;
        Object object6;
        LocalPushMessage localPushMessage2;
        Context context2;
        AbsNotificationRenderer absNotificationRenderer;
        block16: {
            int n11;
            NotificationCompat$m notificationCompat$m;
            String string2;
            int n12;
            Object object7;
            boolean bl;
            a$a a$a;
            String string3;
            Object object8;
            block18: {
                block17: {
                    absNotificationRenderer = this;
                    context2 = context;
                    localPushMessage2 = localPushMessage;
                    object8 = bitmap2;
                    object6 = "context";
                    Intrinsics.h(context, (String)object6);
                    string3 = "message";
                    Intrinsics.h(localPushMessage, string3);
                    a$a = lg.a.a;
                    n10 = 0;
                    object5 = null;
                    boolean bl2 = true;
                    if (bitmap2 != null) {
                        bl = bl2;
                    } else {
                        bl = false;
                        object6 = null;
                    }
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append("[AbsNotificationRenderer] internalShow -> Start. Bitmap Present: ");
                    ((StringBuilder)object4).append(bl);
                    object3 = ((StringBuilder)object4).toString();
                    n9 = 4;
                    n8 = 0;
                    object7 = null;
                    object4 = "M_PUSH_SDK";
                    n12 = 0;
                    object2 = null;
                    object6 = a$a;
                    a$a.f(a$a, (String)object4, (String)object3, false, n9, null);
                    object6 = this.t();
                    try {
                        object4 = new a(absNotificationRenderer, context2, (String)object6);
                        string2 = absNotificationRenderer.d(context2, (String)object6, (Function0)object4);
                    }
                    catch (Exception exception) {
                        // empty catch block
                        break block16;
                    }
                    try {
                        object6 = absNotificationRenderer.a(context2, string2);
                        int n13 = this.g();
                        notificationCompat$m = ((NotificationCompat$m)object6).J(n13);
                        object6 = "setSmallIcon(...)";
                        Intrinsics.g(notificationCompat$m, (String)object6);
                        bl = localPushMessage.isRefresh();
                        n8 = 0;
                        object7 = null;
                        if (!bl) break block17;
                        object4 = "M_PUSH_SDK";
                        object6 = localPushMessage.getMessageId();
                        object3 = new StringBuilder();
                        object2 = "\u3010\u6e32\u67d3\u5c42\u3011\u9759\u9ed8\u5237\u65b0\u6a21\u5f0f\uff0c\u5173\u95ed\u58f0\u97f3\u548c\u9707\u52a8\uff0c\u6d88\u606fID\uff1a";
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append((String)object6);
                        object3 = ((StringBuilder)object3).toString();
                        n9 = 4;
                        n12 = 0;
                        object2 = null;
                        object6 = a$a;
                        n8 = 0;
                        object7 = null;
                        a$a.f(a$a, (String)object4, (String)object3, false, n9, null);
                        notificationCompat$m.F(bl2);
                        notificationCompat$m.t(0);
                        n8 = 0;
                        object7 = null;
                        notificationCompat$m.K(null);
                        object6 = new long[bl2];
                        long l8 = 0L;
                        object6[0] = l8;
                        notificationCompat$m.N((long[])object6);
                        break block18;
                    }
                    catch (Exception exception) {
                        object6 = string2;
                        break block16;
                    }
                }
                bl = -1 != 0;
                notificationCompat$m.t(bl ? 1 : 0);
            }
            object5 = absNotificationRenderer.v(localPushMessage2);
            Integer n14 = absNotificationRenderer.w(localPushMessage2);
            if (object5 == null && n14 == null) {
                object4 = "M_PUSH_SDK";
                object6 = localPushMessage.getMessageId();
                object3 = new StringBuilder();
                object2 = "\u3010\u6e32\u67d3\u5c42\u3011\u4f7f\u7528\u9ed8\u8ba4\u6837\u5f0f\uff0c\u6d88\u606fID\uff1a";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append((String)object6);
                object3 = ((StringBuilder)object3).toString();
                n9 = 4;
                n10 = 0;
                object5 = null;
                n12 = 0;
                object2 = null;
                object6 = a$a;
                n8 = 0;
                object7 = null;
                a$a.f(a$a, (String)object4, (String)object3, false, n9, null);
                absNotificationRenderer.D(notificationCompat$m, localPushMessage2, (Bitmap)object8);
            } else {
                object4 = "M_PUSH_SDK";
                object6 = localPushMessage.getMessageId();
                object3 = new StringBuilder();
                object2 = "\u3010\u6e32\u67d3\u5c42\u3011\u4f7f\u7528\u81ea\u5b9a\u4e49\u5e03\u5c40\uff0c\u6d88\u606fID\uff1a";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append((String)object6);
                object6 = "\uff0c\u6536\u8d77\u6001ID\uff1a";
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append(object5);
                object6 = "\uff0c\u5c55\u5f00\u6001ID\uff1a";
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append(n14);
                object6 = ((StringBuilder)object3).toString();
                object3 = new String[]{object6};
                n9 = 4;
                n8 = 0;
                object7 = null;
                n12 = 0;
                object2 = null;
                object6 = a$a;
                a$a.r(a$a, (String)object4, (String[])object3, false, n9, null);
                object6 = context.getPackageName();
                if (object5 != null) {
                    n11 = (Integer)object5;
                    object4 = new RemoteViews((String)object6, n11);
                    notificationCompat$m.s((RemoteViews)object4);
                    object3 = object4;
                } else {
                    n11 = 0;
                    object3 = null;
                }
                if (n14 != null) {
                    n12 = n14;
                    object4 = new RemoteViews((String)object6, n12);
                    notificationCompat$m.r((RemoteViews)object4);
                    object2 = object4;
                } else {
                    n12 = 0;
                    object2 = null;
                }
                object6 = new NotificationCompat$o();
                notificationCompat$m.L((NotificationCompat$p)object6);
                object6 = this;
                object4 = context;
                object7 = bitmap2;
                object5 = object;
                this.q(context, (RemoteViews)object3, (RemoteViews)object2, localPushMessage, bitmap2, object);
            }
            object6 = this.s(context, localPushMessage);
            if (object6 == null) {
                object6 = localPushMessage.getMessageId();
                n12 = absNotificationRenderer.e((String)object6);
                object3 = absNotificationRenderer.b(context2, localPushMessage2, n12, string2);
                n8 = 8;
                n10 = 0;
                object5 = null;
                n9 = 0;
                object6 = this;
                object4 = context;
                object6 = i.n(this, context, (Intent)object3, n12, false, n8, null);
            }
            notificationCompat$m.o((PendingIntent)object6);
            object6 = localPushMessage.getMessageId();
            n10 = absNotificationRenderer.e((String)object6);
            object4 = "M_PUSH_SDK";
            object6 = localPushMessage.getMessageId();
            object3 = new StringBuilder();
            object2 = "\u3010\u6e32\u67d3\u5c42\u3011\u901a\u77e5\u53d1\u9001\u6210\u529f\uff0c\u6d88\u606fID\uff1a";
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append((String)object6);
            object6 = "\uff0c\u901a\u77e5ID\uff1a";
            ((StringBuilder)object3).append((String)object6);
            ((StringBuilder)object3).append(n10);
            object3 = ((StringBuilder)object3).toString();
            n9 = 4;
            n8 = 0;
            object7 = null;
            n12 = 0;
            object2 = null;
            object6 = a$a;
            a$a.l(a$a, (String)object4, (String)object3, false, n9, null);
            absNotificationRenderer.i(context2, n10, notificationCompat$m);
            object6 = localPushMessage.getMessageId();
            if (object6 != null) {
                this.F(context, localPushMessage);
            }
            object4 = "M_PUSH_SDK";
            bl = localPushMessage.isRefresh();
            object3 = new StringBuilder();
            object2 = "[AbsNotificationRenderer] internalShow ->refresh msg can:";
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(bl);
            object3 = ((StringBuilder)object3).toString();
            n9 = 4;
            n8 = 0;
            object7 = null;
            n12 = 0;
            object2 = null;
            object6 = a$a;
            a$a.f(a$a, (String)object4, (String)object3, false, n9, null);
            bl = localPushMessage.isRefresh();
            if (bl) return;
            if (object8 == null) {
                object7 = "201";
            } else {
                n8 = 0;
                object7 = null;
            }
            absNotificationRenderer.E(context2, localPushMessage2, string2, (String)object7);
            object8 = ln.a.a;
            object8 = ((ln.a)object8).i();
            boolean bl3 = ((PushSdkConfig)object8).getEnableRefresh();
            if (!bl3) return;
            object6 = "com.transsion.mpush.action.NEW_MESSAGE";
            object8 = new Intent((String)object6);
            ((Intent)object8).putExtra(string3, localPushMessage2);
            object6 = r1.a.b(context);
            ((r1.a)object6).d((Intent)object8);
            object6 = "M_PUSH_SDK";
            object4 = "[AbsNotificationRenderer] internalShow -> Broadcast sent for refresh";
            n12 = 4;
            n9 = 0;
            n11 = 0;
            object3 = null;
            object8 = a$a;
            a$a.f(a$a, (String)object6, (String)object4, false, n12, null);
            return;
        }
        object4 = lg.a.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("[AbsNotificationRenderer] internalShow -> Failed: ");
        ((StringBuilder)object3).append(var8_11);
        object2 = ((StringBuilder)object3).toString();
        n8 = 4;
        n10 = 0;
        object5 = null;
        object3 = "M_PUSH_SDK";
        n9 = 0;
        a$a.l((a$a)object4, (String)object3, (String)object2, false, n8, null);
        var8_11.printStackTrace();
        absNotificationRenderer.C(context2, localPushMessage2, (String)object6, (Exception)var8_11);
    }
}

