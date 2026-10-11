/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import ak.g;
import ak.o;
import android.app.Application;
import android.net.Uri;
import android.os.Parcelable;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.h;
import com.transsion.edcation.CourseManager;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.FeedsLayoutType;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.bean.TrendingRespItemType;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.viewmodel.SubTabViewModel$a;
import com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1;
import com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1;
import com.transsion.home.viewmodel.SubTabViewModel$getTrendingList$1;
import com.transsion.home.viewmodel.n;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ol.e;
import ol.e$a;
import wj.a;
import wj.b;
import zg.c;

public final class SubTabViewModel
extends androidx.lifecycle.b {
    public static final SubTabViewModel$a h;
    public static final int i;
    private final b0 b;
    private final b0 c;
    private final Lazy d;
    private final e e;
    private int f;
    private boolean g;

    static {
        SubTabViewModel$a subTabViewModel$a;
        h = subTabViewModel$a = new SubTabViewModel$a(null);
        i = 8;
    }

    public SubTabViewModel(Application object) {
        boolean bl;
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        object = new n();
        this.d = object = LazyKt.b((Function0)object);
        this.e = object = (e)zg.c.e.a().h(e.class);
        this.f = 1;
        this.g = bl = ak.g.a.b();
    }

    public static /* synthetic */ b0 c() {
        return SubTabViewModel.x();
    }

    public static final /* synthetic */ List d(SubTabViewModel subTabViewModel, List list2) {
        return subTabViewModel.l(list2);
    }

    public static final /* synthetic */ List e(SubTabViewModel subTabViewModel, List list2) {
        return subTabViewModel.m(list2);
    }

    public static final /* synthetic */ Object f(SubTabViewModel subTabViewModel, int n8, String string2, Continuation continuation) {
        return subTabViewModel.r(n8, string2, continuation);
    }

    public static final /* synthetic */ e g(SubTabViewModel subTabViewModel) {
        return subTabViewModel.e;
    }

    public static final /* synthetic */ void h(SubTabViewModel subTabViewModel, SubOperateData subOperateData) {
        subTabViewModel.u(subOperateData);
    }

    public static final /* synthetic */ void i(SubTabViewModel subTabViewModel, int n8, SubOperateData subOperateData) {
        subTabViewModel.v(n8, subOperateData);
    }

    public static final /* synthetic */ boolean j(SubTabViewModel subTabViewModel) {
        return subTabViewModel.g;
    }

    public static final /* synthetic */ void k(SubTabViewModel subTabViewModel, int n8) {
        subTabViewModel.f = n8;
    }

    private final List l(List list2) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Iterator iterator = list2.iterator();
        while (bl = iterator.hasNext()) {
            int n8;
            Object object = (TrendingRespItem)iterator.next();
            Object object2 = ((TrendingRespItem)object).getType();
            Object object3 = TrendingRespItemType.SUBJECT;
            int n9 = object3.getValue();
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n9 || (object2 = ((TrendingRespItem)object).getSubject()) == null) continue;
            object3 = object2;
            String string2 = PostItemType.SUBJECT.getValue();
            int n10 = 0x7FFFFFFD;
            object2 = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
            object = ((TrendingRespItem)object).getSubject();
            ((OperateItem)object2).setFeedsSubject((Subject)object);
            arrayList.add(object2);
        }
        return arrayList;
    }

    private final List m(List list2) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Iterator iterator = list2.iterator();
        while (bl = iterator.hasNext()) {
            boolean bl2;
            Parcelable parcelable = (TrendingRespItem)iterator.next();
            Object object = ((TrendingRespItem)parcelable).getContent();
            UGCVideo uGCVideo = null;
            if (object != null) {
                object = ((UGCContent)object).getVideo();
            } else {
                bl2 = false;
                object = null;
            }
            if (object == null) continue;
            object = ((TrendingRespItem)parcelable).getDisplayMeta();
            if (object != null) {
                object = ((DisplayMeta)object).getLayoutType();
            } else {
                bl2 = false;
                object = null;
            }
            Object object2 = FeedsLayoutType.FULL.getValue();
            bl2 = Intrinsics.c(object, object2);
            if (bl2) {
                object2 = PostItemType.TRENDING_FEES_BIG;
                String string2 = ((PostItemType)((Object)object2)).getValue();
                if ((parcelable = ((TrendingRespItem)parcelable).getContent()) != null) {
                    uGCVideo = ((UGCContent)parcelable).getVideo();
                }
                int n8 = 2146435069;
                object2 = object;
                object = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, uGCVideo, null, null, null, null, null, null, null, null, null, null, n8, null);
                arrayList.add(object);
                continue;
            }
            object2 = PostItemType.TRENDING_FEES_GRID;
            String string3 = ((PostItemType)((Object)object2)).getValue();
            if ((parcelable = ((TrendingRespItem)parcelable).getContent()) != null) {
                uGCVideo = ((UGCContent)parcelable).getVideo();
            }
            int n9 = 2146435069;
            object = new OperateItem(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, uGCVideo, null, null, null, null, null, null, null, null, null, null, n9, null);
            arrayList.add(object);
        }
        return arrayList;
    }

    private final String o(String string2, int n8) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("_");
        stringBuilder.append(n8);
        return stringBuilder.toString();
    }

    /*
     * Unable to fully structure code
     */
    private final Object r(int var1_1, String var2_2, Continuation var3_3) {
        block12: {
            block13: {
                block14: {
                    var4_4 = this;
                    var5_5 = var1_1;
                    var6_6 = var3_3;
                    var7_7 = var3_3 instanceof SubTabViewModel$getSubOperation$1;
                    if (var7_7 != 0) {
                        var8_8 = var3_3;
                        var8_8 = (SubTabViewModel$getSubOperation$1)var3_3;
                        var9_9 = var8_8.label;
                        var10_10 = -1 << -1;
                        var11_11 = var9_9 & var10_10;
                        if (var11_11 != 0) {
                            var8_8.label = var9_9 -= var10_10;
lbl13:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                    }
                    var8_8 = new SubTabViewModel$getSubOperation$1(this, (Continuation)var6_6);
                    ** while (true)
                    var12_12 = var8_8;
                    var6_6 = var8_8.result;
                    var13_13 = IntrinsicsKt.f();
                    var7_7 = var8_8.label;
                    var14_14 = "";
                    var15_15 = "sub_operation_version_prefix";
                    var9_9 = 2;
                    var16_16 = 1;
                    if (var7_7 == 0) break block12;
                    if (var7_7 == var16_16) break block13;
                    if (var7_7 != var9_9) break block14;
                    var7_7 = var8_8.I$0;
                    var17_17 = (String)var8_8.L$0;
                    ResultKt.b(var6_6);
                    ** GOTO lbl78
                }
                var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var6_6;
            }
            var7_7 = var8_8.I$0;
            var17_17 = (String)var8_8.L$0;
            ResultKt.b(var6_6);
            ** GOTO lbl61
        }
        ResultKt.b(var6_6);
        var6_6 = rl.e.a.b();
        var8_8 = this.o(var15_15, var5_5);
        var18_18 = var6_6.getString((String)var8_8, var14_14);
        var19_19 = var4_4.g;
        if (var19_19) {
            var6_6 = var4_4.e;
            var12_12.L$0 = var18_18;
            var12_12.I$0 = var5_5;
            var12_12.label = var16_16;
            var7_7 = 0;
            var8_8 = null;
            var20_20 = 1;
            var9_9 = var1_1;
            var21_22 = var18_18;
            var22_23 = var2_2;
            if ((var6_6 = e$a.f((e)var6_6, null, var1_1, var18_18, var2_2, (Continuation)var12_12, var20_20, null)) == var13_13) {
                return var13_13;
            }
            var7_7 = var5_5;
            var17_17 = var18_18;
lbl61:
            // 2 sources

            var6_6 = (BaseDto)var6_6;
        } else {
            var6_6 = var4_4.e;
            var12_12.L$0 = var18_18;
            var12_12.I$0 = var5_5;
            var12_12.label = var9_9;
            var7_7 = 0;
            var8_8 = null;
            var9_9 = var1_1;
            var21_22 = var18_18;
            var22_23 = var12_12;
            var23_24 = 1;
            var20_21 = false;
            if ((var6_6 = e$a.d((e)var6_6, null, var1_1, var18_18, (Continuation)var12_12, var23_24, null)) == var13_13) {
                return var13_13;
            }
            var7_7 = var5_5;
            var17_17 = var18_18;
lbl78:
            // 2 sources

            var6_6 = (BaseDto)var6_6;
        }
        var21_22 = "sub_operation_prefix";
        if (var17_17 != null && (var9_9 = var17_17.length()) != 0 && (var17_17 = (SubOperateData)var6_6.getData()) != null && (var17_17 = var17_17.getItems()) != null && (var9_9 = (int)var17_17.isEmpty()) == var16_16 && (var17_17 = (SubOperateData)var6_6.getData()) != null && (var17_17 = var17_17.getVersion()) != null && (var9_9 = var17_17.length()) > 0) {
            var17_17 = rl.e.a.b();
            var8_8 = this.o((String)var21_22, var7_7);
            var8_8 = var17_17.getString((String)var8_8, var14_14);
            var17_17 = SubOperateData.class;
            var8_8 = com.blankj.utilcode.util.o.d((String)var8_8, var17_17);
            var6_6.setData(var8_8);
        } else {
            var17_17 = (SubOperateData)var6_6.getData();
            if (var17_17 != null && (var17_17 = var17_17.getItems()) != null && (var9_9 = (var17_17 = (Collection)var17_17).isEmpty() ^ var16_16) == var16_16) {
                var17_17 = new Object();
                var22_23 = var6_6.getData();
                var17_17 = var17_17.toJson(var22_23);
                var22_23 = rl.e.a;
                var12_12 = var22_23.b();
                var21_22 = this.o((String)var21_22, var7_7);
                var12_12.putString((String)var21_22, (String)var17_17);
                var17_17 = var22_23.b();
                var8_8 = this.o(var15_15, var7_7);
                var21_22 = (SubOperateData)var6_6.getData();
                if (var21_22 != null) {
                    var21_22 = var21_22.getVersion();
                } else {
                    var10_10 = 0;
                    var21_22 = null;
                }
                var17_17.putString((String)var8_8, (String)var21_22);
            }
        }
        return var6_6.getData();
    }

    private final void u(SubOperateData iterator) {
        if (iterator != null && (iterator = ((SubOperateData)((Object)iterator)).getItems()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                String string2;
                OperateItem operateItem = (OperateItem)iterator.next();
                String string3 = operateItem.getType();
                boolean bl2 = Intrinsics.c(string3, string2 = PostItemType.UGC_SUBJECT_LIST.getValue());
                if (!bl2 || !(bl2 = Intrinsics.c(string3 = operateItem.getStyleTemplate(), string2 = "UGC_VIDEO_LIST_METADATA"))) continue;
                string3 = PostItemType.UGC_VERTICAL_OPT_LIST.getValue();
                operateItem.setType(string3);
            }
        }
    }

    private final void v(int n8, SubOperateData subOperateData) {
        int n9;
        int n10;
        String string2;
        int n11;
        String string3;
        Object object;
        OperateItem operateItem;
        boolean bl;
        Object object2 = HomeTabId.Companion;
        Object object3 = n8;
        int n112 = 1;
        boolean n12 = ((HomeTabId$a)object2).h((Integer)object3, n112 != 0);
        object3 = null;
        if (n12 && !(bl = ((o)(object2 = o.a)).i())) {
            object2 = CourseManager.a;
            int n13 = 3;
            CourseManager.s((CourseManager)object2, null, null, n13, null);
            if (subOperateData != null && (object2 = subOperateData.getItems()) != null) {
                object = operateItem;
                string3 = PostItemType.MY_COURSE.getValue();
                n11 = 0x7FFFFFFD;
                string2 = null;
                object3 = operateItem;
                operateItem = null;
                n10 = 0;
                ((OperateItem)object)(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n11, null);
                object2.add(n112, object);
            }
        }
        if ((object3 = subOperateData != null ? subOperateData.getTrendingTitle() : null) != null && (n9 = object3.length()) != 0 && subOperateData != null && (object2 = subOperateData.getItems()) != null) {
            string2 = PostItemType.FEEDS_TITLE.getValue();
            object = subOperateData.getTrendingTitle();
            n10 = 0x7FFFFFFC;
            n11 = 0;
            string3 = null;
            operateItem = null;
            object3 = new OperateItem((String)object, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
            object2.add(object3);
        }
    }

    private static final b0 x() {
        b0 b02 = new b0();
        return b02;
    }

    public final void n(int n8, boolean bl, String string2) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object object = u0.a(this);
        i0 i02 = y0.b();
        SubTabViewModel$fetchOperateData$1 subTabViewModel$fetchOperateData$1 = new SubTabViewModel$fetchOperateData$1(bl, this, ref$ObjectRef, n8, string2, null);
        n0 n02 = object;
        object = subTabViewModel$fetchOperateData$1;
        int n9 = 2;
        kotlinx.coroutines.i.d(n02, i02, null, subTabViewModel$fetchOperateData$1, n9, null);
    }

    public final b0 p() {
        return this.b;
    }

    public final b0 q() {
        return this.c;
    }

    public final b0 s() {
        return (b0)this.d.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public final void t(int n8, String string2, boolean bl) {
        SubTabViewModel$getTrendingList$1 subTabViewModel$getTrendingList$1;
        void var3_9;
        int n9;
        if (bl) {
            int n10;
            this.f = n10 = 1;
        }
        TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
        int n11 = this.f;
        this.f = n9 = n11 + 1;
        Object object = String.valueOf(n11);
        trendingRequestEntity.setPage((String)object);
        boolean bl2 = this.g;
        if (bl2) {
            int n12 = 14;
        } else {
            int n13 = 12;
        }
        trendingRequestEntity.setPerPage((int)var3_9);
        object = yg.b.a.h();
        trendingRequestEntity.setSessionId((String)object);
        object = com.transsion.baselib.report.h.a.c();
        if (object == null || (object = ((Uri)object).toString()) == null) {
            object = "";
        }
        trendingRequestEntity.setDeepLink((String)object);
        Object object2 = wj.b.a.e();
        object = new a((Queue)object2);
        trendingRequestEntity.setLatest_events((Queue)object);
        object = o.a;
        n9 = ((o)object).i() ? 1 : 0;
        if (n9 != 0) {
            object = ((o)object).e();
            trendingRequestEntity.setGrade((String)object);
        }
        object = u0.a(this);
        i0 i02 = y0.b();
        object2 = subTabViewModel$getTrendingList$1;
        subTabViewModel$getTrendingList$1 = new SubTabViewModel$getTrendingList$1(trendingRequestEntity, this, string2, n8, null);
        int n14 = 2;
        kotlinx.coroutines.i.d((n0)object, i02, null, subTabViewModel$getTrendingList$1, n14, null);
    }

    public final void w(boolean bl) {
        this.g = bl;
    }
}

