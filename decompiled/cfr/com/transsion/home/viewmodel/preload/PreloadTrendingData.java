/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import android.content.Context;
import androidx.lifecycle.b0;
import aq.h;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.HotSubjectEntity;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.enum.BottomTabType;
import com.transsion.home.enum.HomeTabType;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$b;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$getAppTab$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$getHotSearch$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$loadOperatingDataFromNet$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadOperating$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadSkuDataCache$1;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadVideoCache$1;
import com.transsion.home.viewmodel.preload.a;
import com.transsion.home.viewmodel.preload.b;
import com.transsion.home.viewmodel.preload.c;
import com.transsion.home.viewmodel.preload.d;
import com.transsion.home.viewmodel.preload.e;
import com.transsion.home.viewmodel.preload.f;
import com.transsion.home.viewmodel.preload.g;
import com.transsion.memberapi.IMemberApi;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.i;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j0$a;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ol.e$a;

public final class PreloadTrendingData {
    public static final PreloadTrendingData$a n;
    public static final int o;
    private static final Lazy p;
    private int a = 1;
    private volatile boolean b;
    private volatile boolean c;
    private final ol.e d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private AppTab k;
    private List l;
    private final j0 m;

    static {
        Object object;
        n = object = new PreloadTrendingData$a(null);
        o = 8;
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        a a9 = new a();
        p = LazyKt.a((LazyThreadSafetyMode)((Object)object), a9);
    }

    public PreloadTrendingData() {
        Object object = (ol.e)zg.c.e.a().h(ol.e.class);
        this.d = object;
        object = new b();
        this.e = object = LazyKt.b((Function0)object);
        object = new c();
        this.f = object = LazyKt.b((Function0)object);
        object = new d();
        this.g = object = LazyKt.b((Function0)object);
        object = new e();
        this.h = object = LazyKt.b((Function0)object);
        object = new f();
        this.i = object = LazyKt.b((Function0)object);
        object = new g();
        this.j = object = LazyKt.b((Function0)object);
        object = j0.k1;
        PreloadTrendingData$b preloadTrendingData$b = new PreloadTrendingData$b((j0$a)object);
        this.m = preloadTrendingData$b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final AppTab B() {
        Throwable throwable2;
        String string2;
        block5: {
            Object object;
            int n8;
            Object object2;
            block4: {
                string2 = "app_tab";
                try {
                    object2 = this.Y(string2);
                    if (object2 != null && (n8 = object2.length()) != 0) break block4;
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                object2 = this.E();
                object = Utils.a();
                String string3 = "getApp(...)";
                Intrinsics.g(object, string3);
                object2 = ((PreloadTrendingBuiltInHelper)object2).d((Context)object);
                if (object2 == null) {
                    object2 = "";
                }
            }
            if ((n8 = object2.length()) <= 0) return null;
            object = AppTab.class;
            object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object);
            return (AppTab)object2;
        }
        Object object = lg.a.a;
        String string4 = throwable2.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getAppTabCache error: ");
        stringBuilder.append(string4);
        string4 = stringBuilder.toString();
        boolean bl = true;
        String string5 = "PreloadTrending";
        ((a$a)object).i(string5, string4, bl);
        object = com.transsion.baselib.report.launch.b.a.b();
        ((MMKV)object).M(string2);
        throwable2.printStackTrace();
        return null;
    }

    private final PreloadTrendingBuiltInHelper E() {
        return (PreloadTrendingBuiltInHelper)this.e.getValue();
    }

    private final HotSubjectEntity I() {
        Object object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "hot_search_words";
        if ((object = ((MMKV)object).getString(string2, null)) != null) {
            return (HotSubjectEntity)com.blankj.utilcode.util.o.d((String)object, HotSubjectEntity.class);
        }
        return null;
    }

    private static final b0 N() {
        b0 b02 = new b0();
        return b02;
    }

    private final void O(AppTab object) {
        boolean bl;
        Object object2;
        Object object3;
        Object object4;
        boolean bl2;
        Object object5;
        Object object6 = null;
        if (object != null && (object5 = ((AppTab)object).getBottomTabs()) != null) {
            block17: {
                object5 = ((Iterable)object5).iterator();
                while (bl2 = object5.hasNext()) {
                    object3 = object4 = (Object)object5.next();
                    object3 = ((BottomTabItem)object4).getBtTabCode();
                    bl = Intrinsics.c(object3, object2 = "COMMUNITY");
                    if (!bl) continue;
                    break block17;
                }
                bl2 = false;
                object4 = null;
            }
            object4 = (BottomTabItem)object4;
        } else {
            bl2 = false;
            object4 = null;
        }
        boolean bl3 = true;
        if (object4 != null) {
            object3 = lg.a.a;
            int n8 = 4;
            object2 = "PreloadTrending";
            String string2 = "has bottom room tab";
            boolean bl4 = false;
            a$a.f((a$a)object3, (String)object2, string2, false, n8, null);
            object = aq.h.a;
            ((h)object).l(bl3);
        } else {
            if (object != null && (object = ((AppTab)object).getBottomTabs()) != null) {
                block18: {
                    object = ((Iterable)object).iterator();
                    while (bl2 = object.hasNext()) {
                        object3 = object4 = object.next();
                        object3 = ((BottomTabItem)object4).getBtTabCode();
                        bl = Intrinsics.c(object3, object2 = "HOME");
                        if (!bl) continue;
                        break block18;
                    }
                    bl2 = false;
                    object4 = null;
                }
                object4 = (BottomTabItem)object4;
            } else {
                bl2 = false;
                object4 = null;
            }
            object = null;
            if (object4 == null) {
                object3 = lg.a.a;
                int n9 = 4;
                object2 = "PreloadTrending";
                String string3 = "has no room tab";
                boolean bl5 = false;
                a$a.f(object3, (String)object2, string3, false, n9, null);
                object6 = aq.h.a;
                ((h)object6).l(false);
            } else {
                String string4;
                if ((object4 = ((BottomTabItem)object4).getSubTabs()) != null) {
                    object4 = ((Iterable)object4).iterator();
                    while (bl = object4.hasNext()) {
                        boolean bl6;
                        object2 = object3 = object4.next();
                        object2 = (HomeTabItem)object3;
                        if (object2 != null) {
                            object2 = ((HomeTabItem)object2).getTabCode();
                        } else {
                            bl6 = false;
                            object2 = null;
                        }
                        if (!(bl6 = Intrinsics.c(object2, string4 = "Community"))) continue;
                        object6 = object3;
                        break;
                    }
                    object6 = (HomeTabItem)object6;
                }
                object4 = lg.a.a;
                if (object6 != null) {
                    bl = bl3;
                } else {
                    bl = false;
                    object3 = null;
                }
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("has top room tab:");
                ((StringBuilder)object2).append(bl);
                object2 = ((StringBuilder)object2).toString();
                int n10 = 4;
                boolean bl7 = false;
                object3 = "PreloadTrending";
                string4 = null;
                a$a.f((a$a)object4, (String)object3, (String)object2, false, n10, null);
                object4 = aq.h.a;
                if (object6 == null) {
                    bl3 = false;
                    object5 = null;
                }
                ((h)object4).l(bl3);
            }
        }
    }

    private static final PreloadTrendingData P() {
        PreloadTrendingData preloadTrendingData = new PreloadTrendingData();
        return preloadTrendingData;
    }

    private static final b0 R() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 S() {
        b0 b02 = new b0();
        return b02;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object T(String var1_1, Continuation var2_4) {
        block13: {
            block14: {
                var3_5 = var2_4 instanceof PreloadTrendingData$preloadMainOperation$1;
                if (!var3_5) ** GOTO lbl-1000
                var4_6 = var2_4;
                var4_6 = (PreloadTrendingData$preloadMainOperation$1)var2_4;
                var5_7 = var4_6.label;
                var6_8 = -1 << -1;
                var7_9 = var5_7 & var6_8;
                if (var7_9 != 0) {
                    var4_6.label = var5_7 -= var6_8;
                } else lbl-1000:
                // 2 sources

                {
                    var4_6 = new PreloadTrendingData$preloadMainOperation$1(this, (Continuation)var2_4);
                }
                var8_10 = var4_6;
                var2_4 = var4_6.result;
                var4_6 = IntrinsicsKt.f();
                var5_7 = var8_10.label;
                var9_11 = "PreloadTrending";
                var10_12 = 1;
                if (var5_7 == 0) break block14;
                if (var5_7 != var10_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var1_1 = (String)var8_10.L$0;
                try {
                    ResultKt.b(var2_4);
                    ** GOTO lbl-1000
                }
                catch (Exception var1_2) {
                    break block13;
                }
            }
            ResultKt.b(var2_4);
            {
                var11_13 = this.d;
                var7_9 = this.a;
                var8_10.L$0 = var1_1;
                var8_10.label = var10_12;
                var6_8 = 0;
                var12_14 = null;
                var13_15 = 5;
                var2_4 = e$a.b((ol.e)var11_13, null, var7_9, 0, (String)var1_1, var8_10, var13_15, null);
                if (var2_4 != var4_6) ** GOTO lbl-1000
                return var4_6;
            }
lbl-1000:
            // 2 sources

            {
                var2_4 = (BaseDto)var2_4;
                var4_6 = lg.a.a;
                var11_13 = var2_4.getData();
                var11_13 = (MainOperateData)var11_13;
                if (var11_13 != null && (var11_13 = var11_13.getItems()) != null) {
                    var5_7 = var11_13.size();
                    var11_13 = Boxing.d(var5_7);
                } else {
                    var5_7 = 0;
                    var11_13 = null;
                }
                var12_14 = new StringBuilder();
                var14_16 = "get operating data from net size = ";
                var12_14.append(var14_16);
                var12_14.append(var11_13);
                var11_13 = var12_14.toString();
                var4_6.c(var9_11, (String)var11_13, (boolean)var10_12);
                var4_6 = var2_4.getCode();
                var11_13 = "0";
                var3_5 = Intrinsics.c(var4_6, var11_13);
                if (var3_5 && (var4_6 = var2_4.getData()) != null) {
                    var2_4 = var2_4.getData();
                    if ((var2_4 = (MainOperateData)var2_4) != null) {
                        var4_6 = "from_net";
                        var2_4.setSourceFrom((String)var4_6);
                        var4_6 = this.K();
                        var4_6.n(var2_4);
                        var4_6 = var2_4.getVersion();
                        if (var4_6 != null && (var15_17 = (int)Intrinsics.c(var4_6 = var2_4.getVersion(), var1_1)) == 0) {
                            var1_1 = var2_4.getItems();
                            if ((var1_1 = (Collection)var1_1) != null && (var15_17 = (int)var1_1.isEmpty()) == 0) {
                                this.Z((MainOperateData)var2_4);
                            }
                        }
                    }
                    var15_17 = this.a;
                    this.a = var16_18 = var15_17 + 1;
                    Boxing.d(var15_17);
                    return Unit.a;
                }
                var1_1 = this.K();
                var1_1.n(null);
                return Unit.a;
            }
        }
        var2_4 = lg.a.a;
        var4_6 = var1_2.getMessage();
        var1_3 = var1_2.getCause();
        var11_13 = new StringBuilder();
        var12_14 = "get Operating List msg=";
        var11_13.append((String)var12_14);
        var11_13.append((String)var4_6);
        var4_6 = " cause=";
        var11_13.append((String)var4_6);
        var11_13.append(var1_3);
        var1_3 = var11_13.toString();
        var2_4.i(var9_11, (String)var1_3, (boolean)var10_12);
        var1_3 = this.K();
        var1_3.n(null);
        return Unit.a;
    }

    private final void V(Context context) {
        n0 n02 = o0.a(y0.b());
        PreloadTrendingData$preloadSkuDataCache$1 preloadTrendingData$preloadSkuDataCache$1 = new PreloadTrendingData$preloadSkuDataCache$1(context, null);
        kotlinx.coroutines.i.d(n02, null, null, preloadTrendingData$preloadSkuDataCache$1, 3, null);
    }

    private final void W(Context context) {
        n0 n02 = o0.a(y0.b());
        PreloadTrendingData$preloadVideoCache$1 preloadTrendingData$preloadVideoCache$1 = new PreloadTrendingData$preloadVideoCache$1(this, context, null);
        kotlinx.coroutines.i.d(n02, null, null, preloadTrendingData$preloadVideoCache$1, 3, null);
    }

    private final String Y(String string2) {
        Object object;
        block10: {
            Object object2;
            object = null;
            boolean bl = true;
            Object object3 = com.transsion.baselib.report.launch.b.a;
            object3 = ((com.transsion.baselib.report.launch.b)object3).b();
            object3 = ((MMKV)object3).e(string2);
            if (object3 == null) break block10;
            boolean bl2 = ((Object)object3).length;
            if (!bl2) {
                bl2 = bl;
            } else {
                bl2 = false;
                object2 = null;
            }
            if (bl2) break block10;
            Comparable<StringBuilder> comparable = Charsets.b;
            try {
                object = object2 = new String((byte[])object3, (Charset)comparable);
            }
            catch (Throwable throwable) {
                object2 = lg.a.a;
                String string3 = throwable.getMessage();
                comparable = new Comparable<StringBuilder>();
                String string4 = "safeGetMmkvString failed for key: ";
                ((StringBuilder)comparable).append(string4);
                ((StringBuilder)comparable).append(string2);
                ((StringBuilder)comparable).append(", ");
                ((StringBuilder)comparable).append(string3);
                string2 = ((StringBuilder)comparable).toString();
                string3 = "PreloadTrending";
                ((a$a)object2).i(string3, string2, bl);
            }
        }
        return object;
    }

    private final void Z(MainOperateData object) {
        Object object2 = ((MainOperateData)object).getItems();
        if (object2 != null) {
            object2 = (Collection)object2;
            boolean bl = object2.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                object2 = new Gson();
                object = ((Gson)object2).toJson(object);
                object2 = com.transsion.baselib.report.launch.b.a.b();
                String string2 = "main_operating_data";
                ((MMKV)object2).putString(string2, (String)object);
            }
        }
    }

    public static /* synthetic */ PreloadTrendingBuiltInHelper a() {
        return PreloadTrendingData.w();
    }

    private final void a0(AppTab object) {
        boolean bl;
        Object object2;
        if (object != null) {
            object2 = ((AppTab)object).getBottomTabs();
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (Collection)object2;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = com.blankj.utilcode.util.o.j(object);
            object2 = com.transsion.baselib.report.launch.b.a.b();
            String string2 = "app_tab";
            ((MMKV)object2).putString(string2, (String)object);
        }
    }

    public static /* synthetic */ PreloadTrendingData b() {
        return PreloadTrendingData.P();
    }

    public static /* synthetic */ b0 c() {
        return PreloadTrendingData.S();
    }

    public static /* synthetic */ b0 d() {
        return PreloadTrendingData.N();
    }

    public static /* synthetic */ b0 e() {
        return PreloadTrendingData.u();
    }

    public static /* synthetic */ b0 f() {
        return PreloadTrendingData.v();
    }

    public static /* synthetic */ b0 g() {
        return PreloadTrendingData.R();
    }

    public static final /* synthetic */ List h(PreloadTrendingData preloadTrendingData, AppTab appTab) {
        return preloadTrendingData.x(appTab);
    }

    public static final /* synthetic */ List i(PreloadTrendingData preloadTrendingData, List list2) {
        return preloadTrendingData.y(list2);
    }

    public static final /* synthetic */ AppTab j(PreloadTrendingData preloadTrendingData) {
        return preloadTrendingData.B();
    }

    public static final /* synthetic */ PreloadTrendingBuiltInHelper k(PreloadTrendingData preloadTrendingData) {
        return preloadTrendingData.E();
    }

    public static final /* synthetic */ HotSubjectEntity l(PreloadTrendingData preloadTrendingData) {
        return preloadTrendingData.I();
    }

    public static final /* synthetic */ Lazy m() {
        return p;
    }

    public static final /* synthetic */ ol.e n(PreloadTrendingData preloadTrendingData) {
        return preloadTrendingData.d;
    }

    public static final /* synthetic */ void o(PreloadTrendingData preloadTrendingData, AppTab appTab) {
        preloadTrendingData.O(appTab);
    }

    public static final /* synthetic */ Object p(PreloadTrendingData preloadTrendingData, String string2, Continuation continuation) {
        return preloadTrendingData.T(string2, continuation);
    }

    public static final /* synthetic */ void q(PreloadTrendingData preloadTrendingData, AppTab appTab) {
        preloadTrendingData.a0(appTab);
    }

    public static final /* synthetic */ void r(PreloadTrendingData preloadTrendingData, boolean bl) {
        preloadTrendingData.c = bl;
    }

    public static final /* synthetic */ void s(PreloadTrendingData preloadTrendingData, AppTab appTab) {
        preloadTrendingData.k = appTab;
    }

    public static final /* synthetic */ void t(PreloadTrendingData preloadTrendingData, boolean bl) {
        preloadTrendingData.b = bl;
    }

    private static final b0 u() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 v() {
        b0 b02 = new b0();
        return b02;
    }

    private static final PreloadTrendingBuiltInHelper w() {
        PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper = new PreloadTrendingBuiltInHelper();
        return preloadTrendingBuiltInHelper;
    }

    private final List x(AppTab object) {
        String string2;
        String string3;
        boolean bl;
        Object object2;
        int n8;
        ArrayList arrayList = new ArrayList();
        Object object3 = BottomTabType.values();
        int n9 = ((BottomTabType[])object3).length;
        a$a a$a = null;
        for (n8 = 0; n8 < n9; ++n8) {
            object2 = CollectionsKt.e(object3[n8].getValue());
            CollectionsKt.B(arrayList, (Iterable)object2);
        }
        Object object4 = new Object[0];
        object3 = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object4);
        if (object3 != null) {
            bl = object3.B();
        } else {
            bl = false;
            object3 = null;
        }
        if (!bl) {
            a$a = lg.a.a;
            int n10 = 4;
            object2 = "co_mem";
            string3 = "MainActivity --> getTabEntities() --> \u5f53\u524d\u6ca1\u6709\u5f00\u542f\u4f1a\u5458\u529f\u80fd --> \u4e0d\u5c55\u793a\u4f1a\u5458Tab";
            string2 = null;
            a$a.f(a$a, (String)object2, string3, false, n10, null);
        }
        if (object != null && (object = ((AppTab)object).getBottomTabs()) != null) {
            object = (Iterable)object;
            object4 = new ArrayList();
            object = object.iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                boolean bl2;
                a$a = object.next();
                object2 = a$a;
                object2 = (BottomTabItem)((Object)a$a);
                string3 = ((BottomTabItem)object2).getBtTabType();
                boolean bl3 = Intrinsics.c(string3, string2 = BottomTabType.PREMIUM.getValue());
                if (bl3) {
                    bl2 = CollectionsKt.b0(arrayList, object2 = ((BottomTabItem)object2).getBtTabType());
                    if (bl2 && bl) {
                        bl2 = true;
                    } else {
                        bl2 = false;
                        object2 = null;
                    }
                } else {
                    object2 = ((BottomTabItem)object2).getBtTabType();
                    bl2 = CollectionsKt.b0(arrayList, object2);
                }
                if (!bl2) continue;
                object4.add(a$a);
            }
            object = CollectionsKt.U0((Collection)object4);
        } else {
            object = null;
        }
        return object;
    }

    private final List y(List object) {
        int n8;
        ArrayList arrayList = new ArrayList();
        Object object2 = HomeTabType.values();
        int n9 = ((HomeTabType[])object2).length;
        Object object3 = null;
        for (n8 = 0; n8 < n9; ++n8) {
            Iterable iterable = CollectionsKt.e(object2[n8].getValue());
            CollectionsKt.B(arrayList, iterable);
        }
        if (object != null) {
            object = (Iterable)object;
            object2 = new ArrayList();
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                Object e9 = object.next();
                object3 = e9;
                object3 = (HomeTabItem)e9;
                if (object3 == null || (n8 = (int)(CollectionsKt.b0(arrayList, object3 = ((HomeTabItem)object3).getType()) ? 1 : 0)) == 0) continue;
                object2.add(e9);
            }
            object = CollectionsKt.U0((Collection)object2);
        } else {
            object = null;
        }
        return object;
    }

    public final AppTab A(Context object) {
        block6: {
            Class<AppTab> clazz = "context";
            Intrinsics.h(object, (String)((Object)clazz));
            clazz = this.E();
            object = ((PreloadTrendingBuiltInHelper)((Object)clazz)).d((Context)object);
            if (object == null) break block6;
            int n8 = object.length();
            if (n8 == 0) break block6;
            clazz = AppTab.class;
            object = com.blankj.utilcode.util.o.d((String)object, clazz);
            try {
                return (AppTab)object;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    public final b0 C() {
        return (b0)this.i.getValue();
    }

    public final b0 D() {
        return (b0)this.h.getValue();
    }

    public final AppTab F() {
        return this.k;
    }

    public final void G() {
        n0 n02 = o0.a(y0.b());
        PreloadTrendingData$getHotSearch$1 preloadTrendingData$getHotSearch$1 = new PreloadTrendingData$getHotSearch$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, preloadTrendingData$getHotSearch$1, 3, null);
    }

    public final b0 H() {
        return (b0)this.j.getValue();
    }

    public final b0 J() {
        return (b0)this.g.getValue();
    }

    public final b0 K() {
        return (b0)this.f.getValue();
    }

    public final List L() {
        List list2 = this.l;
        this.l = null;
        return list2;
    }

    public final boolean M() {
        return this.c;
    }

    public final boolean Q(String string2) {
        String string3 = "version";
        Intrinsics.h(string2, string3);
        boolean bl = this.b;
        if (bl) {
            return false;
        }
        this.b = bl = true;
        n0 n02 = o0.a(y0.b());
        j0 j02 = this.m;
        PreloadTrendingData$loadOperatingDataFromNet$1 preloadTrendingData$loadOperatingDataFromNet$1 = new PreloadTrendingData$loadOperatingDataFromNet$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, j02, null, preloadTrendingData$loadOperatingDataFromNet$1, 2, null);
        return bl;
    }

    public final void U(Context context) {
        Intrinsics.h(context, "context");
        lg.a.a.c("PreloadTrending", "preloadOperatingCache() called", true);
        n0 n02 = o0.a(y0.b());
        PreloadTrendingData$preloadOperating$1 preloadTrendingData$preloadOperating$1 = new PreloadTrendingData$preloadOperating$1(this, context, null);
        kotlinx.coroutines.i.d(n02, null, null, preloadTrendingData$preloadOperating$1, 3, null);
        this.W(context);
        this.V(context);
    }

    public final boolean X(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "operationVersion");
        Object object = this.J().f();
        if (object == null) {
            this.U(context);
            return true;
        }
        return this.Q(string2);
    }

    public final void b0(List list2) {
        Intrinsics.h(list2, "list");
        this.l = list2;
    }

    public final void z() {
        boolean bl;
        this.c = bl = true;
        lg.a.a.c("PreloadTrending", "getAppTab() called", bl);
        n0 n02 = o0.a(y0.b());
        PreloadTrendingData$getAppTab$1 preloadTrendingData$getAppTab$1 = new PreloadTrendingData$getAppTab$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, preloadTrendingData$getAppTab$1, 3, null);
    }
}

