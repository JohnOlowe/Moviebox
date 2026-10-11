/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.postdetail.shorttv.factory.ShortTvHistoryProvider$getHistory$1;
import com.transsion.postdetail.shorttv.factory.ShortTvHistoryProvider$saveHistory$1;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import my.e;
import qs.h;

public final class ShortTvHistoryProvider
implements h {
    /*
     * Unable to fully structure code
     */
    public Object a(Subject var1_1, ShortTVItem var2_2, long var3_3, Continuation var5_4) {
        var6_5 = var5_4;
        var7_6 = var5_4 instanceof ShortTvHistoryProvider$saveHistory$1;
        if (!var7_6) ** GOTO lbl-1000
        var8_7 = var5_4;
        var8_7 = (ShortTvHistoryProvider$saveHistory$1)var5_4;
        var9_8 = var8_7.label;
        var10_9 = -1 << -1;
        var11_10 = var9_8 & var10_9;
        if (var11_10 != 0) {
            var8_7.label = var9_8 -= var10_9;
        } else lbl-1000:
        // 2 sources

        {
            var8_7 = new ShortTvHistoryProvider$saveHistory$1(this, (Continuation)var6_5);
        }
        var6_5 = var8_7.result;
        var12_11 = IntrinsicsKt.f();
        var11_10 = var8_7.label;
        var13_12 = 1;
        if (var11_10 == 0) ** GOTO lbl23
        if (var11_10 == var13_12) {
            ResultKt.b(var6_5);
        } else {
            var6_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var6_5;
lbl23:
            // 1 sources

            ResultKt.b(var6_5);
            var14_13 = var1_1.getSubjectId();
            var15_14 = "";
            var16_15 = var14_13 == null ? var15_14 : var14_13;
            var14_13 = var2_2.getId();
            var17_16 = var14_13 == null ? var15_14 : var14_13;
            var18_17 = var2_2.getEp();
            var19_18 = var2_2.getSe();
            var20_19 = var1_1.getTotalEpisode();
            var21_20 = var1_1.getTitle();
            var22_21 = var1_1.getDescription();
            var14_13 = var1_1.getCover();
            var15_14 = null;
            var23_22 = var14_13 != null ? (var14_13 = var14_13.getUrl()) : null;
            var14_13 = var1_1.getCover();
            var24_23 = var14_13 != null ? (var14_13 = var14_13.getThumbnail()) : null;
            var25_24 = var2_2.getVideoId();
            var14_13 = var2_2.getVideo();
            var26_25 = var14_13 != null && (var14_13 = var14_13.getVideoAddress()) != null ? (var14_13 = var14_13.getUrl()) : null;
            var27_26 = System.currentTimeMillis();
            var29_27 = 8192;
            var15_14 = var6_5;
            var6_5 = new ShortTVPlayBean((String)var16_15, (String)var17_16, var18_17, var19_18, var20_19, var3_3, var21_20, var22_21, (String)var23_22, (String)var24_23, var25_24, (String)var26_25, var27_26, null, var29_27, null);
            var14_13 = AppDatabase.p;
            var15_14 = Utils.a();
            var16_15 = "getApp(...)";
            Intrinsics.g(var15_14, (String)var16_15);
            var14_13 = var14_13.b((Context)var15_14).x1();
            var8_7.label = var13_12;
            var6_5 = var14_13.g((ShortTVPlayBean)var6_5, (Continuation)var8_7);
            if (var6_5 == var12_11) {
                return var12_11;
            }
        }
        var6_5 = new e((boolean)var13_12, false);
        var8_7 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        var12_11 = e.class.getName();
        Intrinsics.g(var12_11, "getName(...)");
        var8_7.postEvent((String)var12_11, var6_5, 0L);
        return Unit.a;
    }

    public Object b(String object, String object2, Continuation continuation) {
        Object object3 = AppDatabase.p;
        Application application = Utils.a();
        String string2 = "getApp(...)";
        Intrinsics.g(application, string2);
        object3 = ((AppDatabase$g1)object3).b(application).x1();
        object = object3.b((String)object, (String)object2, continuation);
        object2 = IntrinsicsKt.f();
        if (object == object2) {
            return object;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public Object c(String var1_1, Continuation var2_2) {
        var3_3 = var2_2;
        var4_4 = var2_2 instanceof ShortTvHistoryProvider$getHistory$1;
        if (!var4_4) ** GOTO lbl-1000
        var5_5 = var2_2;
        var5_5 = (ShortTvHistoryProvider$getHistory$1)var2_2;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new ShortTvHistoryProvider$getHistory$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var8_8 = var5_5.label;
        var10_10 = 1;
        if (var8_8 == 0) ** GOTO lbl23
        if (var8_8 == var10_10) {
            ResultKt.b(var3_3);
        } else {
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
lbl23:
            // 1 sources

            ResultKt.b(var3_3);
            var3_3 = AppDatabase.p;
            var11_11 = Utils.a();
            var12_12 = "getApp(...)";
            Intrinsics.g(var11_11, var12_12);
            var3_3 = var3_3.b((Context)var11_11).x1();
            var5_5.label = var10_10;
            var11_11 = var1_1;
            var3_3 = var3_3.e(var1_1, (Continuation)var5_5);
            if (var3_3 == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (ShortTVPlayBean)var3_3;
        if (var3_3 == null) {
            return null;
        }
        var9_9 = var5_5;
        var11_11 = var3_3.getSubjectId();
        var13_13 = var3_3.getId();
        var14_14 = var3_3.getEp();
        var15_15 = var3_3.getSe();
        var16_16 = var3_3.getTotalEp();
        var17_17 = var3_3.getProgress();
        var19_18 = var3_3.getTitle();
        var20_19 = var3_3.getDescription();
        var21_20 = var3_3.getCoverUrl();
        var22_21 = var3_3.getThumbnail();
        var23_22 = var3_3.getVideoId();
        var24_23 = var3_3.getVideoUrl();
        var25_24 = var3_3.getTimeStamp();
        var27_25 = var3_3.getSubtitleSelectId();
        var5_5 = new ShortTvInnerPlayBean((String)var11_11, var13_13, var14_14, var15_15, var16_16, var17_17, var19_18, var20_19, var21_20, var22_21, var23_22, var24_23, var25_24, var27_25);
        return var5_5;
    }
}

