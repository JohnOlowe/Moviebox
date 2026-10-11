/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.google.firebase.messaging.RemoteMessage;
import com.transsion.mpush.api.IFcmMessageInterceptor;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.features.FcmPushFeature$a;
import com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1;
import com.transsion.mpush.core.features.FcmPushFeature$onMessageReceive$1;
import com.transsion.mpush.core.renderer.k;
import com.transsion.mpush.core.utils.c;
import com.transsion.push.PushManager;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import org.json.JSONObject;

public final class FcmPushFeature
implements IPushFeature {
    public static final FcmPushFeature$a f;
    private Context a;
    private final n0 b;
    private INotificationRenderer c;
    private IFcmMessageInterceptor d;
    private Function0 e;

    static {
        FcmPushFeature$a fcmPushFeature$a;
        f = fcmPushFeature$a = new FcmPushFeature$a(null);
    }

    public FcmPushFeature() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.b = object = o0.a(object.plus(i02));
        this.c = object = new k();
    }

    public static final /* synthetic */ Object a(FcmPushFeature fcmPushFeature, String string2, Object object, Continuation continuation) {
        return fcmPushFeature.c(string2, object, continuation);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object c(String var1_1, Object var2_2, Continuation var3_3) {
        block19: {
            block22: {
                block21: {
                    block20: {
                        var4_4 = this;
                        var5_5 = var1_1;
                        var6_6 = var2_2;
                        var7_8 = var3_3;
                        var8_9 = var3_3 instanceof FcmPushFeature$handleMessage$1;
                        if (!var8_9) ** GOTO lbl-1000
                        var9_10 = var3_3;
                        var9_10 = (FcmPushFeature$handleMessage$1)var3_3;
                        var10_11 = var9_10.label;
                        var11_12 = -1 << -1;
                        var12_13 = var10_11 & var11_12;
                        if (var12_13 != 0) {
                            var9_10.label = var10_11 -= var11_12;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var9_10 = new FcmPushFeature$handleMessage$1(var4_4, (Continuation)var7_8);
                        }
                        var7_8 = var9_10.result;
                        var13_14 = IntrinsicsKt.f();
                        var11_12 = var9_10.label;
                        var12_13 = 0;
                        var14_15 = null;
                        var15_16 = "context";
                        var16_17 = null;
                        var17_18 = 1;
                        if (var11_12 == 0) break block20;
                        if (var11_12 != var17_18) {
                            var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var6_6;
                        }
                        var6_6 = (String)var9_10.L$1;
                        var5_5 = (String)var9_10.L$0;
                        try {
                            ResultKt.b(var7_8);
                            ** GOTO lbl-1000
                        }
                        catch (Exception var6_7) {
                            break block19;
                        }
                    }
                    ResultKt.b(var7_8);
                    var18_20 = var6_6 instanceof RemoteMessage;
                    var19_19 = "null cannot be cast to non-null type kotlin.collections.Map<*, *>";
                    if (var18_20 == 0) break block21;
                    {
                        var20_21 = var6_6;
                        var20_21 = (RemoteMessage)var6_6;
                        var20_21 = var20_21.getData();
                        Intrinsics.f(var20_21, (String)var19_19);
                        var7_8 = new JSONObject((Map)var20_21);
                        var7_8 = var7_8.toString();
                        ** GOTO lbl64
                    }
                }
                var18_20 = var6_6 instanceof Map;
                if (var18_20 == 0) break block22;
                {
                    Intrinsics.f(var6_6, (String)var19_19);
                    var19_19 = var6_6;
                    var19_19 = (Map)var6_6;
                    var7_8 = new JSONObject((Map)var19_19);
                    var7_8 = var7_8.toString();
                    ** GOTO lbl64
                }
            }
            var18_20 = var6_6 instanceof String;
            if (var18_20 == 0) ** GOTO lbl62
            var7_8 = var6_6;
            {
                block23: {
                    var7_8 = (String)var6_6;
                    break block23;
lbl62:
                    // 1 sources

                    var18_20 = 0;
                    var7_8 = null;
                }
                if (var7_8 == null) {
                    var20_21 = lg.a.a;
                    var21_22 = "FcmPushFeature";
                    if (var6_6 != null) {
                        var6_6 = var2_2.getClass();
                        var16_17 = var6_6.getSimpleName();
                    }
                    var6_6 = new StringBuilder();
                    var7_8 = "\u3010FCM\u63a8\u9001\u3011\u6d88\u606f\u89e3\u6790\u5931\u8d25\uff0c\u6d88\u606fID\uff1a";
                    var6_6.append((String)var7_8);
                    var6_6.append(var5_5);
                    var7_8 = "\uff0c\u6d88\u606f\u7c7b\u578b\u4e0d\u652f\u6301\uff1a";
                    var6_6.append((String)var7_8);
                    var6_6.append((String)var16_17);
                    var22_24 = var6_6.toString();
                    var23_26 = 4;
                    var24_28 = false;
                    a$a.l((a$a)var20_21, var21_22, var22_24, false, var23_26, null);
                    return Unit.a;
                }
                var20_21 = lg.a.a;
                var21_23 = "FcmPushFeature";
                var25_30 = var7_8.length();
                var19_19 = new StringBuilder();
                var22_25 = "\u3010FCM\u63a8\u9001\u3011\u6d88\u606f\u89e3\u6790\u6210\u529f\uff0c\u6d88\u606fID\uff1a";
                var19_19.append((String)var22_25);
                var19_19.append(var5_5);
                var22_25 = "\uff0cPayload\u957f\u5ea6\uff1a";
                var19_19.append((String)var22_25);
                var19_19.append(var25_30);
                var6_6 = var19_19.toString();
                var22_25 = new String[]{var6_6};
                var23_27 = 4;
                var24_29 = 0;
                a$a.r((a$a)var20_21, (String)var21_23, var22_25, false, var23_27, null);
                var6_6 = var4_4.d;
                if (var6_6 == null) ** GOTO lbl128
                var19_19 = var4_4.a;
                if (var19_19 == null) {
                    Intrinsics.z(var15_16);
                    var11_12 = 0;
                    var19_19 = null;
                }
                var9_10.L$0 = var5_5;
                var9_10.L$1 = var7_8;
                var9_10.label = var17_18;
                if ((var6_6 = var6_6.intercept((Context)var19_19, (String)var7_8, (Continuation)var9_10)) == var13_14) {
                    return var13_14;
                }
                var26_31 = var7_8;
                var7_8 = var6_6;
                var6_6 = var26_31;
            }
lbl-1000:
            // 2 sources

            {
                var7_8 = (Boolean)var7_8;
                var18_20 = var7_8.booleanValue();
                if (var18_20 == var17_18) {
                    var7_8 = var6_6;
                    var12_13 = var17_18;
                } else {
                    var7_8 = var6_6;
                }
lbl128:
                // 3 sources

                if (var12_13 != 0) {
                    var27_32 = lg.a.a;
                    var20_21 = "FcmPushFeature";
                    var6_6 = new StringBuilder();
                    var7_8 = "\u3010FCM\u63a8\u9001\u3011\u6d88\u606f\u5df2\u88ab\u62e6\u622a\u5668\u5904\u7406\uff0c\u6d88\u606fID\uff1a";
                    var6_6.append((String)var7_8);
                    var6_6.append(var5_5);
                    var7_8 = "\uff0c\u5904\u7406\u7ed3\u675f";
                    var6_6.append((String)var7_8);
                    var6_6 = var6_6.toString();
                    var21_23 = new String[]{var6_6};
                    var24_29 = 4;
                    var23_27 = 0;
                    var22_25 = null;
                    a$a.r(var27_32, (String)var20_21, var21_23, false, var24_29, null);
                    return Unit.a;
                }
                var6_6 = LocalPushMessage.class;
                var6_6 = o.d((String)var7_8, var6_6);
                if ((var6_6 = (LocalPushMessage)var6_6) == null) {
                    var27_33 = lg.a.a;
                    var20_21 = "FcmPushFeature";
                    var6_6 = new StringBuilder();
                    var7_8 = "\u3010FCM\u63a8\u9001\u3011\u6d88\u606f\u89e3\u6790\u4e3aLocalPushMessage\u5931\u8d25\uff0c\u6d88\u606fID\uff1a";
                    var6_6.append((String)var7_8);
                    var6_6.append(var5_5);
                    var7_8 = "\uff0c\u6d88\u606f\u7ec8\u6b62";
                    var6_6.append((String)var7_8);
                    var21_23 = var6_6.toString();
                    var24_29 = 4;
                    var23_27 = 0;
                    var22_25 = null;
                    a$a.l(var27_33, (String)var20_21, (String)var21_23, false, var24_29, null);
                    return Unit.a;
                }
                var7_8 = PushManager.getInstance();
                var9_10 = StringsKt.x(var5_5);
                var28_35 = var9_10 != null ? var9_10.longValue() : 0L;
                var7_8.trackArrive(var28_35);
                var6_6.setMessageId(var5_5);
                var7_8 = "fcm_push";
                var6_6.setSource((String)var7_8);
                var7_8 = PushMsgType.ONLINE_JSON_PUSH;
                var7_8 = var7_8.getType();
                var6_6.setType((String)var7_8);
                var7_8 = com.transsion.mpush.core.utils.c.a;
                var9_10 = var6_6.getDeeplink();
                var13_14 = "msg_type";
                var7_8 = var7_8.e((String)var9_10, (String)var13_14);
                var9_10 = lg.a.a;
                var20_21 = "FcmPushFeature";
                var13_14 = var6_6.getTitle();
                var19_19 = new StringBuilder();
                var14_15 = "\u3010FCM\u63a8\u9001\u3011\u8bc6\u522b\u4e3a\u672c\u5730\u63a8\u9001\u6d88\u606f\uff0c\u6d88\u606fID\uff1a";
                var19_19.append(var14_15);
                var19_19.append(var5_5);
                var14_15 = "\uff0c\u6d88\u606f\u7c7b\u578b\uff1a";
                var19_19.append(var14_15);
                var19_19.append((String)var7_8);
                var7_8 = "\uff0c\u6807\u9898\uff1a";
                var19_19.append((String)var7_8);
                var19_19.append((String)var13_14);
                var21_23 = var19_19.toString();
                var24_29 = 4;
                var23_27 = 0;
                var22_25 = null;
                var27_34 = var9_10;
                a$a.l((a$a)var9_10, (String)var20_21, (String)var21_23, false, var24_29, null);
                var20_21 = "FcmPushFeature";
                var7_8 = new StringBuilder();
                var13_14 = "\u3010FCM\u63a8\u9001\u3011\u5f00\u59cb\u5c55\u793a\u901a\u77e5\uff0c\u6d88\u606fID\uff1a";
                var7_8.append((String)var13_14);
                var7_8.append(var5_5);
                var7_8 = var7_8.toString();
                var21_23 = new String[]{var7_8};
                var24_29 = 4;
                var23_27 = 0;
                var22_25 = null;
                a$a.r((a$a)var9_10, (String)var20_21, var21_23, false, var24_29, null);
                var7_8 = var4_4.c;
                var9_10 = var4_4.a;
                if (var9_10 == null) {
                    Intrinsics.z(var15_16);
                } else {
                    var16_17 = var9_10;
                }
                var7_8.show((Context)var16_17, (LocalPushMessage)var6_6);
                return Unit.a;
            }
        }
        var7_8 = lg.a.a;
        var9_10 = new StringBuilder();
        var9_10.append("\u3010FCM\u63a8\u9001\u3011\u6d88\u606f\u5904\u7406\u5f02\u5e38\uff0c\u6d88\u606fID\uff1a");
        var9_10.append(var5_5);
        var5_5 = "\uff0c\u5f02\u5e38\uff1a";
        var9_10.append(var5_5);
        var9_10.append(var6_7);
        var13_14 = var9_10.toString();
        var12_13 = 4;
        var15_16 = null;
        var9_10 = "FcmPushFeature";
        var11_12 = 0;
        var19_19 = null;
        a$a.l((a$a)var7_8, (String)var9_10, (String)var13_14, false, var12_13, null);
        var6_7.printStackTrace();
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void e() {
        Object object;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = this.c;
                        boolean bl = object3 instanceof com.transsion.mpush.core.renderer.i;
                        object2 = null;
                        if (!bl) return;
                        object3 = (com.transsion.mpush.core.renderer.i)object3;
                        if (object3 == null) {
                            return;
                        }
                        try {
                            object = Result.Companion;
                            object = this.a;
                            if (object != null) break block3;
                            object = "context";
                            Intrinsics.z((String)object);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object2 = object;
                }
                ((com.transsion.mpush.core.renderer.i)object3).l((Context)object2);
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block6;
            }
            object = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) return;
        object = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010FCM\u63a8\u9001\u3011\u9884\u521b\u5efa\u901a\u77e5\u6e20\u9053\u5931\u8d25\uff1a");
        ((StringBuilder)object2).append(object3);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        object2 = "FcmPushFeature";
        a$a.l((a$a)object, (String)object2, string2, false, n8, null);
    }

    public final Function0 b() {
        return this.e;
    }

    public final void d(IFcmMessageInterceptor iFcmMessageInterceptor) {
        Intrinsics.h(iFcmMessageInterceptor, "interceptor");
        this.d = iFcmMessageInterceptor;
    }

    public void destroy() {
        o0.d(this.b, null, 1, null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
        this.e();
    }

    public void onMessageReceive(String string2, Object object) {
        Intrinsics.h(string2, "msgId");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010FCM\u63a8\u9001\u3011\u6536\u5230FCM\u6d88\u606f\uff0c\u6d88\u606fID\uff1a");
        stringBuilder.append(string2);
        stringBuilder.append("\uff0c\u5f00\u59cb\u5904\u7406");
        String string3 = stringBuilder.toString();
        a$a.l(a$a, "FcmPushFeature", string3, false, 4, null);
        n0 n02 = this.b;
        FcmPushFeature$onMessageReceive$1 fcmPushFeature$onMessageReceive$1 = new FcmPushFeature$onMessageReceive$1(this, string2, object, null);
        i.d(n02, null, null, fcmPushFeature$onMessageReceive$1, 3, null);
    }

    public void onTrigger(int n8) {
        int n9 = 3;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            String[] stringArray = new String[]{"\u3010FCM\u63a8\u9001\u3011NETWORK_CONNECTED\uff0c\u6267\u884c token \u6821\u9a8c\u4e0a\u62a5"};
            int n10 = 4;
            String string2 = "FcmPushFeature";
            a$a.r(a$a, string2, stringArray, false, n10, null);
            m m8 = m.a;
            m8.h();
        }
    }

    public boolean refreshMessage(Object object) {
        Object object2;
        Object object3 = "message";
        Intrinsics.h(object, (String)object3);
        boolean bl = object instanceof LocalPushMessage;
        if (bl && (bl = Intrinsics.c(object3 = ((LocalPushMessage)(object = (LocalPushMessage)object)).getSource(), object2 = "fcm_push"))) {
            object3 = this.c;
            object2 = this.a;
            if (object2 == null) {
                Intrinsics.z("context");
                object2 = null;
            }
            object3.show((Context)object2, (LocalPushMessage)object);
            return true;
        }
        return false;
    }
}

