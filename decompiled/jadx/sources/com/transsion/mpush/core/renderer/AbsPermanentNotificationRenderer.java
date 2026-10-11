package com.transsion.mpush.core.renderer;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.t;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.transsion.mpush.R$string;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.activity.SdkPushClickActivity;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.utils.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import ln.b;
import m.f;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public abstract class AbsPermanentNotificationRenderer extends i {

    /* renamed from: h  reason: collision with root package name */
    public static final a f56439h = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final n0 f56440c = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public volatile long f56441d;

    /* renamed from: e  reason: collision with root package name */
    private volatile String f56442e = "";

    /* renamed from: f  reason: collision with root package name */
    private int f56443f = 600000;

    /* renamed from: g  reason: collision with root package name */
    private final int f56444g = a0.a(100.0f);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final void E(Context context, List list, List list2, PermanentConfig permanentConfig) {
        RemoteViews remoteViews;
        RemoteViews remoteViews2;
        Context context2 = context;
        List list3 = list;
        List list4 = list2;
        boolean z10 = true;
        try {
            String x10 = x();
            d(context2, x10, new h(this, context2, x10));
            NotificationCompat.m I = a(context2, x10).y("PermanentGroup").z(false).E(true).l(false).I(false);
            Intrinsics.g(I, "setShowWhen(...)");
            PermanentPushMessage permanentPushMessage = (PermanentPushMessage) CollectionsKt.k0(list);
            if (permanentPushMessage == null || !permanentPushMessage.isRefresh()) {
                I.t(-1);
            } else {
                a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "[AbsPermanentNotificationRenderer] internalShow -> Silent Refresh", false, 4, (Object) null);
                I.F(true);
                I.t(0);
                I.K((Uri) null);
                I.N(new long[]{0});
            }
            Integer z11 = z(list3);
            Integer A = A(list3);
            if (z11 == null && A == null) {
                a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "internalShow: using default style", false, 4, (Object) null);
                I(I, list3, list4, permanentConfig);
            } else {
                PermanentConfig permanentConfig2 = permanentConfig;
                a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "internalShow: using custom views collapsed=" + z11 + ", expanded=" + A, false, 4, (Object) null);
                String packageName = context.getPackageName();
                if (z11 != null) {
                    remoteViews = new RemoteViews(packageName, z11.intValue());
                    I.s(remoteViews);
                } else {
                    remoteViews = null;
                }
                if (A != null) {
                    RemoteViews remoteViews3 = new RemoteViews(packageName, A.intValue());
                    I.r(remoteViews3);
                    remoteViews2 = remoteViews3;
                } else {
                    remoteViews2 = null;
                }
                I.L(new NotificationCompat.o());
                I.O(1);
                I.G(2);
                if (Build.VERSION.SDK_INT >= 26) {
                    I.t(0);
                }
                s(context, remoteViews, remoteViews2, list, list2, permanentConfig);
            }
            I.o(w(this, context, (PermanentPushMessage) null, B(), "10010", 2, (Object) null));
            a.C0299a.l(lg.a.f27369a, "M_PUSH_SDK", "【常驻渲染】常驻通知发送成功，通知ID：10010，消息数：" + list.size(), false, 4, (Object) null);
            i(context2, 10010, I);
            String C = C(list3);
            if (!Intrinsics.c(C, this.f56442e)) {
                this.f56442e = C;
                PermanentPushMessage permanentPushMessage2 = (PermanentPushMessage) CollectionsKt.k0(list);
                if (permanentPushMessage2 != null) {
                    Iterable iterable = list4;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Bitmap) it.next()) != null) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    z10 = false;
                    b.f62645a.i(context2, permanentPushMessage2, x10, z10);
                }
            }
            this.f56441d = System.currentTimeMillis();
            PermanentPushMessage permanentPushMessage3 = (PermanentPushMessage) CollectionsKt.k0(list);
            if (permanentPushMessage3 != null && !permanentPushMessage3.isRefresh() && ln.a.f62636a.i().getEnableRefresh()) {
                Intent intent = new Intent("com.transsion.mpush.action.NEW_MESSAGE");
                intent.putExtra("message", permanentPushMessage3);
                r1.a.b(context).d(intent);
            }
        } catch (Exception e11) {
            a.C0299a.l(lg.a.f27369a, "M_PUSH_SDK", "internalShow: failed " + e11, false, 4, (Object) null);
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String str) {
        absPermanentNotificationRenderer.u(context, str);
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x008f A[PHI: r0 
      PHI: (r0v2 java.lang.Object) = (r0v6 java.lang.Object), (r0v1 java.lang.Object) binds: [B:18:0x008c, B:10:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object H(com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer r17, android.content.Context r18, java.util.List r19, kotlin.coroutines.Continuation r20) {
        /*
            r0 = r20
            boolean r1 = r0 instanceof com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1 r1 = (com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r5 = r17
            goto L_0x001e
        L_0x0017:
            com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1 r1 = new com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$1
            r5 = r17
            r1.<init>(r5, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r1.label
            r9 = 2
            r10 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r10) goto L_0x003a
            if (r2 != r9) goto L_0x0032
            kotlin.ResultKt.b(r0)
            goto L_0x008f
        L_0x0032:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003a:
            kotlin.ResultKt.b(r0)
            goto L_0x0082
        L_0x003e:
            kotlin.ResultKt.b(r0)
            int r0 = r19.size()
            r2 = 10
            int r3 = kotlin.ranges.RangesKt.i(r0, r2)
            lg.a$a r11 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "loadImages: starting load for "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = " images"
            r0.append(r2)
            java.lang.String r13 = r0.toString()
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$deferredList$1 r0 = new com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$deferredList$1
            r7 = 0
            r2 = r0
            r4 = r19
            r5 = r17
            r6 = r18
            r2.<init>(r3, r4, r5, r6, r7)
            r1.label = r10
            java.lang.Object r0 = kotlinx.coroutines.o0.e(r0, r1)
            if (r0 != r8) goto L_0x0082
            return r8
        L_0x0082:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            r1.label = r9
            java.lang.Object r0 = kotlinx.coroutines.f.a(r0, r1)
            if (r0 != r8) goto L_0x008f
            return r8
        L_0x008f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer.H(com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer, android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final Unit K(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String str) {
        absPermanentNotificationRenderer.u(context, str);
        return Unit.f74408a;
    }

    public static /* synthetic */ PendingIntent w(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, PermanentPushMessage permanentPushMessage, String str, String str2, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                permanentPushMessage = null;
            }
            if ((i11 & 4) != 0) {
                str = null;
            }
            if ((i11 & 8) != 0) {
                str2 = null;
            }
            return absPermanentNotificationRenderer.v(context, permanentPushMessage, str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPermanentClickIntent");
    }

    public Integer A(List list) {
        Intrinsics.h(list, "messages");
        return null;
    }

    /* access modifiers changed from: protected */
    public final String B() {
        String mainDeepLink = ln.a.f62636a.i().getMainDeepLink();
        if (mainDeepLink == null || mainDeepLink.length() <= 0) {
            return null;
        }
        return mainDeepLink + "&channel=permanent_push&msgId=111&msg_type=11";
    }

    /* access modifiers changed from: protected */
    public final String C(List list) {
        Intrinsics.h(list, "messages");
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            PermanentPushMessage permanentPushMessage = (PermanentPushMessage) next;
            if (i11 <= 9) {
                sb2.append(permanentPushMessage.getSubjectId());
            }
            i11 = i12;
        }
        c cVar = c.f56514a;
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "toString(...)");
        return cVar.d(sb3);
    }

    /* access modifiers changed from: protected */
    public final int D() {
        return this.f56444g;
    }

    /* access modifiers changed from: protected */
    public Object G(Context context, List list, Continuation continuation) {
        return H(this, context, list, continuation);
    }

    public void I(NotificationCompat.m mVar, List list, List list2, PermanentConfig permanentConfig) {
        Intrinsics.h(mVar, "builder");
        Intrinsics.h(list, "messages");
        Intrinsics.h(list2, "bitmaps");
    }

    public final void J(Context context, List list, PermanentConfig permanentConfig) {
        List list2 = list;
        Intrinsics.h(context, "context");
        Intrinsics.h(list2, "messages");
        if (list.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "【常驻渲染】消息列表为空，跳过渲染", false, 4, (Object) null);
            return;
        }
        String C = C(list2);
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.l(aVar, "M_PUSH_SDK", "【常驻渲染】开始渲染常驻通知，消息数：" + size + "，消息ID：" + C, false, 4, (Object) null);
        if (!Intrinsics.c(C, this.f56442e) || System.currentTimeMillis() - this.f56441d >= ((long) this.f56443f)) {
            t1 unused = k.d(this.f56440c, (CoroutineContext) null, (CoroutineStart) null, new AbsPermanentNotificationRenderer$show$1(list, this, context, permanentConfig, (Continuation<? super AbsPermanentNotificationRenderer$show$1>) null), 3, (Object) null);
        } else {
            a.C0299a.f(aVar, "M_PUSH_SDK", "【常驻渲染】相同内容刷新频率限制，跳过渲染", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public void c(Context context, String str, String str2, int i11, String str3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        Intrinsics.h(str2, "name");
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel(str) == null) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "M_PUSH_SDK", "createNotificationChannel: creating channel " + str + " (" + str2 + ")", false, 4, (Object) null);
                g0.a();
                NotificationChannel a11 = f.a(str, str2, i11);
                a11.setDescription(str3);
                a11.enableLights(false);
                a11.enableVibration(false);
                a11.setShowBadge(false);
                a11.setLockscreenVisibility(1);
                notificationManager.createNotificationChannel(a11);
            }
        }
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
        String x10 = x();
        d(context, x10, new g(this, context, x10));
    }

    public void s(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, List list, List list2, PermanentConfig permanentConfig) {
        Intrinsics.h(context, "context");
        Intrinsics.h(list, "messages");
        Intrinsics.h(list2, "bitmaps");
    }

    public final void t(Context context) {
        Intrinsics.h(context, "context");
        t.d(context).b(10010);
    }

    /* access modifiers changed from: protected */
    public void u(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        c(context, str, y(context), 4, context.getString(R$string.push_channel_permanent_desc));
    }

    /* access modifiers changed from: protected */
    public final PendingIntent v(Context context, PermanentPushMessage permanentPushMessage, String str, String str2) {
        String str3;
        String str4;
        String subjectId;
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SdkPushClickActivity.class);
        String str5 = null;
        if (str2 != null) {
            str3 = str2;
        } else if (permanentPushMessage != null) {
            str3 = permanentPushMessage.getSubjectId();
        } else {
            str3 = null;
        }
        intent.putExtra("msg_id", str3);
        if (str != null) {
            str4 = str;
        } else if (permanentPushMessage != null) {
            str4 = permanentPushMessage.getDeeplink();
        } else {
            str4 = null;
        }
        intent.putExtra("msg_uri", str4);
        intent.putExtra("is_permanent", true);
        if (permanentPushMessage != null) {
            str5 = permanentPushMessage.getSubjectId();
        }
        intent.putExtra("permanent_id", str5);
        intent.putExtra("msg_type", 11);
        intent.setFlags(ASTNode.DEOP);
        if (!(permanentPushMessage == null || (subjectId = permanentPushMessage.getSubjectId()) == null)) {
            str2 = subjectId;
        }
        return i.n(this, context, intent, (str2 + str).hashCode(), false, 8, (Object) null);
    }

    /* access modifiers changed from: protected */
    public String x() {
        return "push_sdk_permanent";
    }

    /* access modifiers changed from: protected */
    public String y(Context context) {
        Intrinsics.h(context, "context");
        String string = context.getString(R$string.push_channel_permanent_name);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public Integer z(List list) {
        Intrinsics.h(list, "messages");
        return null;
    }
}
