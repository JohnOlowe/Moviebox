/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.PlayWidgetProvider;
import com.transsion.mbwidget.R$string;
import com.transsion.mbwidget.d;
import com.transsion.mbwidget.data.DeskWidgetResp;
import com.transsion.mbwidget.data.WidgetDataManager$getPlayHistory$1;
import com.transsion.mbwidget.data.WidgetDataManager$getShowList$1;
import com.transsion.mbwidget.data.WidgetDataManager$requestData$1;
import com.transsion.mbwidget.data.WidgetDataManager$saveToCache$1;
import com.transsion.mbwidget.data.WidgetRequestBody;
import com.transsion.mbwidget.data.a;
import com.transsion.mbwidget.data.a$a;
import com.transsion.mbwidget.data.b;
import com.transsion.mbwidget.data.j;
import com.transsion.mbwidget.utils.BitmapUtils;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import zg.c;

public final class WidgetDataManager {
    public static final WidgetDataManager a;
    private static volatile long b;
    private static long c;
    private static final Lazy d;
    private static final Lazy e;
    private static VideoDetailPlayBean f;
    private static final CopyOnWriteArrayList g;
    private static final CopyOnWriteArrayList h;
    private static String i;
    private static volatile CopyOnWriteArrayList j;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        a = copyOnWriteArrayList;
        c = 3540000L;
        copyOnWriteArrayList = new CopyOnWriteArrayList();
        d = LazyKt.b((Function0)((Object)copyOnWriteArrayList));
        copyOnWriteArrayList = new CopyOnWriteArrayList();
        e = LazyKt.b((Function0)((Object)copyOnWriteArrayList));
        g = copyOnWriteArrayList = new CopyOnWriteArrayList();
        h = copyOnWriteArrayList = new CopyOnWriteArrayList();
        j = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    private WidgetDataManager() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object A(Continuation var1_1) {
        block27: {
            block26: {
                block29: {
                    block28: {
                        var2_3 = var1_1 instanceof WidgetDataManager$requestData$1;
                        if (!var2_3) ** GOTO lbl-1000
                        var3_4 = var1_1;
                        var3_4 = (WidgetDataManager$requestData$1)var1_1;
                        var4_5 = var3_4.label;
                        var5_6 = -1 << -1;
                        var6_7 = var4_5 & var5_6;
                        if (var6_7 != 0) {
                            var3_4.label = var4_5 -= var5_6;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var3_4 = new WidgetDataManager$requestData$1(this, (Continuation)var1_1);
                        }
                        var7_8 = var3_4;
                        var1_1 = var3_4.result;
                        var3_4 = IntrinsicsKt.f();
                        var4_5 = var7_8.label;
                        var8_9 = "DeskWidget_";
                        var9_10 = 1;
                        if (var4_5 != 0) {
                            if (var4_5 != var9_10) {
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            var3_4 = (WidgetDataManager)var7_8.L$0;
                            try {
                                ResultKt.b(var1_1);
                                break block26;
                            }
                            finally {
                                break block27;
                            }
                        }
                        ResultKt.b(var1_1);
                        try {
                            var1_1 = Result.Companion;
                            var1_1 = WidgetDataManager.g;
                            var10_13 = var1_1.size();
                            var4_5 = 2;
                            if (var10_13 >= var4_5) break block28;
                        }
                        catch (Throwable var1_2) {}
                        var10_13 = 8;
                        break block29;
                    }
                    var10_13 = 0;
                    var1_1 = null;
                }
                var11_11 = WidgetDataManager.h;
                var4_5 = var11_11.size();
                var5_6 = 3;
                if (var4_5 < var5_6) {
                    var4_5 = 16;
                } else {
                    var4_5 = 0;
                    var11_11 = null;
                }
                var12_12 = this.l();
                var13_14 = new WidgetRequestBody(var10_13, var4_5);
                var7_8.L$0 = this;
                var7_8.label = var9_10;
                var10_13 = 0;
                var1_1 = null;
                var14_15 = 2;
                var15_16 = 0;
                var16_17 = null;
                var11_11 = var12_12;
                var12_12 = var13_14;
                var6_7 = 0;
                var13_14 = null;
                var1_1 = a$a.b((a)var11_11, (WidgetRequestBody)var12_12, null, (Continuation)var7_8, var14_15, null);
                if (var1_1 == var3_4) {
                    return var3_4;
                }
                var3_4 = this;
            }
            var1_1 = (BaseDto)var1_1;
            var11_11 = var1_1.getCode();
            var12_12 = "0";
            var4_5 = (int)Intrinsics.c(var11_11, var12_12);
            if (var4_5 != 0) {
                var1_1 = var1_1.getData();
                if ((var1_1 = (DeskWidgetResp)var1_1) != null) {
                    var11_11 = WidgetDataManager.g;
                    var12_12 = var1_1.getHotList();
                    var12_12 = (Iterable)var12_12;
                    var13_14 = new ArrayList();
                    var12_12 = var12_12.iterator();
                    while (var17_18 = var12_12.hasNext()) {
                        var18_19 = var7_8 = var12_12.next();
                        var18_19 = (Subject)var7_8;
                        var16_17 = var18_19.getCover();
                        if (var16_17 != null && (var16_17 = var16_17.getWidth()) != null) {
                            var15_16 = var16_17.intValue();
                        } else {
                            var15_16 = 0;
                            var16_17 = null;
                        }
                        var18_19 = var18_19.getCover();
                        if (var18_19 != null && (var18_19 = var18_19.getHeight()) != null) {
                            var14_15 = var18_19.intValue();
                        } else {
                            var14_15 = 0;
                            var18_19 = null;
                        }
                        if (var15_16 > var14_15) continue;
                        var13_14.add(var7_8);
                    }
                    var11_11.addAll(var13_14);
                    var11_11 = WidgetDataManager.h;
                    var12_12 = var1_1.getInterestList();
                    var12_12 = (Iterable)var12_12;
                    var13_14 = new ArrayList();
                    var12_12 = var12_12.iterator();
                    while (var17_18 = var12_12.hasNext()) {
                        var18_19 = var7_8 = var12_12.next();
                        var18_19 = (Subject)var7_8;
                        var16_17 = var18_19.getCover();
                        if (var16_17 != null && (var16_17 = var16_17.getWidth()) != null) {
                            var15_16 = var16_17.intValue();
                        } else {
                            var15_16 = 0;
                            var16_17 = null;
                        }
                        var18_19 = var18_19.getCover();
                        if (var18_19 != null && (var18_19 = var18_19.getHeight()) != null) {
                            var14_15 = var18_19.intValue();
                        } else {
                            var14_15 = 0;
                            var18_19 = null;
                        }
                        if (var15_16 > var14_15) continue;
                        var13_14.add(var7_8);
                    }
                    var11_11.addAll(var13_14);
                    var11_11 = var1_1.getSearchBarText();
                    if (var11_11 != null && (var4_5 = var11_11.length()) != 0) {
                        WidgetDataManager.i = var11_11 = var1_1.getSearchBarText();
                    }
                    var11_11 = lg.a.a;
                    var12_12 = var1_1.getHotList();
                    var5_6 = var12_12.size();
                    var13_14 = var1_1.getInterestList();
                    var6_7 = var13_14.size();
                    var7_8 = new StringBuilder();
                    var18_19 = "RequestList: hot:";
                    var7_8.append((String)var18_19);
                    var7_8.append(var5_6);
                    var12_12 = ", in:";
                    var7_8.append((String)var12_12);
                    var7_8.append(var6_7);
                    var12_12 = var7_8.toString();
                    var11_11.c(var8_9, (String)var12_12, (boolean)var9_10);
                    super.B((DeskWidgetResp)var1_1);
                }
            }
            var1_1 = Unit.a;
            return Result.constructor-impl(var1_1);
        }
        var3_4 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 != null) {
            var3_4 = lg.a.a;
            var11_11 = new StringBuilder();
            var12_12 = "requestData -onFailure: ";
            var11_11.append((String)var12_12);
            var11_11.append(var1_1);
            var1_1 = var11_11.toString();
            var3_4.c(var8_9, (String)var1_1, (boolean)var9_10);
        }
        this.f();
        return Unit.a;
    }

    private final void B(DeskWidgetResp deskWidgetResp) {
        n0 n02 = o0.a(y0.b());
        WidgetDataManager$saveToCache$1 widgetDataManager$saveToCache$1 = new WidgetDataManager$saveToCache$1(deskWidgetResp, null);
        kotlinx.coroutines.i.d(n02, null, null, widgetDataManager$saveToCache$1, 3, null);
    }

    private static final VideoDetailPlayDao C() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ a a() {
        return WidgetDataManager.x();
    }

    public static /* synthetic */ VideoDetailPlayDao b() {
        return WidgetDataManager.C();
    }

    public static final /* synthetic */ CopyOnWriteArrayList c() {
        return g;
    }

    public static final /* synthetic */ CopyOnWriteArrayList d() {
        return h;
    }

    public static final /* synthetic */ Object e(WidgetDataManager widgetDataManager, Continuation continuation) {
        return widgetDataManager.A(continuation);
    }

    private final void f() {
        Object object;
        CopyOnWriteArrayList copyOnWriteArrayList = h;
        boolean bl = copyOnWriteArrayList.isEmpty();
        if (!bl && !(bl = (object = g).isEmpty())) {
            return;
        }
        object = this.i();
        if (object != null) {
            Collection collection;
            boolean bl2 = copyOnWriteArrayList.isEmpty();
            if (bl2 && !(bl2 = (collection = (Collection)((DeskWidgetResp)object).getInterestList()).isEmpty())) {
                collection = ((DeskWidgetResp)object).getInterestList();
                copyOnWriteArrayList.addAll(collection);
            }
            if ((bl2 = (copyOnWriteArrayList = g).isEmpty()) && !(bl2 = (collection = (Collection)((DeskWidgetResp)object).getHotList()).isEmpty())) {
                object = ((DeskWidgetResp)object).getHotList();
                copyOnWriteArrayList.addAll(object);
            }
        }
    }

    private final Object g(List object, Continuation object2) {
        boolean bl;
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object3 = (b)object.next();
            CopyOnWriteArrayList copyOnWriteArrayList = g;
            Subject subject = ((b)object3).b();
            copyOnWriteArrayList.remove(subject);
            copyOnWriteArrayList = h;
            object3 = ((b)object3).b();
            copyOnWriteArrayList.remove(object3);
        }
        object = g;
        boolean bl2 = ((CopyOnWriteArrayList)object).isEmpty();
        if (!bl2 && !(bl2 = ((CopyOnWriteArrayList)(object = h)).isEmpty())) {
            return Unit.a;
        }
        object = this.A((Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    private final DeskWidgetResp i() {
        String string2;
        boolean bl;
        Object object = com.transsion.mbwidget.d.a.k().getString("hot_widget_cache_key", null);
        Object object2 = lg.a.a;
        boolean bl2 = true;
        if (object == null) {
            bl = bl2;
        } else {
            bl = false;
            string2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        String string3 = "widget load cache:";
        charSequence.append(string3);
        charSequence.append(bl);
        string2 = charSequence.toString();
        charSequence = "DeskWidget_";
        ((lg.a$a)object2).c((String)charSequence, string2, bl2);
        try {
            object2 = Result.Companion;
            object2 = DeskWidgetResp.class;
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Result.constructor-impl(ResultKt.a(throwable));
            return null;
        }
        object = o.d((String)object, (Class)object2);
        return (DeskWidgetResp)object;
    }

    private final a l() {
        return (a)d.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private final PendingIntent n(Context object, boolean bl, String string2, Integer object2, String string3, String string4, String string5) {
        String string6;
        void var6_7;
        void var5_6;
        String string7;
        String string8;
        Class clazz = bl ? HotSubjectWidgetProvider.class : PlayWidgetProvider.class;
        Intent intent = new Intent((Context)object, clazz);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0xC000000 : 0x8000000;
        String string9 = "appWidgetId";
        intent.putExtra(string9, (Serializable)((Object)string8));
        string8 = "key_deeplink_widget";
        intent.putExtra(string8, string7);
        intent.putExtra("key_subject_id_widget", (String)var5_6);
        string7 = "key_module_name";
        intent.putExtra(string7, (String)var6_7);
        if (string6 == null) {
            string6 = bl ? "com.transsion.mbwidget.hot.ACTION_CLICK" : "com.transsion.mbwidget.play.ACTION_CLICK";
        }
        intent.setAction(string6);
        int n10 = (int)System.currentTimeMillis();
        object = PendingIntent.getBroadcast((Context)object, n10, intent, n8);
        Intrinsics.g(object, "getBroadcast(...)");
        return object;
    }

    static /* synthetic */ PendingIntent o(WidgetDataManager widgetDataManager, Context context, boolean bl, String string2, Integer n8, String string3, String string4, String string5, int n9, Object object) {
        int n10 = n9 & 0x10;
        String string6 = n10 != 0 ? null : string3;
        n10 = n9 & 0x20;
        String string7 = n10 != 0 ? null : string4;
        n10 = n9 & 0x40;
        String string8 = n10 != 0 ? null : string5;
        return widgetDataManager.n(context, bl, string2, n8, string6, string7, string8);
    }

    private final Subject r(int n8, HashSet hashSet) {
        Serializable serializable;
        List list2 = com.transsion.mbwidget.data.j.a.m();
        Collections.shuffle(list2);
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n8 = 0;
                    serializable = null;
                } else {
                    serializable = h;
                    serializable = this.z((List)((Object)serializable), list2, hashSet);
                }
            } else {
                serializable = g;
                serializable = this.z((List)((Object)serializable), list2, hashSet);
            }
        } else {
            serializable = h;
            serializable = this.z((List)((Object)serializable), list2, hashSet);
        }
        return serializable;
    }

    private final VideoDetailPlayDao w() {
        return (VideoDetailPlayDao)e.getValue();
    }

    private static final a x() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final Subject z(List iterator, List iterable, Set set) {
        Iterable iterable2;
        boolean bl;
        Object object;
        block4: {
            block3: {
                Object object2;
                boolean bl2;
                iterator = ((Iterable)((Object)iterator)).iterator();
                do {
                    bl = iterator.hasNext();
                    iterable2 = null;
                    if (!bl) break block3;
                    object2 = object = iterator.next();
                } while (!(bl2 = set.add(object2 = ((Subject)object).getSubjectId())));
                break block4;
            }
            bl = false;
            object = null;
        }
        object = (Subject)object;
        if (object == null) {
            boolean bl3;
            iterable = iterable;
            iterator = iterable.iterator();
            while (bl3 = iterator.hasNext()) {
                iterable = iterator.next();
                object = iterable;
                object = ((Subject)((Object)iterable)).getSubjectId();
                bl = set.add(object);
                if (!bl) continue;
                iterable2 = iterable;
                break;
            }
            object = iterable2;
            object = (Subject)((Object)iterable2);
        }
        return object;
    }

    public final Subject h(String string2) {
        Object object;
        Subject subject;
        block3: {
            boolean bl;
            subject = null;
            if (string2 == null) {
                return null;
            }
            Iterator iterator = j.iterator();
            while (bl = iterator.hasNext()) {
                object = iterator.next();
                Object object2 = object;
                object2 = ((b)object).b().getSubjectId();
                boolean bl2 = Intrinsics.c(object2, string2);
                if (!bl2) continue;
                break block3;
            }
            bl = false;
            object = null;
        }
        object = (b)object;
        if (object != null) {
            subject = ((b)object).b();
        }
        return subject;
    }

    public final VideoDetailPlayBean j() {
        VideoDetailPlayBean videoDetailPlayBean;
        Object object = (Subject)CollectionsKt.v0(g);
        if (object == null) {
            object = (Subject)CollectionsKt.u0(com.transsion.mbwidget.data.j.a.m());
        }
        Object object2 = ((Subject)object).getSubjectId();
        String string2 = "";
        Object object3 = object2 == null ? string2 : object2;
        object2 = ((Subject)object).getSubjectId();
        Object object4 = object2 == null ? string2 : object2;
        Object object5 = ((Subject)object).getTitle();
        object = ((Subject)object).getCover();
        if (object == null || (object = ((Cover)object).getUrl()) == null) {
            object = string2;
        }
        object2 = videoDetailPlayBean;
        string2 = object3;
        object3 = object4;
        object4 = object5;
        object5 = object;
        videoDetailPlayBean = new VideoDetailPlayBean(string2, (String)object3, 0, 0, 0L, (String)object4, (String)object, null, null, 0L, null, null, null, null, null, false, null, null, null, 0L, null, null, null, false, false, false, null, 134217628, null);
        return videoDetailPlayBean;
    }

    public final Object k(String object, int n8, Continuation continuation) {
        Object object2 = com.transsion.mbwidget.data.j.a.n((String)object);
        if (object2 == null) {
            object2 = BitmapUtils.a;
            Application application = Utils.a();
            Intrinsics.g(application, "getApp(...)");
            return ((BitmapUtils)object2).d(application, (String)object, n8, continuation);
        }
        object = BitmapUtils.a;
        n8 = (Integer)object2;
        return ((BitmapUtils)object).b(n8);
    }

    public final PendingIntent m(Context context, boolean bl, Integer n8) {
        Intrinsics.h(context, "context");
        return WidgetDataManager.o(this, context, bl, "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&channel=desk_widget", n8, null, "root", null, 80, null);
    }

    /*
     * Unable to fully structure code
     */
    public final Object p(Continuation var1_1) {
        var2_2 = var1_1 instanceof WidgetDataManager$getPlayHistory$1;
        if (!var2_2) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (WidgetDataManager$getPlayHistory$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new WidgetDataManager$getPlayHistory$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_3.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var3_3.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl22
        if (var5_5 == var6_6) {
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var1_1);
            var1_1 = WidgetDataManager.f;
            if (var1_1 != null && !(var8_8 = this.y())) {
                return WidgetDataManager.f;
            }
            var1_1 = this.w();
            var3_3.label = var6_6;
            var5_5 = 0;
            var9_9 = null;
            var10_10 = 50;
            if ((var1_1 = var1_1.d(0, var10_10, (Continuation)var3_3)) == var7_7) {
                return var7_7;
            }
        }
        var1_1 = (List)var1_1;
        var2_2 = false;
        var3_3 = null;
        if (var1_1 != null) {
            var1_1 = ((Iterable)var1_1).iterator();
            while ((var4_4 = (int)var1_1.hasNext()) != 0) {
                var9_9 = var7_7 = var1_1.next();
                var9_9 = (VideoDetailPlayBean)var7_7;
                var11_11 = var9_9.getTotalDuration();
                var12_12 = 1L;
                if (var11_11 != null) {
                    var14_13 = var11_11;
                    var12_12 = RangesKt.g(var14_13, var12_12);
                }
                var14_13 = var9_9.getProgress();
                var10_10 = 100;
                var16_14 = var10_10;
                var14_13 = var14_13 * var16_14 / var12_12;
                var5_5 = (int)TextUtils.isDigitsOnly((CharSequence)(var9_9 = var9_9.getId()));
                if (var5_5 == 0 || (var5_5 = (int)((cfr_temp_0 = var14_13 - (var18_15 = (long)80)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) > 0) continue;
                var3_3 = var7_7;
                break;
            }
            var3_3 = (VideoDetailPlayBean)var3_3;
        }
        WidgetDataManager.f = var3_3;
        var1_1 = lg.a.a;
        var3_3 = WidgetDataManager.f;
        var7_7 = new StringBuilder();
        var7_7.append("getPlayHistory curHistory: ");
        var7_7.append(var3_3);
        var3_3 = var7_7.toString();
        var1_1.i("DeskWidget_", (String)var3_3, (boolean)var6_6);
        return WidgetDataManager.f;
    }

    public final PendingIntent q(Context context, boolean bl, Integer n8) {
        Intrinsics.h(context, "context");
        return WidgetDataManager.o(this, context, bl, "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&channel=desk_widget", n8, "refresh_all", "refresh", null, 64, null);
    }

    public final PendingIntent s(Context context, boolean bl, Integer n8) {
        Intrinsics.h(context, "context");
        return WidgetDataManager.o(this, context, bl, "oneroom://com.community.oneroom?type=/search/activity/search_manager&type=3&channel=desk_widget", n8, null, "search", null, 80, null);
    }

    public final String t() {
        Object object = i;
        if (object == null) {
            object = Utils.a();
            int n8 = R$string.widget_search_tips;
            object = ((Context)object).getString(n8);
            String string2 = "getString(...)";
            Intrinsics.g(object, string2);
        }
        return object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object u(String var1_1, String var2_2, Continuation var3_3) {
        block16: {
            block18: {
                block19: {
                    block17: {
                        block12: {
                            block13: {
                                block14: {
                                    block15: {
                                        var4_4 = var3_3 instanceof WidgetDataManager$getShowList$1;
                                        if (!var4_4) ** GOTO lbl-1000
                                        var5_5 = var3_3;
                                        var5_5 = (WidgetDataManager$getShowList$1)var3_3;
                                        var6_6 = var5_5.label;
                                        var7_7 = -1 << -1;
                                        var8_8 = var6_6 & var7_7;
                                        if (var8_8 != 0) {
                                            var5_5.label = var6_6 -= var7_7;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var5_5 = new WidgetDataManager$getShowList$1(this, (Continuation)var3_3);
                                        }
                                        var3_3 = var5_5.result;
                                        var9_9 = IntrinsicsKt.f();
                                        var7_7 = var5_5.label;
                                        var10_10 = "DeskWidget_";
                                        var11_11 = 2;
                                        var12_12 = 1;
                                        if (var7_7 == 0) break block13;
                                        if (var7_7 == var12_12) break block14;
                                        if (var7_7 != var11_11) break block15;
                                        var1_1 = (String)var5_5.L$0;
                                        ResultKt.b(var3_3);
                                        break block16;
                                    }
                                    var1_1 = new List<Iterator<T>>("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var1_1 = (b)var5_5.L$2;
                                var2_2 = (String)var5_5.L$1;
                                var13_13 = (String)var5_5.L$0;
                                ResultKt.b(var3_3);
                                var3_3 = var1_1;
                                var1_1 = var13_13;
                                break block17;
                            }
                            ResultKt.b(var3_3);
                            var14_14 = this.y();
                            var13_13 = lg.a.a;
                            var15_15 = WidgetDataManager.g.size();
                            var16_16 = WidgetDataManager.h;
                            var17_17 = var16_16.size();
                            var18_18 = new StringBuilder();
                            var18_18.append("refreshId:");
                            var18_18.append((String)var2_2);
                            var18_18.append("\uff0chistoryId:");
                            var18_18.append((String)var1_1);
                            var19_19 = ", size:";
                            var18_18.append(var19_19);
                            var18_18.append(var15_15);
                            var18_18.append(", in:");
                            var18_18.append(var17_17);
                            var20_20 = var18_18.toString();
                            var13_13.c(var10_10, (String)var20_20, (boolean)var12_12);
                            if (var2_2 == null) break block18;
                            var3_3 = WidgetDataManager.j.iterator();
                            while ((var7_7 = (int)var3_3.hasNext()) != 0) {
                                var20_20 = var13_13 = var3_3.next();
                                var20_20 = ((b)var13_13).b().getSubjectId();
                                var15_15 = (int)Intrinsics.c(var20_20, var2_2);
                                if (var15_15 == 0) continue;
                                break block12;
                            }
                            var7_7 = 0;
                            var13_13 = null;
                        }
                        var3_3 = var13_13;
                        var3_3 = (b)var13_13;
                        if (var3_3 != null) {
                            var13_13 = CollectionsKt.e(var3_3);
                            var5_5.L$0 = var1_1;
                            var5_5.L$1 = var2_2;
                            var5_5.L$2 = var3_3;
                            var5_5.label = var12_12;
                            if ((var13_13 = this.g((List)var13_13, (Continuation)var5_5)) == var9_9) {
                                return var9_9;
                            } else {
                                ** GOTO lbl84
                            }
                        }
                        break block19;
                    }
                    var13_13 = new HashSet();
                    var13_13.add(var1_1);
                    var20_20 = WidgetDataManager.j.iterator();
                    while ((var17_17 = (int)var20_20.hasNext()) != 0) {
                        var16_16 = ((b)var20_20.next()).b().getSubjectId();
                        var13_13.add(var16_16);
                    }
                    var15_15 = var3_3.a();
                    var13_13 = this.r(var15_15, (HashSet)var13_13);
                    if (var13_13 != null) {
                        var1_1 = CollectionsKt.U0(WidgetDataManager.j);
                        var21_21 = var3_3.a();
                        var14_14 = var3_3.a();
                        var5_5 = new b((int)var14_14, (Subject)var13_13);
                        var1_1.set(var21_21, var5_5);
                        var3_3 = var1_1;
                        var3_3 = var1_1;
                        var2_2 = new CopyOnWriteArrayList(var3_3);
                        WidgetDataManager.j = var2_2;
                        return var1_1;
                    }
                }
                var3_3 = "refresh_all";
                var14_14 = Intrinsics.c(var2_2, var3_3);
            }
            if ((var21_22 = (var2_2 = WidgetDataManager.j).size()) >= (var7_7 = 3) && !var14_14) {
                return WidgetDataManager.j;
            }
            var2_2 = WidgetDataManager.j;
            var5_5.L$0 = var1_1;
            var5_5.L$1 = null;
            var5_5.L$2 = null;
            var5_5.label = var11_11;
            if ((var2_2 = this.g((List)var2_2, (Continuation)var5_5)) == var9_9) {
                return var9_9;
            }
        }
        var2_2 = new HashSet();
        var2_2.add(var1_1);
        var1_1 = new List<Iterator<T>>();
        var14_14 = false;
        var3_3 = null;
        var5_5 = this.r(0, (HashSet)var2_2);
        if (var5_5 != null) {
            var9_9 = new b(0, (Subject)var5_5);
            var1_1.add(var9_9);
            var3_3 = var5_5.getSubjectId();
            var14_14 = var2_2.add(var3_3);
            Boxing.a(var14_14);
        }
        if ((var3_3 = this.r(var12_12, (HashSet)var2_2)) != null) {
            var5_5 = new b(var12_12, (Subject)var3_3);
            var1_1.add(var5_5);
            var3_3 = var3_3.getSubjectId();
            var14_14 = var2_2.add(var3_3);
            Boxing.a(var14_14);
        }
        if ((var3_3 = this.r(var11_11, (HashSet)var2_2)) != null) {
            var5_5 = new b(var11_11, (Subject)var3_3);
            var1_1.add(var5_5);
            var3_3 = var3_3.getSubjectId();
            var14_14 = var2_2.add(var3_3);
            Boxing.a(var14_14);
        }
        WidgetDataManager.b = System.currentTimeMillis();
        var3_3 = lg.a.a;
        var5_5 = new StringBuilder();
        var5_5.append("showList:");
        var5_5.append(var2_2);
        var2_2 = var5_5.toString();
        var3_3.c(var10_10, (String)var2_2, (boolean)var12_12);
        var2_2 = new CopyOnWriteArrayList(var1_1);
        WidgetDataManager.j = var2_2;
        return var1_1;
    }

    public final PendingIntent v(Context context, boolean bl, Integer n8, String string2) {
        Intrinsics.h(context, "context");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("oneroom://com.community.oneroom?type=/movie/detail&channel=desk_widget&id=");
        stringBuilder.append(string2);
        stringBuilder.append("&ops=%7B%22trace_id%22%3A%226516b509cfdb36d11f9026a5b2981871%22%7D");
        String string3 = stringBuilder.toString();
        return WidgetDataManager.o(this, context, bl, string3, n8, string2, "subject", null, 64, null);
    }

    public final boolean y() {
        long l8 = System.currentTimeMillis();
        long l9 = b;
        long l10 = (l8 -= l9) - (l9 = c);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        l11 = l11 > 0 ? (long)1 : (long)0;
        return (boolean)l11;
    }
}

