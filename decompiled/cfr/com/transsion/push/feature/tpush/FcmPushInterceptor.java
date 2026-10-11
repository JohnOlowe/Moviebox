/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.tpush;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.mpush.api.IFcmMessageInterceptor;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.mpush.core.utils.c;
import com.transsion.push.PushManager;
import com.transsion.push.feature.sport.ServerMatchListItemData;
import com.transsion.push.feature.sport.SportsNotificationRenderer;
import com.transsion.push.feature.tpush.FcmPushInterceptor$a;
import com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1;
import com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1;
import com.transsion.push.feature.tpush.FcmPushInterceptor$onLogRetrieve$1;
import com.transsion.push.feature.tpush.IRefreshConfig;
import com.transsion.push.feature.tpush.a;
import com.transsion.push.feature.tpush.b;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import org.json.JSONObject;

public final class FcmPushInterceptor
implements IFcmMessageInterceptor {
    public static final FcmPushInterceptor$a c;
    private final Lazy a;
    private final Lazy b;

    static {
        FcmPushInterceptor$a fcmPushInterceptor$a;
        c = fcmPushInterceptor$a = new FcmPushInterceptor$a(null);
    }

    public FcmPushInterceptor() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ SportsNotificationRenderer a() {
        return FcmPushInterceptor.j();
    }

    public static /* synthetic */ com.transsion.push.feature.sport.a b() {
        return FcmPushInterceptor.g();
    }

    public static final /* synthetic */ Object c(FcmPushInterceptor fcmPushInterceptor, Context context, LocalPushMessage localPushMessage, Continuation continuation) {
        return fcmPushInterceptor.f(context, localPushMessage, continuation);
    }

    private final com.transsion.push.feature.sport.a d() {
        return (com.transsion.push.feature.sport.a)this.b.getValue();
    }

    private final SportsNotificationRenderer e() {
        return (SportsNotificationRenderer)this.a.getValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object f(Context var1_1, LocalPushMessage var2_2, Continuation var3_3) {
        block8: {
            block9: {
                var4_6 = var3_3 instanceof FcmPushInterceptor$handleSportsMessage$1;
                if (!var4_6) ** GOTO lbl-1000
                var5_7 = var3_3;
                var5_7 = (FcmPushInterceptor$handleSportsMessage$1)var3_3;
                var6_8 = var5_7.label;
                var7_9 = -1 << -1;
                var8_10 = var6_8 & var7_9;
                if (var8_10 != 0) {
                    var5_7.label = var6_8 -= var7_9;
                } else lbl-1000:
                // 2 sources

                {
                    var5_7 = new FcmPushInterceptor$handleSportsMessage$1(this, (Continuation)var3_3);
                }
                var9_11 = var5_7;
                var3_3 = var5_7.result;
                var5_7 = IntrinsicsKt.f();
                var6_8 = var9_11.label;
                var7_9 = 1;
                if (var6_8 == 0) break block9;
                if (var6_8 != var7_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var2_2 = var1_1 = var9_11.L$1;
                var2_2 = (LocalPushMessage)var1_1;
                var1_1 = (Context)var9_11.L$0;
                try {
                    ResultKt.b(var3_3);
                    ** GOTO lbl-1000
                }
                catch (Exception var3_4) {
                    break block8;
                }
            }
            ResultKt.b(var3_3);
            var3_3 = com.transsion.mpush.core.utils.c.a;
            var10_12 = var2_2.getDeeplink();
            var11_13 = var3_3.e((String)var10_12, "id");
            if (var11_13 == null) return Unit.a;
            var12_14 = var11_13.length();
            if (var12_14 != 0) ** GOTO lbl-1000
            return Unit.a;
lbl-1000:
            // 1 sources

            {
                var10_12 = this.d();
                var9_11.L$0 = var1_1;
                var9_11.L$1 = var2_2;
                var9_11.label = var7_9;
                var7_9 = 0;
                var13_15 = 1;
                var3_3 = com.transsion.push.feature.sport.a$a.a((com.transsion.push.feature.sport.a)var10_12, null, var11_13, var9_11, var13_15, null);
                if (var3_3 != var5_7) ** GOTO lbl-1000
                return var5_7;
            }
lbl-1000:
            // 2 sources

            {
                var3_3 = (BaseDto)var3_3;
                var5_7 = var3_3.getCode();
                var10_12 = "0";
                var4_6 = Intrinsics.c(var5_7, var10_12);
                if (var4_6 && (var5_7 = var3_3.getData()) != null) {
                    var5_7 = this.e();
                    var3_3 = var3_3.getData();
                    var3_3 = (ServerMatchListItemData)var3_3;
                    var5_7.J((Context)var1_1, (LocalPushMessage)var2_2, (ServerMatchListItemData)var3_3);
                    return Unit.a;
                }
                var3_3 = this.e();
                var3_3.J((Context)var1_1, (LocalPushMessage)var2_2, null);
                return Unit.a;
            }
        }
        var3_4.printStackTrace();
        var3_5 = this.e();
        var3_5.J((Context)var1_1, (LocalPushMessage)var2_2, null);
        return Unit.a;
    }

    private static final com.transsion.push.feature.sport.a g() {
        return (com.transsion.push.feature.sport.a)zg.c.e.a().h(com.transsion.push.feature.sport.a.class);
    }

    private static final SportsNotificationRenderer j() {
        SportsNotificationRenderer sportsNotificationRenderer = new SportsNotificationRenderer();
        return sportsNotificationRenderer;
    }

    public final void h() {
        Object object = new Object[]{};
        Class<IRefreshConfig> clazz = IRefreshConfig.class;
        if ((object = (IRefreshConfig)TheRouter.d(clazz, (Object[])object)) != null) {
            object.a();
        }
    }

    public final void i(boolean bl) {
        n0 n02 = o0.a(y0.b());
        FcmPushInterceptor$onLogRetrieve$1 fcmPushInterceptor$onLogRetrieve$1 = new FcmPushInterceptor$onLogRetrieve$1(bl, null);
        i.d(n02, null, null, fcmPushInterceptor$onLogRetrieve$1, 3, null);
    }

    /*
     * Unable to fully structure code
     */
    public Object intercept(Context var1_1, String var2_3, Continuation var3_4) {
        block20: {
            block19: {
                block17: {
                    block18: {
                        var4_5 = var3_4 instanceof FcmPushInterceptor$intercept$1;
                        if (!var4_5) ** GOTO lbl-1000
                        var5_6 = var3_4;
                        var5_6 = (FcmPushInterceptor$intercept$1)var3_4;
                        var6_7 = var5_6.label;
                        var7_8 = -1 << -1;
                        var8_9 = var6_7 & var7_8;
                        if (var8_9 != 0) {
                            var5_6.label = var6_7 -= var7_8;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var5_6 = new FcmPushInterceptor$intercept$1(this, (Continuation)var3_4);
                        }
                        var3_4 = var5_6.result;
                        var9_10 = IntrinsicsKt.f();
                        var7_8 = var5_6.label;
                        var8_9 = 1;
                        if (var7_8 == 0) break block17;
                        if (var7_8 != var8_9) break block18;
                        ResultKt.b(var3_4);
                        break block19;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var3_4);
                var3_4 = "clientLogsRetrieve";
                var7_8 = 0;
                var10_11 = null;
                var11_12 = 2;
                var12_13 = null;
                var13_14 = StringsKt.c0((CharSequence)var2_3, (CharSequence)var3_4, false, var11_12, null);
                if (var13_14) {
                    var1_1 = Result.Companion;
                    var1_1 = new JSONObject((String)var2_3);
                    var1_1 = var1_1.optString((String)var3_4);
                    try {
                        var1_1 = Result.constructor-impl(var1_1);
                    }
                    catch (Throwable var1_2) {
                        var2_3 = Result.Companion;
                        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
                    }
                    var14_15 = Result.isFailure-impl(var1_1);
                    if (var14_15) {
                        var15_16 = false;
                        var1_1 = null;
                    }
                    if ((var1_1 = (String)var1_1) != null) {
                        var2_3 = Locale.ROOT;
                        var12_13 = var1_1.toLowerCase((Locale)var2_3);
                        var1_1 = "toLowerCase(...)";
                        Intrinsics.g(var12_13, (String)var1_1);
                    }
                    if (var15_16 = Intrinsics.c(var12_13, var1_1 = "true")) {
                        this.i((boolean)var8_9);
                    }
                    return Boxing.a((boolean)var8_9);
                }
                var3_4 = "configRefreshPush";
                var16_17 = StringsKt.c0((CharSequence)var2_3, (CharSequence)var3_4, false, var11_12, null);
                if (var16_17) {
                    this.h();
                    return Boxing.a((boolean)var8_9);
                }
                var3_4 = LocalPushMessage.class;
                if ((var2_3 = (LocalPushMessage)o.d((String)var2_3, var3_4)) == null) {
                    return Boxing.a(false);
                }
                var3_4 = com.transsion.mpush.core.utils.c.a;
                var17_18 = var2_3.getDeeplink();
                var11_12 = (int)Intrinsics.c(var17_18 = var3_4.e((String)var17_18, "msg_type"), var12_13 = "SportsLiveEventRemind");
                if (var11_12 != 0) {
                    var12_13 = lg.a.a;
                    var10_11 = var2_3.getDeeplink();
                    var17_18 = new StringBuilder();
                    var17_18.append("\u63a5\u6536\u5230SportsLiveEventRemind\u7684\u901a\u77e5\uff0cdeeplink:");
                    var17_18.append((String)var10_11);
                    var18_19 = var17_18.toString();
                    var19_20 = 4;
                    var20_21 = "FcmPushInterceptor";
                    a$a.f((a$a)var12_13, var20_21, var18_19, false, var19_20, null);
                    var10_11 = var2_3.getDeeplink();
                    var17_18 = "msgId";
                    var3_4 = var3_4.e((String)var10_11, (String)var17_18);
                    if (var3_4 == null) {
                        var3_4 = "";
                    }
                    var2_3.setMessageId((String)var3_4);
                    var2_3.setSource("fcm_push");
                    var10_11 = PushMsgType.ONLINE_JSON_PUSH.getType();
                    var2_3.setType((String)var10_11);
                    var10_11 = PushManager.getInstance();
                    var3_4 = StringsKt.x((String)var3_4);
                    var21_22 = var3_4 != null ? var3_4.longValue() : 0L;
                    var10_11.trackArrive(var21_22);
                    var5_6.label = var8_9;
                    var1_1 = this.f((Context)var1_1, (LocalPushMessage)var2_3, var5_6);
                    if (var1_1 == var9_10) {
                        return var9_10;
                    } else {
                        ** GOTO lbl97
                    }
                }
                break block20;
            }
            return Boxing.a((boolean)var8_9);
        }
        return Boxing.a(false);
    }
}

