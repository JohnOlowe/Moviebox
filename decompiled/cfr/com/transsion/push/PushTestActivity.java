/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.NotificationCompat$k;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.NotificationCompat$p;
import androidx.core.app.t;
import androidx.core.content.b;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.media3.common.util.f0;
import androidx.media3.common.util.g0;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.net.SdkPullMsgResp;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import com.transsion.mpush.core.renderer.e;
import com.transsion.mpush.core.renderer.s;
import com.transsion.mpush.core.utils.PushPreference;
import com.transsion.push.PushTestActivity$a;
import com.transsion.push.PushTestActivity$initView$5$1;
import com.transsion.push.PushTestActivity$initView$6$1;
import com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1;
import com.transsion.push.PushTestActivity$seedLocalPushFromPreset$2;
import com.transsion.push.PushTestActivity$showLocalPushList$1;
import com.transsion.push.PushTestActivity$simulateSchedulePush$1;
import com.transsion.push.feature.activate.ActivatePushFeature;
import com.transsion.push.g;
import com.transsion.push.h;
import com.transsion.push.i;
import com.transsion.push.j;
import com.transsion.push.k;
import com.transsion.push.l;
import com.transsion.push.m;
import com.transsion.push.n;
import com.transsion.push.o;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import m.a;
import m.c;
import m.f;

public final class PushTestActivity
extends AppCompatActivity {
    public static final PushTestActivity$a a;
    private static final AtomicInteger b;
    private static final AtomicInteger c;

    static {
        Object object = new PushTestActivity$a(null);
        a = object;
        b = object = new AtomicInteger(200000);
        c = object = new AtomicInteger(0);
    }

    public static /* synthetic */ void R(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.f0(pushTestActivity, view);
    }

    public static /* synthetic */ void T(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.i0(pushTestActivity, view);
    }

    public static /* synthetic */ void U(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.h0(pushTestActivity, view);
    }

    public static /* synthetic */ void V(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.m0(pushTestActivity, view);
    }

    public static /* synthetic */ void W(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        PushTestActivity.k0(pushTestActivity, appCompatButton, view);
    }

    public static /* synthetic */ void X(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.l0(pushTestActivity, view);
    }

    public static /* synthetic */ void Y(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.n0(pushTestActivity, view);
    }

    public static /* synthetic */ void Z(PushTestActivity pushTestActivity, View view) {
        PushTestActivity.g0(pushTestActivity, view);
    }

    public static /* synthetic */ void a0(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        PushTestActivity.j0(pushTestActivity, appCompatButton, view);
    }

    public static final /* synthetic */ Object b0(PushTestActivity pushTestActivity, Continuation continuation) {
        return pushTestActivity.s0(continuation);
    }

    private final void c0() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 < n9) {
            return;
        }
        NotificationManager notificationManager = this.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        Object object = "push_test_independent_channel";
        NotificationChannel notificationChannel = m.a.a(notificationManager, (String)object);
        if (notificationChannel != null) {
            return;
        }
        g0.a();
        object = f.a((String)object, "Push Test Independent", 4);
        f0.a((NotificationChannel)object, "Push independent test channel");
        e.a((NotificationChannel)object, true);
        m.c.a(notificationManager, (NotificationChannel)object);
    }

    private final String d0() {
        int n8;
        int n9 = R$id.edTitle;
        Object object = (EditText)this.findViewById(n9);
        if (object != null) {
            object = ((EditText)object).getText();
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            return object.toString();
        }
        return "Notification Title Test ------- Notification Title Test ------- Notification Title Test";
    }

    private final String e0() {
        return "push/notification.json";
    }

    private static final void f0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.v0();
    }

    private static final void g0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.w0();
    }

    private static final void h0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.t0(false);
    }

    private static final void i0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.t0(true);
    }

    private final void initView() {
        int n8 = R$id.simulate_schedule_push;
        AppCompatButton appCompatButton = (AppCompatButton)this.findViewById(n8);
        int n9 = R$id.show_permanent_notification;
        Object object = (AppCompatButton)this.findViewById(n9);
        View.OnClickListener onClickListener = new g(this);
        ((View)object).setOnClickListener(onClickListener);
        n9 = R$id.show_notification;
        object = (AppCompatButton)this.findViewById(n9);
        onClickListener = new h(this);
        ((View)object).setOnClickListener(onClickListener);
        n9 = R$id.show_independent_notification_no_group;
        object = (AppCompatButton)this.findViewById(n9);
        onClickListener = new i(this);
        ((View)object).setOnClickListener(onClickListener);
        n9 = R$id.show_independent_notification_group;
        object = (AppCompatButton)this.findViewById(n9);
        onClickListener = new j(this);
        ((View)object).setOnClickListener(onClickListener);
        n9 = R$id.pull_local_push;
        object = (AppCompatButton)this.findViewById(n9);
        onClickListener = new k(this, appCompatButton);
        ((View)object).setOnClickListener(onClickListener);
        n9 = R$id.pull_local_push_mock;
        object = (AppCompatButton)this.findViewById(n9);
        onClickListener = new l(this, appCompatButton);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.simulate_schedule_push;
        appCompatButton = (AppCompatButton)this.findViewById(n8);
        object = new m(this);
        appCompatButton.setOnClickListener((View.OnClickListener)object);
        n8 = R$id.show_local_list;
        appCompatButton = (AppCompatButton)this.findViewById(n8);
        object = new n(this);
        appCompatButton.setOnClickListener((View.OnClickListener)object);
        n8 = R$id.btn_test_activate_push;
        appCompatButton = (AppCompatButton)this.findViewById(n8);
        object = new o(this);
        appCompatButton.setOnClickListener((View.OnClickListener)object);
    }

    private static final void j0(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(pushTestActivity);
        PushTestActivity$initView$5$1 pushTestActivity$initView$5$1 = new PushTestActivity$initView$5$1(appCompatButton, pushTestActivity, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, pushTestActivity$initView$5$1, 3, null);
    }

    private static final void k0(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(pushTestActivity);
        PushTestActivity$initView$6$1 pushTestActivity$initView$6$1 = new PushTestActivity$initView$6$1(appCompatButton, pushTestActivity, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, pushTestActivity$initView$6$1, 3, null);
    }

    private static final void l0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.x0();
    }

    private static final void m0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.u0();
    }

    private static final void n0(PushTestActivity pushTestActivity, View object) {
        Toast.makeText((Context)pushTestActivity, "\u89e6\u53d1\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001", 0).show();
        object = new ActivatePushFeature();
        ((ActivatePushFeature)object).init(pushTestActivity);
        ((ActivatePushFeature)object).onTrigger(4);
    }

    private final boolean o0() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        boolean bl = true;
        if (n8 < n9) {
            return bl;
        }
        String string2 = "android.permission.POST_NOTIFICATIONS";
        n8 = androidx.core.content.b.checkSelfPermission(this, string2);
        if (n8 != 0) {
            bl = false;
        }
        return bl;
    }

    private final List p0() {
        Object object = this.q0();
        object = object != null ? ((SdkPullMsgResp)object).getItems() : null;
        if (object == null) {
            object = CollectionsKt.l();
        }
        return object;
    }

    private final SdkPullMsgResp q0() {
        Object object = null;
        Object object2 = Result.Companion;
        object2 = this.e0();
        object2 = this.r0((String)object2);
        if (object2 == null) {
            return null;
        }
        Object object3 = SdkPullMsgResp.class;
        object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object3);
        object2 = (SdkPullMsgResp)object2;
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object2);
        if (!bl) {
            object = object2;
        }
        return (SdkPullMsgResp)object;
    }

    /*
     * Exception decompiling
     */
    private final String r0(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 10[TRYBLOCK] [13 : 95->103)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object s0(Continuation var1_1) {
        var2_2 = this;
        var3_3 = var1_1;
        var4_4 = var1_1 instanceof PushTestActivity$seedLocalPushFromPreset$1;
        if (!var4_4) ** GOTO lbl-1000
        var5_5 = var1_1;
        var5_5 = (PushTestActivity$seedLocalPushFromPreset$1)var1_1;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new PushTestActivity$seedLocalPushFromPreset$1(var2_2, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 1;
        if (var7_7 == 0) ** GOTO lbl27
        if (var7_7 == var8_8) {
            var10_10 = var5_5.J$0;
            var12_11 = (ArrayList<Object>)var5_5.L$1;
            var5_5 = (SdkPullMsgResp)var5_5.L$0;
            ResultKt.b(var3_3);
        } else {
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
lbl27:
            // 1 sources

            ResultKt.b(var3_3);
            var3_3 = this.q0();
            var7_7 = 0;
            var13_12 = null;
            if (var3_3 == null) {
                return Boxing.d(0);
            }
            var14_13 = var3_3.getItems();
            if (var14_13 == null) {
                var14_13 = CollectionsKt.l();
            }
            if (var15_14 = var14_13.isEmpty()) {
                return Boxing.d(0);
            }
            var16_15 = System.currentTimeMillis();
            var14_13 = (Iterable)var14_13;
            var19_17 = CollectionsKt.v((Iterable)var14_13, 10);
            var18_16 = new ArrayList<Object>(var19_17);
            var14_13 = var14_13.iterator();
            while (true) {
                var19_17 = (int)var14_13.hasNext();
                var20_18 = null;
                if (var19_17 == 0) break;
                var21_19 = var14_13.next();
                var22_20 = var7_7 + 1;
                if (var7_7 < 0) {
                    CollectionsKt.u();
                }
                var23_21 = var21_19;
                var23_21 = (LocalPushMessage)var21_19;
                if ((var21_19 = var23_21.getMessageId()) == null) {
                    var21_19 = new StringBuilder();
                    var21_19.append(var16_15);
                    var24_22 = "_";
                    var21_19.append(var24_22);
                    var21_19.append(var7_7);
                    var21_19 = var21_19.toString();
                }
                if ((var24_22 = var23_21.getSource()) == null) {
                    var24_22 = "push";
                }
                var25_23 = var24_22;
                var24_22 = var23_21.getType();
                if (var24_22 == null) {
                    var24_22 = "1";
                }
                var26_24 = var7_7;
                var28_25 = var16_15 + var26_24;
                var30_26 = 192892;
                var31_27 = 0;
                var32_28 = 0L;
                var34_29 = true;
                var35_30 = var21_19;
                var13_12 = LocalPushMessage.copy$default((LocalPushMessage)var23_21, 0, (String)var21_19, null, null, null, null, null, var25_23, null, var24_22, var28_25, 0, var32_28, false, false, null, var34_29, 0, var30_26, null);
                if ((var24_22 = var13_12.getDeeplink()) != null) {
                    var31_27 = 4;
                    var35_30 = "%MSGID%";
                    var20_18 = StringsKt.Q(var24_22, (String)var35_30, (String)var21_19, false, var31_27, null);
                }
                var13_12.setDeeplink(var20_18);
                var18_16.add(var13_12);
                var7_7 = var22_20;
            }
            var13_12 = y0.b();
            var14_13 = new PushTestActivity$seedLocalPushFromPreset$2(var18_16, null);
            var5_5.L$0 = var3_3;
            var5_5.L$1 = var18_16;
            var5_5.J$0 = var16_15;
            var5_5.label = var8_8;
            if ((var5_5 = kotlinx.coroutines.i.g((CoroutineContext)var13_12, (Function2)var14_13, (Continuation)var5_5)) == var9_9) {
                return var9_9;
            }
            var5_5 = var3_3;
            var10_10 = var16_15;
            var12_11 = var18_16;
        }
        var3_3 = var5_5.getConfig();
        if (var3_3 != null) {
            var5_5 = PushPreference.a;
            var5_5.o(var2_2, (PushConfig)var3_3);
        }
        PushPreference.a.x(var2_2, var10_10);
        return Boxing.d(var12_11.size());
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void t0(boolean bl) {
        void var1_4;
        int n8;
        boolean bl2 = this.o0();
        if (!bl2) {
            int n9 = R$string.push_test_no_notification_permission;
            String string2 = this.getString(n9);
            Toast.makeText((Context)this, string2, 0).show();
            return;
        }
        this.c0();
        String string3 = bl ? "RAW-GROUP" : "RAW-NO-GROUP";
        int n10 = 0;
        while (n10 < (n8 = 4)) {
            n8 = c.incrementAndGet();
            AtomicInteger atomicInteger = b;
            int n11 = atomicInteger.incrementAndGet();
            Object object = ((Context)this).getPackageName();
            ++n10;
            Object object2 = new StringBuilder();
            ((StringBuilder)object2).append("pkg=");
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(", seq=");
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(", idx=");
            ((StringBuilder)object2).append(n10);
            ((StringBuilder)object2).append("/4, grouped=");
            ((StringBuilder)object2).append(bl);
            object = ((StringBuilder)object2).toString();
            String string4 = "push_test_independent_channel";
            object2 = new NotificationCompat$m(this, string4);
            boolean bl3 = R$drawable.push_small_logo;
            object2 = ((NotificationCompat$m)object2).J(bl3 ? 1 : 0);
            bl3 = true;
            object2 = ((NotificationCompat$m)object2).l(bl3).G(bl3 ? 1 : 0);
            String string5 = this.d0();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            String string6 = " ";
            stringBuilder.append(string6);
            stringBuilder.append(string5);
            string5 = " #";
            stringBuilder.append(string5);
            stringBuilder.append(n8);
            Object object3 = stringBuilder.toString();
            object3 = ((NotificationCompat$m)object2).q((CharSequence)object3).p((CharSequence)object);
            object2 = new NotificationCompat$k();
            object = ((NotificationCompat$k)object2).q((CharSequence)object);
            object3 = ((NotificationCompat$m)object3).L((NotificationCompat$p)object);
            long l8 = System.currentTimeMillis();
            object3 = ((NotificationCompat$m)object3).P(l8).I(bl3);
            object = "setShowWhen(...)";
            Intrinsics.g(object3, (String)object);
            if (bl) {
                object = ((NotificationCompat$m)object3).y("push_test_independent_group_key");
                ((NotificationCompat$m)object).z(false);
            }
            object = t.d(this);
            object3 = ((NotificationCompat$m)object3).c();
            ((t)object).f(n11, (Notification)object3);
        }
        if (bl) {
            int n12 = R$string.push_test_raw_group_sent;
        } else {
            int n13 = R$string.push_test_raw_no_group_sent;
        }
        String string7 = this.getString((int)var1_4);
        Toast.makeText((Context)this, string7, 0).show();
    }

    private final void u0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        PushTestActivity$showLocalPushList$1 pushTestActivity$showLocalPushList$1 = new PushTestActivity$showLocalPushList$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, pushTestActivity$showLocalPushList$1, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void v0() {
        PushTestActivity pushTestActivity = this;
        Object object = this.p0();
        int n8 = object.isEmpty();
        if (n8 != 0) {
            int n9 = R$string.push_test_pull_parse_failed;
            object = this.getString(n9);
            Toast.makeText((Context)this, (CharSequence)object, 0).show();
            return;
        }
        long l8 = System.currentTimeMillis();
        object = (Iterable)object;
        n8 = 10;
        object = CollectionsKt.K0((Iterable)object, n8);
        n8 = CollectionsKt.v((Iterable)object, n8);
        ArrayList<Object> arrayList = new ArrayList<Object>(n8);
        object = object.iterator();
        n8 = 0;
        Object object2 = null;
        while (true) {
            String string2;
            Object object3;
            CharSequence charSequence;
            Object object4;
            String string3;
            boolean bl;
            if (!(bl = object.hasNext())) {
                object = new com.transsion.mpush.core.renderer.v();
                string3 = this.d0();
                object4 = object2;
                object2 = new PermanentConfig(true, null, 0, string3, 4, null);
                ((AbsPermanentNotificationRenderer)object).J(pushTestActivity, arrayList, (PermanentConfig)object2);
                int n10 = arrayList.size();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("show permanent size=");
                ((StringBuilder)object2).append(n10);
                object = ((StringBuilder)object2).toString();
                Toast.makeText((Context)pushTestActivity, (CharSequence)object, 0).show();
                return;
            }
            object4 = object.next();
            int n11 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if ((charSequence = ((LocalPushMessage)(object4 = (LocalPushMessage)object4)).getMessageId()) == null) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(l8);
                object3 = "_";
                ((StringBuilder)charSequence).append((String)object3);
                ((StringBuilder)charSequence).append(n8);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            if ((object3 = ((LocalPushMessage)object4).getDeeplink()) != null) {
                int n12 = 4;
                string2 = null;
                string3 = "%MSGID%";
                CharSequence charSequence2 = charSequence;
                object3 = StringsKt.Q((String)object3, string3, (String)charSequence, false, n12, null);
            } else {
                object3 = null;
            }
            String string4 = object3;
            Object object5 = object3 = CollectionsKt.k0(((LocalPushMessage)object4).getImageArray());
            object5 = (String)object3;
            string2 = ((LocalPushMessage)object4).getTitle();
            int n13 = 1;
            string3 = null;
            object3 = object2;
            object2 = new PermanentPushMessage(0, string4, (String)charSequence, (String)object5, string2, n13, null);
            arrayList.add(object2);
            n8 = n11;
        }
    }

    private final void w0() {
        Object object;
        PushTestActivity pushTestActivity = this;
        Object object2 = object = CollectionsKt.k0(this.p0());
        object2 = (LocalPushMessage)object;
        object = null;
        if (object2 == null) {
            int n8 = R$string.push_test_pull_parse_failed;
            object2 = this.getString(n8);
            Toast.makeText((Context)this, (CharSequence)object2, 0).show();
            return;
        }
        long l8 = System.currentTimeMillis();
        String string2 = String.valueOf(l8);
        String string3 = this.d0();
        Object object3 = ((LocalPushMessage)object2).getSource();
        if (object3 == null) {
            object3 = "push";
        }
        String string4 = object3;
        object3 = ((LocalPushMessage)object2).getType();
        if (object3 == null) {
            object3 = "1";
        }
        int n9 = 192888;
        int n10 = 0;
        long l9 = 0L;
        boolean bl = true;
        String string5 = string2;
        String string6 = string2;
        string2 = object3;
        if ((object3 = ((LocalPushMessage)(object2 = LocalPushMessage.copy$default((LocalPushMessage)object2, 0, string5, string3, null, null, null, null, string4, null, (String)object3, l8, 0, l9, false, false, null, bl, 0, n9, null))).getDeeplink()) != null) {
            n10 = 4;
            string5 = "%MSGID%";
            string3 = string6;
            object3 = StringsKt.Q((String)object3, string5, string6, false, n10, null);
        } else {
            object3 = null;
        }
        ((LocalPushMessage)object2).setDeeplink((String)object3);
        object3 = new s();
        ((AbsNotificationRenderer)object3).show(pushTestActivity, (LocalPushMessage)object2);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("show standard msgId=");
        object3 = string6;
        ((StringBuilder)object2).append(string6);
        object2 = ((StringBuilder)object2).toString();
        Toast.makeText((Context)pushTestActivity, (CharSequence)object2, 0).show();
    }

    private final void x0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        PushTestActivity$simulateSchedulePush$1 pushTestActivity$simulateSchedulePush$1 = new PushTestActivity$simulateSchedulePush$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, pushTestActivity$simulateSchedulePush$1, 3, null);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$layout.activity_push_test;
        this.setContentView(n8);
        this.initView();
    }
}

