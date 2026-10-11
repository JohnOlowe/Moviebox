/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Parcelable;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.NotificationCompat$o;
import androidx.core.app.NotificationCompat$p;
import androidx.core.app.t;
import androidx.media3.common.util.f0;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.a0;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.activity.SdkPushClickActivity;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushSdkConfig;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$a;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$deferredList$1;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$show$1;
import com.transsion.mpush.core.renderer.c;
import com.transsion.mpush.core.renderer.d;
import com.transsion.mpush.core.renderer.e;
import com.transsion.mpush.core.renderer.f;
import com.transsion.mpush.core.renderer.g;
import com.transsion.mpush.core.renderer.h;
import com.transsion.mpush.core.renderer.i;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ln.a;
import ln.b;

public abstract class AbsPermanentNotificationRenderer
extends i {
    public static final AbsPermanentNotificationRenderer$a h;
    private final n0 c;
    private volatile long d;
    private volatile String e;
    private int f;
    private final int g;

    static {
        AbsPermanentNotificationRenderer$a absPermanentNotificationRenderer$a;
        h = absPermanentNotificationRenderer$a = new AbsPermanentNotificationRenderer$a(null);
    }

    public AbsPermanentNotificationRenderer() {
        int n8;
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.c = object = o0.a(object.plus(i02));
        this.e = "";
        this.f = 600000;
        this.g = n8 = a0.a(100.0f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void E(Context context, List list2, List list3, PermanentConfig permanentConfig) {
        Exception exception2;
        int n8;
        int n9;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        block17: {
            long l8;
            boolean bl;
            Object object5;
            block13: {
                String string2;
                boolean bl2;
                block16: {
                    block15: {
                        boolean bl3;
                        block14: {
                            AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this;
                            object5 = context;
                            List list4 = list2;
                            List list5 = list3;
                            bl2 = true;
                            try {
                                Object object6;
                                int n10;
                                String string3;
                                String string4;
                                a$a a$a;
                                boolean bl4;
                                string2 = this.x();
                                object4 = new h(this, context, string2);
                                this.d(context, string2, (Function0)object4);
                                object4 = this.a(context, string2);
                                object3 = "PermanentGroup";
                                object4 = ((NotificationCompat$m)object4).y((String)object3);
                                object4 = ((NotificationCompat$m)object4).z(false);
                                object4 = ((NotificationCompat$m)object4).E(bl2);
                                object4 = ((NotificationCompat$m)object4).l(false);
                                NotificationCompat$m notificationCompat$m = ((NotificationCompat$m)object4).I(false);
                                object4 = "setShowWhen(...)";
                                Intrinsics.g(notificationCompat$m, (String)object4);
                                object4 = CollectionsKt.k0(list2);
                                object4 = (PermanentPushMessage)object4;
                                bl = false;
                                object3 = null;
                                if (object4 != null && (bl4 = (boolean)((PermanentPushMessage)object4).isRefresh()) == bl2) {
                                    a$a = lg.a.a;
                                    string4 = "M_PUSH_SDK";
                                    string3 = "[AbsPermanentNotificationRenderer] internalShow -> Silent Refresh";
                                    n10 = 4;
                                    a$a.f(a$a, string4, string3, false, n10, null);
                                    notificationCompat$m.F(bl2);
                                    notificationCompat$m.t(0);
                                    notificationCompat$m.K(null);
                                    object4 = new long[bl2];
                                    long l9 = 0L;
                                    object4[0] = l9;
                                    notificationCompat$m.N((long[])object4);
                                } else {
                                    bl4 = -1 != 0;
                                    notificationCompat$m.t(bl4 ? 1 : 0);
                                }
                                object4 = absPermanentNotificationRenderer.z(list4);
                                object2 = absPermanentNotificationRenderer.A(list4);
                                if (object4 == null && object2 == null) {
                                    a$a = lg.a.a;
                                    string4 = "M_PUSH_SDK";
                                    string3 = "internalShow: using default style";
                                    n10 = 4;
                                    a$a.f(a$a, string4, string3, false, n10, null);
                                    absPermanentNotificationRenderer.I(notificationCompat$m, list4, list5, permanentConfig);
                                } else {
                                    a$a = lg.a.a;
                                    string4 = "M_PUSH_SDK";
                                    object = new StringBuilder();
                                    object6 = "internalShow: using custom views collapsed=";
                                    ((StringBuilder)object).append((String)object6);
                                    ((StringBuilder)object).append(object4);
                                    object6 = ", expanded=";
                                    ((StringBuilder)object).append((String)object6);
                                    ((StringBuilder)object).append(object2);
                                    string3 = ((StringBuilder)object).toString();
                                    n10 = 4;
                                    a$a.f(a$a, string4, string3, false, n10, null);
                                    object = context.getPackageName();
                                    if (object4 != null) {
                                        bl4 = ((Integer)object4).intValue();
                                        object6 = new RemoteViews((String)object, bl4 ? 1 : 0);
                                        notificationCompat$m.s((RemoteViews)object6);
                                    } else {
                                        n9 = 0;
                                        object6 = null;
                                    }
                                    if (object2 != null) {
                                        bl = ((Integer)object2).intValue();
                                        object4 = new RemoteViews((String)object, bl ? 1 : 0);
                                        notificationCompat$m.r((RemoteViews)object4);
                                        object = object4;
                                    } else {
                                        object = null;
                                    }
                                    object4 = new NotificationCompat$o();
                                    notificationCompat$m.L((NotificationCompat$p)object4);
                                    notificationCompat$m.O(bl2 ? 1 : 0);
                                    bl4 = 2 != 0;
                                    notificationCompat$m.G(bl4 ? 1 : 0);
                                    bl4 = Build.VERSION.SDK_INT;
                                    bl = 26 != 0;
                                    if (bl4 >= bl) {
                                        notificationCompat$m.t(0);
                                    }
                                    object4 = this;
                                    object3 = context;
                                    object2 = object6;
                                    object6 = list2;
                                    this.s(context, (RemoteViews)object2, (RemoteViews)object, list2, list3, permanentConfig);
                                }
                                object = this.B();
                                object6 = "10010";
                                n8 = 2;
                                bl3 = false;
                                object2 = null;
                                object4 = this;
                                object3 = context;
                                object4 = AbsPermanentNotificationRenderer.w(this, context, null, (String)object, (String)object6, n8, null);
                                notificationCompat$m.o((PendingIntent)object4);
                                object3 = lg.a.a;
                                object2 = "M_PUSH_SDK";
                                bl4 = list2.size();
                                object = new StringBuilder();
                                object6 = "\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u5e38\u9a7b\u901a\u77e5\u53d1\u9001\u6210\u529f\uff0c\u901a\u77e5ID\uff1a10010\uff0c\u6d88\u606f\u6570\uff1a";
                                ((StringBuilder)object).append((String)object6);
                                ((StringBuilder)object).append(bl4 ? 1 : 0);
                                object = ((StringBuilder)object).toString();
                                n8 = 4;
                                n9 = 0;
                                object6 = null;
                                a$a.l((a$a)object3, (String)object2, (String)object, false, n8, null);
                                bl4 = 10010 != 0;
                                absPermanentNotificationRenderer.i((Context)object5, bl4 ? 1 : 0, notificationCompat$m);
                                object4 = absPermanentNotificationRenderer.C(list4);
                                object3 = absPermanentNotificationRenderer.e;
                                bl = Intrinsics.c(object4, object3);
                                if (bl) break block13;
                                absPermanentNotificationRenderer.e = object4;
                                object4 = CollectionsKt.k0(list2);
                                if ((object4 = (PermanentPushMessage)object4) == null) break block13;
                                object3 = list5;
                            }
                            catch (Exception exception2) {}
                            object3 = list5;
                            bl3 = object3 instanceof Collection;
                            if (!bl3) break block14;
                            object2 = object3;
                            object2 = (Collection)object3;
                            bl3 = object2.isEmpty();
                            if (!bl3) break block14;
                            break block15;
                            break block17;
                        }
                        object3 = ((Iterable)object3).iterator();
                        while (bl3 = object3.hasNext()) {
                            object2 = object3.next();
                            if ((object2 = (Bitmap)object2) == null) continue;
                            break block16;
                        }
                    }
                    bl2 = false;
                }
                object3 = b.a;
                ((b)object3).i((Context)object5, (PermanentPushMessage)object4, string2, bl2);
            }
            absPermanentNotificationRenderer.d = l8 = System.currentTimeMillis();
            object4 = CollectionsKt.k0(list2);
            if ((object4 = (PermanentPushMessage)object4) == null) return;
            bl = ((PermanentPushMessage)object4).isRefresh();
            if (bl) return;
            object3 = a.a;
            bl = ((PushSdkConfig)(object3 = ((a)object3).i())).getEnableRefresh();
            if (!bl) return;
            object2 = "com.transsion.mpush.action.NEW_MESSAGE";
            object3 = new Intent((String)object2);
            object2 = "message";
            ((Intent)object3).putExtra((String)object2, (Parcelable)object4);
            object5 = r1.a.b(context);
            ((r1.a)object5).d((Intent)object3);
            return;
        }
        object4 = lg.a.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("internalShow: failed ");
        ((StringBuilder)object3).append(exception2);
        object2 = ((StringBuilder)object3).toString();
        n9 = 4;
        n8 = 0;
        object3 = "M_PUSH_SDK";
        object = null;
        a$a.l((a$a)object4, (String)object3, (String)object2, false, n9, null);
        exception2.printStackTrace();
    }

    private static final Unit F(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String string2) {
        absPermanentNotificationRenderer.u(context, string2);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object H(AbsPermanentNotificationRenderer var0, Context var1_1, List var2_2, Continuation var3_3) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var4_4 = var3_3;
                            var5_5 = var3_3 instanceof AbsPermanentNotificationRenderer$loadImages$1;
                            if (!var5_5) ** GOTO lbl-1000
                            var6_6 = var3_3;
                            var6_6 = (AbsPermanentNotificationRenderer$loadImages$1)var3_3;
                            var7_7 = var6_6.label;
                            var8_8 = -1 << -1;
                            var9_9 = var7_7 & var8_8;
                            if (var9_9 != 0) {
                                var6_6.label = var7_7 -= var8_8;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var6_6 = new AbsPermanentNotificationRenderer$loadImages$1(var0, (Continuation)var4_4);
                            }
                            var4_4 = var6_6.result;
                            var10_10 = IntrinsicsKt.f();
                            var7_7 = var6_6.label;
                            var11_11 = 2;
                            var12_12 = 1;
                            if (var7_7 == 0) break block4;
                            if (var7_7 == var12_12) break block5;
                            if (var7_7 != var11_11) break block6;
                            ResultKt.b(var4_4);
                            break block7;
                        }
                        var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var4_4;
                    }
                    ResultKt.b(var4_4);
                    break block8;
                }
                ResultKt.b(var4_4);
                var13_13 = var2_2.size();
                var7_7 = 10;
                var8_8 = RangesKt.i(var13_13, var7_7);
                var14_14 = lg.a.a;
                var4_4 = new StringBuilder();
                var4_4.append("loadImages: starting load for ");
                var4_4.append(var8_8);
                var4_4.append(" images");
                var15_15 = var4_4.toString();
                var16_16 = 4;
                var17_17 = "M_PUSH_SDK";
                a$a.f(var14_14, var17_17, var15_15, false, var16_16, null);
                var4_4 = new AbsPermanentNotificationRenderer$loadImages$deferredList$1(var8_8, var2_2, var0, var1_1, null);
                var6_6.label = var12_12;
                var4_4 = o0.e((Function2)var4_4, var6_6);
                if (var4_4 == var10_10) {
                    return var10_10;
                }
            }
            var4_4 = (List)var4_4;
            var6_6.label = var11_11;
            var4_4 = kotlinx.coroutines.f.a((Collection)var4_4, var6_6);
            if (var4_4 == var10_10) {
                return var10_10;
            }
        }
        return var4_4;
    }

    private static final Unit K(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String string2) {
        absPermanentNotificationRenderer.u(context, string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit o(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String string2) {
        return AbsPermanentNotificationRenderer.K(absPermanentNotificationRenderer, context, string2);
    }

    public static /* synthetic */ Unit p(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String string2) {
        return AbsPermanentNotificationRenderer.F(absPermanentNotificationRenderer, context, string2);
    }

    public static final /* synthetic */ void q(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, List list2, List list3, PermanentConfig permanentConfig) {
        absPermanentNotificationRenderer.E(context, list2, list3, permanentConfig);
    }

    public static final /* synthetic */ void r(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, long l8) {
        absPermanentNotificationRenderer.d = l8;
    }

    public static /* synthetic */ PendingIntent w(AbsPermanentNotificationRenderer object, Context context, PermanentPushMessage permanentPushMessage, String string2, String string3, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 2;
            if (n9 != 0) {
                permanentPushMessage = null;
            }
            if ((n9 = n8 & 4) != 0) {
                string2 = null;
            }
            if ((n8 &= 8) != 0) {
                string3 = null;
            }
            return ((AbsPermanentNotificationRenderer)object).v(context, permanentPushMessage, string2, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPermanentClickIntent");
        throw object;
    }

    public Integer A(List list2) {
        Intrinsics.h(list2, "messages");
        return null;
    }

    protected final String B() {
        int n8;
        String string2 = a.a.i().getMainDeepLink();
        CharSequence charSequence = null;
        if (string2 != null && (n8 = string2.length()) > 0) {
            charSequence = new StringBuilder();
            charSequence.append(string2);
            string2 = "&channel=permanent_push&msgId=111&msg_type=11";
            charSequence.append(string2);
            charSequence = charSequence.toString();
        }
        return charSequence;
    }

    protected final String C(List object) {
        boolean bl;
        Intrinsics.h(object, "messages");
        CharSequence charSequence = new StringBuilder();
        object = ((Iterable)object).iterator();
        int n8 = 0;
        String string2 = null;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object2 = (PermanentPushMessage)object2;
            int n10 = 9;
            if (n8 <= n10) {
                string2 = ((PermanentPushMessage)object2).getSubjectId();
                ((StringBuilder)charSequence).append(string2);
            }
            n8 = n9;
        }
        object = com.transsion.mpush.core.utils.c.a;
        charSequence = ((StringBuilder)charSequence).toString();
        Intrinsics.g(charSequence, "toString(...)");
        return ((com.transsion.mpush.core.utils.c)object).d((String)charSequence);
    }

    protected final int D() {
        return this.g;
    }

    protected Object G(Context context, List list2, Continuation continuation) {
        return AbsPermanentNotificationRenderer.H(this, context, list2, continuation);
    }

    public void I(NotificationCompat$m notificationCompat$m, List list2, List list3, PermanentConfig permanentConfig) {
        Intrinsics.h(notificationCompat$m, "builder");
        Intrinsics.h(list2, "messages");
        Intrinsics.h(list3, "bitmaps");
    }

    public final void J(Context context, List list2, PermanentConfig permanentConfig) {
        AbsPermanentNotificationRenderer$show$1 absPermanentNotificationRenderer$show$1;
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this;
        Intrinsics.h(context, "context");
        Object object = "messages";
        Intrinsics.h(list2, (String)object);
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            a$a.f(lg.a.a, "M_PUSH_SDK", "\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u6d88\u606f\u5217\u8868\u4e3a\u7a7a\uff0c\u8df3\u8fc7\u6e32\u67d3", false, 4, null);
            return;
        }
        object = this.C(list2);
        Object object2 = lg.a.a;
        int n9 = list2.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u5f00\u59cb\u6e32\u67d3\u5e38\u9a7b\u901a\u77e5\uff0c\u6d88\u606f\u6570\uff1a");
        stringBuilder.append(n9);
        stringBuilder.append("\uff0c\u6d88\u606fID\uff1a");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        int n10 = 4;
        String string3 = "M_PUSH_SDK";
        a$a.l((a$a)object2, string3, string2, false, n10, null);
        Object object3 = this.e;
        n8 = Intrinsics.c(object, object3);
        if (n8 != 0) {
            long l8 = System.currentTimeMillis();
            long l9 = this.d;
            long l10 = (l8 -= l9) - (l9 = (long)this.f);
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 < 0) {
                a$a.f((a$a)object2, "M_PUSH_SDK", "\u3010\u5e38\u9a7b\u6e32\u67d3\u3011\u76f8\u540c\u5185\u5bb9\u5237\u65b0\u9891\u7387\u9650\u5236\uff0c\u8df3\u8fc7\u6e32\u67d3", false, 4, null);
                return;
            }
        }
        n0 n02 = absPermanentNotificationRenderer.c;
        object = absPermanentNotificationRenderer$show$1;
        object2 = this;
        object3 = permanentConfig;
        absPermanentNotificationRenderer$show$1 = new AbsPermanentNotificationRenderer$show$1(list2, this, context, permanentConfig, null);
        kotlinx.coroutines.i.d(n02, null, null, absPermanentNotificationRenderer$show$1, 3, null);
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
            string2 = null;
            com.transsion.mpush.core.renderer.c.a((NotificationChannel)object2, false);
            com.transsion.mpush.core.renderer.d.a((NotificationChannel)object2, false);
            com.transsion.mpush.core.renderer.e.a((NotificationChannel)object2, false);
            int n12 = 1;
            com.transsion.mpush.core.renderer.f.a((NotificationChannel)object2, n12);
            m.c.a((NotificationManager)object, (NotificationChannel)object2);
        }
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
        String string2 = this.x();
        g g9 = new g(this, context, string2);
        this.d(context, string2, g9);
    }

    public void s(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, List list2, List list3, PermanentConfig permanentConfig) {
        Intrinsics.h(context, "context");
        Intrinsics.h(list2, "messages");
        Intrinsics.h(list3, "bitmaps");
    }

    public final void t(Context context) {
        Intrinsics.h(context, "context");
        t.d(context).b(10010);
    }

    protected void u(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "channelId");
        String string3 = this.y(context);
        int n8 = R$string.push_channel_permanent_desc;
        String string4 = context.getString(n8);
        this.c(context, string2, string3, 4, string4);
    }

    protected final PendingIntent v(Context context, PermanentPushMessage object, String string2, String object2) {
        int n8;
        Object object3;
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SdkPushClickActivity.class);
        int n9 = 0;
        String string3 = null;
        if (object2 == null) {
            if (object != null) {
                object3 = ((PermanentPushMessage)object).getSubjectId();
            } else {
                n8 = 0;
                object3 = null;
            }
        } else {
            object3 = object2;
        }
        Object object4 = "msg_id";
        intent.putExtra((String)object4, (String)object3);
        if (string2 == null) {
            if (object != null) {
                object3 = ((PermanentPushMessage)object).getDeeplink();
            } else {
                n8 = 0;
                object3 = null;
            }
        } else {
            object3 = string2;
        }
        object4 = "msg_uri";
        intent.putExtra((String)object4, (String)object3);
        object3 = "is_permanent";
        boolean bl = true;
        intent.putExtra((String)object3, bl);
        if (object != null) {
            string3 = ((PermanentPushMessage)object).getSubjectId();
        }
        object3 = "permanent_id";
        intent.putExtra((String)object3, string3);
        string3 = "msg_type";
        n8 = 11;
        intent.putExtra(string3, n8);
        n9 = 0x10000000;
        intent.setFlags(n9);
        if (object != null && (object = ((PermanentPushMessage)object).getSubjectId()) != null) {
            object2 = object;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(string2);
        int n10 = ((StringBuilder)object).toString().hashCode();
        object3 = this;
        object4 = context;
        return i.n(this, context, intent, n10, false, 8, null);
    }

    protected String x() {
        return "push_sdk_permanent";
    }

    protected String y(Context object) {
        Intrinsics.h(object, "context");
        int n8 = R$string.push_channel_permanent_name;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return object;
    }

    public Integer z(List list2) {
        Intrinsics.h(list2, "messages");
        return null;
    }
}

