/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.t;
import androidx.media3.common.util.f0;
import androidx.media3.common.util.g0;
import com.transsion.mpush.api.IPushImageLoader;
import com.transsion.mpush.api.IPushImageLoader$Callback;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.activity.SdkPushClickActivity;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.renderer.c;
import com.transsion.mpush.core.renderer.d;
import com.transsion.mpush.core.renderer.e;
import com.transsion.mpush.core.renderer.f;
import com.transsion.mpush.core.renderer.i$a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ln.a;
import ln.b;

public abstract class i {
    private final ConcurrentHashMap a;
    private final Object b;

    public i() {
        Object object = new ConcurrentHashMap();
        this.a = object;
        this.b = object = new Object();
    }

    private final boolean h(Context object, String string2) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        boolean bl = true;
        if (n8 < n9) {
            return bl;
        }
        String string3 = "notification";
        n8 = (object = ((Context)object).getSystemService(string3)) instanceof NotificationManager;
        object = n8 != 0 ? (NotificationManager)object : null;
        n8 = 0;
        string3 = null;
        if (object == null) {
            return false;
        }
        if ((object = m.a.a((NotificationManager)object, string2)) == null) {
            bl = false;
        }
        return bl;
    }

    public static /* synthetic */ Object k(i object, Context context, String string2, Integer n8, Continuation continuation, int n9, Object object2) {
        if (object2 == null) {
            if ((n9 &= 4) != 0) {
                n8 = null;
            }
            return ((i)object).j(context, string2, n8, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suspendLoadImage");
        throw object;
    }

    public static /* synthetic */ PendingIntent n(i object, Context context, Intent intent, int n8, boolean bl, int n9, Object object2) {
        if (object2 == null) {
            if ((n9 &= 8) != 0) {
                bl = false;
            }
            return ((i)object).m(context, intent, n8, bl);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: wrapPendingIntent");
        throw object;
    }

    protected NotificationCompat$m a(Context object, String string2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(string2, "channelId");
        NotificationCompat$m notificationCompat$m = new NotificationCompat$m((Context)object, string2);
        int n8 = this.g();
        object = notificationCompat$m.J(n8).G(2);
        boolean bl = true;
        object = ((NotificationCompat$m)object).l(bl).y(string2).z(false);
        long l8 = System.currentTimeMillis();
        object = ((NotificationCompat$m)object).P(l8).I(bl);
        Intrinsics.g(object, "setShowWhen(...)");
        return object;
    }

    protected final Intent b(Context object, LocalPushMessage object2, int n8, String string2) {
        String string3;
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "message");
        Intent intent = new Intent((Context)object, SdkPushClickActivity.class);
        String string4 = ((LocalPushMessage)object2).getMessageId();
        intent.putExtra("msg_id", string4);
        String string5 = ((LocalPushMessage)object2).getDeeplink();
        intent.putExtra("msg_uri", string5);
        string5 = ((LocalPushMessage)object2).getType();
        intent.putExtra("msg_type", string5);
        intent.putExtra("push_message", (Parcelable)object2);
        string4 = "notification_id";
        intent.putExtra(string4, n8);
        if (string2 != null) {
            string3 = "channel_id";
            intent.putExtra(string3, string2);
        }
        object = ln.b.a.e((Context)object);
        intent.putExtra("screen_status", (String)object);
        string3 = ((LocalPushMessage)object2).getSource();
        intent.putExtra("msg_source", string3);
        object2 = ((LocalPushMessage)object2).getStyle();
        intent.putExtra("msg_style", (String)object2);
        intent.addFlags(0x10000000);
        return intent;
    }

    protected void c(Context object, String object2, String string2, int n8, String string3) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "channelId");
        Object object3 = "name";
        Intrinsics.h(string2, (String)object3);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 26;
        if (n9 >= n10) {
            object = ((Context)object).getSystemService("notification");
            Intrinsics.f(object, "null cannot be cast to non-null type android.app.NotificationManager");
            object = (NotificationManager)object;
            object3 = m.a.a((NotificationManager)object, (String)object2);
            if (object3 != null) {
                return;
            }
            a$a a$a = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("createNotificationChannel: creating channel ");
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" (");
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(")");
            String string4 = ((StringBuilder)object3).toString();
            int n11 = 4;
            String string5 = "M_PUSH_SDK";
            a$a.f(a$a, string5, string4, false, n11, null);
            g0.a();
            object2 = m.f.a((String)object2, string2, n8);
            f0.a((NotificationChannel)object2, string3);
            int n12 = 1;
            c.a((NotificationChannel)object2, n12 != 0);
            d.a((NotificationChannel)object2, n12 != 0);
            e.a((NotificationChannel)object2, n12 != 0);
            f.a((NotificationChannel)object2, n12);
            m.c.a((NotificationManager)object, (NotificationChannel)object2);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final String d(Context object, String string2, Function0 object2) {
        Object object3;
        Intrinsics.h(object, "context");
        Intrinsics.h(string2, "channelId");
        Object object4 = "createChannelAction";
        Intrinsics.h(object2, (String)object4);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 < n9) {
            return string2;
        }
        object4 = this.a.get(string2);
        n8 = Intrinsics.c(object4, object3 = Boolean.TRUE) ? 1 : 0;
        if (n8 != 0) {
            return string2;
        }
        object4 = this.b;
        synchronized (object4) {
            Throwable throwable2;
            block14: {
                boolean bl;
                int n10;
                String string3;
                CharSequence charSequence;
                Object object5;
                block13: {
                    boolean bl2;
                    block12: {
                        object5 = this.a;
                        object5 = ((ConcurrentHashMap)object5).get(string2);
                        bl2 = Intrinsics.c(object5, object3);
                        if (!bl2) break block12;
                        {
                            catch (Throwable throwable2) {}
                        }
                        return string2;
                    }
                    bl2 = this.h((Context)object, string2);
                    if (!bl2) break block13;
                    object = this.a;
                    object.put(string2, object3);
                    return string2;
                }
                try {
                    object3 = Result.Companion;
                    object2.invoke();
                    object2 = Unit.a;
                    object2 = Result.constructor-impl(object2);
                }
                catch (Throwable throwable3) {
                    object3 = Result.Companion;
                    object2 = ResultKt.a(throwable3);
                    object2 = Result.constructor-impl(object2);
                    break block14;
                }
                object2 = Result.exceptionOrNull-impl(object2);
                if (object2 != null) {
                    object3 = lg.a.a;
                    object5 = "M_PUSH_SDK";
                    charSequence = new StringBuilder();
                    string3 = "ensureChannelIdForRender: create channel failed, channelId=";
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append(string2);
                    string3 = ", error=";
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append(object2);
                    charSequence = ((StringBuilder)charSequence).toString();
                    n10 = 4;
                    string3 = null;
                    a$a.l((a$a)object3, (String)object5, (String)charSequence, false, n10, null);
                }
                if (bl = this.h((Context)object, string2)) {
                    object = this.a;
                    object2 = Boolean.TRUE;
                    object.put(string2, object2);
                } else {
                    object3 = lg.a.a;
                    object5 = "M_PUSH_SDK";
                    object = new StringBuilder();
                    object2 = "ensureChannelIdForRender: channel still missing after create, channelId=";
                    ((StringBuilder)object).append((String)object2);
                    ((StringBuilder)object).append(string2);
                    charSequence = ((StringBuilder)object).toString();
                    n10 = 4;
                    string3 = null;
                    a$a.z((a$a)object3, (String)object5, (String)charSequence, false, n10, null);
                }
                return string2;
            }
            throw throwable2;
        }
    }

    protected final int e(String string2) {
        int n8;
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            long l8 = System.currentTimeMillis();
            n8 = Math.abs((int)l8);
        } else {
            if (string2 != null) {
                n8 = string2.hashCode();
            } else {
                n8 = 0;
                string2 = null;
            }
            n8 = Math.abs(n8);
        }
        return n8;
    }

    /*
     * WARNING - void declaration
     */
    protected final int f(boolean bl) {
        void var1_5;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        if (n8 >= n9) {
            if (bl) {
                int n10 = 0xA000000;
            } else {
                int n11 = 0xC000000;
            }
        } else {
            int n12 = 0x8000000;
        }
        return (int)var1_5;
    }

    public final int g() {
        PushSdkConfig pushSdkConfig = ln.a.a.i();
        int n8 = pushSdkConfig.getSmallIconRes();
        int n9 = n8 != 0 ? pushSdkConfig.getSmallIconRes() : 17301545;
        return n9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void i(Context object, int n8, NotificationCompat$m object2) {
        Exception exception2;
        int n9;
        String string2;
        int n10;
        String string3;
        Object object3;
        a$a a$a;
        block3: {
            Intrinsics.h(object, "context");
            Intrinsics.h(object2, "builder");
            a$a = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("notify id: ");
            ((StringBuilder)object3).append(n8);
            string3 = ((StringBuilder)object3).toString();
            n10 = 4;
            string2 = "M_PUSH_SDK";
            n9 = 0;
            object3 = a$a;
            a$a.f(a$a, string2, string3, false, n10, null);
            try {
                int n11 = Build.VERSION.SDK_INT;
                int n12 = 33;
                if (n11 >= n12 && (n11 = androidx.core.content.b.checkSelfPermission((Context)object, (String)(object3 = "android.permission.POST_NOTIFICATIONS"))) != 0) {
                    string2 = "M_PUSH_SDK";
                    string3 = "notify skipped: POST_NOTIFICATIONS permission not granted";
                    n10 = 4;
                    n9 = 0;
                    object3 = a$a;
                    a$a.z(a$a, string2, string3, false, n10, null);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            object = t.d((Context)object);
            object2 = ((NotificationCompat$m)object2).c();
            ((t)object).f(n8, (Notification)object2);
            return;
        }
        a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        object2 = "notify error: ";
        stringBuilder.append((String)object2);
        stringBuilder.append(exception2);
        string2 = stringBuilder.toString();
        n9 = 4;
        n10 = 0;
        object3 = "M_PUSH_SDK";
        string3 = null;
        a$a.l(a$a, (String)object3, string2, false, n9, null);
        exception2.printStackTrace();
    }

    protected final Object j(Context object, String object2, Integer n8, Continuation continuation) {
        int n9 = object2.length();
        if (n9 == 0) {
            return null;
        }
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("suspendLoadImage: loading ");
        ((StringBuilder)object4).append((String)object2);
        object4 = ((StringBuilder)object4).toString();
        Object object5 = new String[]{object4};
        int n10 = 4;
        a$a.r((a$a)object3, "M_PUSH_SDK", object5, false, n10, null);
        object4 = IntrinsicsKt.c(continuation);
        object3 = new SafeContinuation((Continuation)object4);
        int n11 = 0;
        object5 = null;
        object4 = new AtomicBoolean(false);
        IPushImageLoader iPushImageLoader = ln.a.a.f();
        if (n8 != null) {
            n11 = n8;
        }
        n8 = Boxing.d(n11);
        object5 = new i$a((AtomicBoolean)object4, (Continuation)object3);
        iPushImageLoader.loadImage((Context)object, (String)object2, n8, (IPushImageLoader$Callback)object5);
        object = ((SafeContinuation)object3).a();
        object2 = IntrinsicsKt.f();
        if (object == object2) {
            DebugProbesKt.c(continuation);
        }
        return object;
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
    }

    protected final PendingIntent m(Context object, Intent intent, int n8, boolean bl) {
        Intrinsics.h(object, "context");
        Intrinsics.h(intent, "intent");
        int n9 = this.f(bl);
        object = PendingIntent.getActivity((Context)object, n8, intent, n9);
        Intrinsics.g(object, "getActivity(...)");
        return object;
    }
}

