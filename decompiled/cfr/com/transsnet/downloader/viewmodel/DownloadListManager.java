/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadListManager$b;
import com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$getDownloadedList$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$getList$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$getShortTVList$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$handleDownloaded$$inlined$sortByDescending$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1;
import com.transsnet.downloader.viewmodel.c;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.io.File;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import qy.a;
import sg.d;

public final class DownloadListManager {
    public static final DownloadListManager$a m;
    private static final Lazy n;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private b0 g;
    private b0 h;
    private ConcurrentHashMap i;
    private b0 j;
    private boolean k;
    private Map l;

    static {
        Object object;
        m = object = new DownloadListManager$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        c c9 = new c();
        n = LazyKt.a((LazyThreadSafetyMode)((Object)object), c9);
    }

    public DownloadListManager() {
        AbstractMap abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.a = abstractMap;
        abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.b = abstractMap;
        abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.c = abstractMap;
        abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.d = abstractMap;
        abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.e = abstractMap;
        abstractMap = new AbstractMap();
        abstractMap = LazyKt.b((Function0)((Object)abstractMap));
        this.f = abstractMap;
        this.i = abstractMap = new AbstractMap();
        this.k = true;
        this.l = abstractMap;
    }

    public static /* synthetic */ void I(DownloadListManager downloadListManager, boolean bl, boolean bl2, BiddingNativeManager biddingNativeManager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = true;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = false;
        }
        if ((n8 &= 4) != 0) {
            biddingNativeManager = null;
        }
        downloadListManager.H(bl, bl2, biddingNativeManager);
    }

    private final a L() {
        return (a)this.a.getValue();
    }

    public static /* synthetic */ void N(DownloadListManager downloadListManager, String string2, int n8, int n9, String string3, int n10, int n11, Object object) {
        int n12 = n11 & 2;
        if (n12 != 0) {
            n8 = 1;
        }
        int n13 = n8;
        n8 = n11 & 4;
        if (n8 != 0) {
            n9 = 20;
        }
        int n14 = n9;
        n8 = n11 & 8;
        if (n8 != 0) {
            string3 = "";
        }
        String string4 = string3;
        n8 = n11 & 0x10;
        if (n8 != 0) {
            MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
            String string5 = "download_last_resolution";
            string3 = null;
            n10 = mMKV.getInt(string5, 0);
        }
        downloadListManager.M(string2, n13, n14, string4, n10);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final List R(List object) {
        int n8;
        Object object2;
        Object object3;
        int n9;
        int n10 = 0;
        Object object4 = null;
        int n11 = 1;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object5 = new LinkedHashMap();
        Object object6 = object;
        object6 = ((Iterable)object).iterator();
        while ((n9 = object6.hasNext()) != 0) {
            object3 = (DownloadBean)object6.next();
            object2 = ((DownloadBean)object3).getSubjectId();
            n8 = object5.containsKey(object2);
            if (n8 != 0) {
                String string2;
                n8 = ((DownloadBean)object3).isVideo();
                if (n8 != 0 && (n8 = Intrinsics.c(object2 = ((DownloadBean)object3).getResourceId(), string2 = ((DownloadBean)object3).getUrl())) != 0) {
                    arrayList.add(object3);
                    continue;
                }
                object2 = ((DownloadBean)object3).getSubjectId();
                if ((object2 = (List)object5.get(object2)) == null) continue;
                object2.add(object3);
                continue;
            }
            object2 = ((DownloadBean)object3).getSubjectId();
            if (object2 != null) {
                object2 = ((DownloadBean)object3).getSubjectId();
                Intrinsics.e(object2);
                Object[] objectArray = new DownloadBean[n11];
                objectArray[0] = object3;
                object3 = CollectionsKt.q(objectArray);
                object5.put(object2, object3);
                continue;
            }
            arrayList.add(object3);
        }
        object5 = object5.entrySet().iterator();
        while (true) {
            block15: {
                boolean bl;
                int n12;
                Object object7;
                boolean bl2;
                int n13;
                long l8;
                long l9;
                long l10;
                int n14;
                Object object8;
                long l11;
                block14: {
                    block11: {
                        block13: {
                            String string3;
                            block12: {
                                boolean bl3;
                                if (!(bl3 = object5.hasNext())) break block11;
                                object6 = (Map.Entry)object5.next();
                                object3 = (List)object6.getValue();
                                n9 = object3.size();
                                if (n9 != n11) break block12;
                                object6 = ((List)object6.getValue()).get(0);
                                arrayList.add(object6);
                                break block13;
                            }
                            object3 = (List)object6.getValue();
                            n9 = object3.size();
                            if (n9 <= n11) break block13;
                            object3 = (DownloadBean)((List)object6.getValue()).get(0);
                            object2 = string3;
                            String string4 = ((DownloadBean)object3).getCover();
                            l11 = 0L;
                            Long l12 = l11;
                            Long l13 = ((DownloadBean)object3).getUpdateTimeStamp();
                            long l14 = ((DownloadBean)object3).getCreateAt();
                            char c9 = (char)-1;
                            object8 = null;
                            long l15 = 0L;
                            long l16 = 0L;
                            long l17 = 0L;
                            long l18 = 0L;
                            long l19 = 0L;
                            long l20 = 0L;
                            int n15 = -33312;
                            int n16 = -1;
                            String string5 = "series";
                            String string6 = "series";
                            String string7 = "";
                            object4 = string3;
                            string3 = string7;
                            ((DownloadBean)object2)(string5, string6, string7, string4, l12, null, null, null, null, l13, l15, 0, 0, 0, l16, l14, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l17, 0, 0, null, null, l18, null, null, l19, 0, l20, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n15, n16, c9, null);
                            n8 = 10;
                            ((DownloadBean)object2).setStatus(n8);
                            object2 = (List)object6.getValue();
                            n14 = object2.size();
                            if (n14 > n11) {
                                DownloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1 downloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1 = new DownloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1();
                                CollectionsKt.A((List)object2, downloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1);
                            }
                            object2 = ((DownloadBean)object4).getSeriesList();
                            Collection collection = (Collection)object6.getValue();
                            object2.addAll(collection);
                            object2 = ((List)object6.getValue()).iterator();
                            object8 = object3;
                            l10 = l11;
                            l9 = l11;
                            l8 = l11;
                            n14 = 0;
                            Object var12_20 = null;
                            n13 = 0;
                            string6 = null;
                            bl2 = false;
                            l13 = null;
                            break block14;
                        }
                        object7 = this;
                        object = object5;
                        break block15;
                    }
                    object7 = this;
                    n10 = arrayList.size();
                    if (n10 > (n12 = 1)) {
                        object4 = new DownloadListManager$handleDownloaded$$inlined$sortByDescending$1();
                        CollectionsKt.A(arrayList, (Comparator)object4);
                    }
                    return arrayList;
                }
                while (bl = object2.hasNext()) {
                    DownloadBean downloadBean = (DownloadBean)object2.next();
                    n11 = downloadBean.getStatus();
                    object = object5;
                    n12 = 14;
                    if (n11 == n12) {
                        n11 = 1;
                        n13 = 1;
                        continue;
                    }
                    n11 = downloadBean.isTransferFailed() ? 1 : 0;
                    if (n11 != 0) {
                        n14 = 1;
                    }
                    if (!bl2 && (n11 = (int)(downloadBean.isTransferFailed() ? 1 : 0)) == 0 && (n11 = (int)(downloadBean.isFileExist() ? 1 : 0)) != 0) {
                        object8 = downloadBean;
                        bl2 = true;
                    }
                    long l21 = (object7 = downloadBean.getSize()) != null ? (Long)object7 : l11;
                    l10 += l21;
                    object7 = downloadBean.getDuration();
                    l21 = object7 != null ? (Long)object7 : l11;
                    l9 += l21;
                    l21 = downloadBean.getReadProgress();
                    l8 += l21;
                    object5 = object;
                    n11 = 1;
                }
                object = object5;
                ((DownloadBean)object4).setTransferFailed(n14 != 0);
                object7 = ((DownloadBean)object3).getThumbnail();
                ((DownloadBean)object4).setThumbnail((String)object7);
                n11 = ((List)object6.getValue()).size() - n13;
                ((DownloadBean)object4).setCount(n11);
                object7 = l10;
                ((DownloadBean)object4).setSize((Long)object7);
                object7 = l9;
                ((DownloadBean)object4).setDuration((Long)object7);
                object7 = ((DownloadBean)object3).getOps();
                ((DownloadBean)object4).setOps((String)object7);
                n11 = ((DownloadBean)object3).getTotalEpisode();
                ((DownloadBean)object4).setTotalEpisode(n11);
                object7 = ((DownloadBean)object3).getSubjectId();
                ((DownloadBean)object4).setSubjectId((String)object7);
                object7 = ((DownloadBean)object3).getSubjectName();
                ((DownloadBean)object4).setSubjectName((String)object7);
                ((DownloadBean)object4).setReadProgress(l8);
                object7 = ((DownloadBean)object8).getRootPath();
                ((DownloadBean)object4).setRootPath((String)object7);
                n11 = ((DownloadBean)object8).getRootPathType();
                ((DownloadBean)object4).setRootPathType(n11);
                n11 = ((DownloadBean)object3).getType();
                ((DownloadBean)object4).setType(n11);
                n11 = ((DownloadBean)object3).getSubjectType();
                ((DownloadBean)object4).setSubjectType(n11);
                object7 = this;
                this.c0((DownloadBean)object4);
                arrayList.add(object4);
            }
            object5 = object;
            n10 = 0;
            object4 = null;
            n11 = 1;
        }
    }

    private final void S(List list2) {
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap == null) {
            this.l = linkedHashMap = new LinkedHashMap();
        }
        this.l.clear();
        linkedHashMap = list2;
        linkedHashMap = list2;
        int n8 = linkedHashMap.size();
        for (int i8 = 0; i8 < n8; ++i8) {
            int n9;
            String string2 = ((DownloadBean)list2.get(i8)).getResourceId();
            if (string2 == null || (n9 = string2.length()) <= 0) continue;
            Integer n10 = i8;
            Map map2 = this.l;
            map2.put(string2, n10);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void T(List list2, BiddingNativeManager biddingNativeManager) {
        Object object;
        block8: {
            Throwable throwable2;
            block7: {
                Long l8;
                String string2;
                String string3;
                String string4;
                String string5;
                Object object2;
                object = list2;
                if (biddingNativeManager == null) {
                    return;
                }
                try {
                    object2 = Result.Companion;
                    string5 = "ad";
                    string4 = "ad";
                    string3 = "ad";
                    string2 = "";
                    long l9 = 0L;
                    l8 = l9;
                }
                catch (Throwable throwable2) {
                    break block7;
                }
                char c9 = (char)-1;
                long l10 = 0L;
                long l11 = 0L;
                long l12 = 0L;
                long l13 = 0L;
                long l14 = 0L;
                long l15 = 0L;
                long l16 = 0L;
                int n8 = -32;
                int n9 = -1;
                object2 = new DownloadBean(string5, string4, string3, string2, l8, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n8, n9, c9, null);
                int n10 = 13;
                ((DownloadBean)object2).setStatus(n10);
                ((DownloadBean)object2).setWrapNativeManager(biddingNativeManager);
                int n11 = biddingNativeManager.V0();
                if (n11 == 0) {
                    return;
                }
                n10 = 2;
                n11 = list2.size();
                if (n10 >= n11) {
                    boolean bl = list2.add(object2);
                    object = bl;
                } else {
                    list2.add(n10, object2);
                    object = Unit.a;
                }
                object = Result.constructor-impl(object);
                break block8;
            }
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        Result.exceptionOrNull-impl(object);
    }

    private static final DownloadListManager U() {
        DownloadListManager downloadListManager = new DownloadListManager();
        return downloadListManager;
    }

    private static final b0 W() {
        b0 b02 = new b0();
        return b02;
    }

    private static final a X() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static /* synthetic */ a a() {
        return DownloadListManager.X();
    }

    public static /* synthetic */ b0 b() {
        return DownloadListManager.y();
    }

    public static /* synthetic */ b0 c() {
        return DownloadListManager.w();
    }

    private final void c0(DownloadBean downloadBean) {
        boolean bl;
        Object object = this.K().f();
        if (object == null) {
            return;
        }
        object = (DownloadBean)this.K().f();
        if (object != null) {
            object = ((DownloadBean)object).getSubjectId();
        } else {
            bl = false;
            object = null;
        }
        String string2 = downloadBean.getSubjectId();
        bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.K();
            ((b0)object).n(downloadBean);
        }
    }

    public static /* synthetic */ DownloadListManager d() {
        return DownloadListManager.U();
    }

    public static /* synthetic */ lj.c e() {
        return DownloadListManager.t();
    }

    public static /* synthetic */ b0 f() {
        return DownloadListManager.W();
    }

    public static /* synthetic */ b0 g() {
        return DownloadListManager.u();
    }

    public static final /* synthetic */ void h(DownloadListManager downloadListManager, List list2) {
        downloadListManager.q(list2);
    }

    public static final /* synthetic */ void i(DownloadListManager downloadListManager, List list2) {
        downloadListManager.s(list2);
    }

    public static final /* synthetic */ Object j(DownloadListManager downloadListManager, List list2, Continuation continuation) {
        return downloadListManager.v(list2, continuation);
    }

    public static final /* synthetic */ Object k(DownloadListManager downloadListManager, Continuation continuation) {
        return downloadListManager.x(continuation);
    }

    public static final /* synthetic */ Lazy l() {
        return n;
    }

    public static final /* synthetic */ a m(DownloadListManager downloadListManager) {
        return downloadListManager.L();
    }

    public static final /* synthetic */ void n(DownloadListManager downloadListManager, List list2) {
        downloadListManager.S(list2);
    }

    public static final /* synthetic */ void o(DownloadListManager downloadListManager, List list2, BiddingNativeManager biddingNativeManager) {
        downloadListManager.T(list2, biddingNativeManager);
    }

    private final void q(List object) {
        if (object != null) {
            int n8;
            object = ((Iterable)object).iterator();
            while (n8 = object.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)object.next();
                Object object2 = downloadBean.getSubjectId();
                boolean bl = TextUtils.isEmpty((CharSequence)object2);
                if (bl || (bl = TextUtils.isEmpty((CharSequence)(object2 = downloadBean.getResourceId()))) || (bl = downloadBean.isShotTV())) continue;
                object2 = DownloadManagerApi.j;
                DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
                String string2 = downloadBean.getSubjectId();
                String string3 = downloadBean.getResourceId();
                boolean bl2 = downloadBean.isSeries();
                int n9 = downloadBean.getTotalEpisode();
                n8 = downloadBean.getResolution();
                if (n8 > 0) {
                    n8 = 1;
                } else {
                    n8 = 0;
                    downloadBean = null;
                }
                downloadManagerApi.T(string2, string3, bl2, n9, false, n8 != 0);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void s(List object) {
        Throwable throwable2;
        block4: {
            block3: {
                int n8 = (object = (Collection)object).isEmpty();
                if (n8 == 0) {
                    return;
                }
                try {
                    object = Result.Companion;
                    object = DownloadEsHelper.m;
                    object = object.a();
                    object = object.s();
                    boolean bl = object.exists();
                    if (!bl || !(bl = object.isDirectory()) || (object = object.listFiles()) == null || (n8 = ((File[])object).length) == 0) break block3;
                    object = "download_ops";
                    Object object2 = "delete_download_file";
                    object = TuplesKt.a(object, object2);
                    object = MapsKt.f((Pair)object);
                    object2 = hj.i.a;
                    String string2 = "download";
                    String string3 = "app_perf";
                    ((hj.i)object2).s(string2, string3, (Map)object);
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private static final lj.c t() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).p1();
        } else {
            object = null;
        }
        return object;
    }

    private static final b0 u() {
        b0 b02 = new b0();
        return b02;
    }

    private final Object v(List collection, Continuation arrayList) {
        Object object;
        arrayList = new ArrayList();
        if (collection != null) {
            object = collection;
            object = collection;
            boolean bl = object.isEmpty();
            if (!bl) {
                collection = this.R((List)collection);
                arrayList.addAll(collection);
            }
        }
        object = lg.a.a;
        int n8 = arrayList.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("2-  get getDownloadedList success = ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object, "DownloadPanel", string2, false, 4, null);
        return arrayList;
    }

    private static final b0 w() {
        b0 b02 = new b0();
        return b02;
    }

    /*
     * Unable to fully structure code
     */
    private final Object x(Continuation var1_1) {
        var2_2 = var1_1 instanceof DownloadListManager$downloadingList$1;
        if (!var2_2) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (DownloadListManager$downloadingList$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new ArrayList<E>(this, (Continuation)var1_1);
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
            var1_1 = DownloadEsHelper.m.a();
            var3_3.label = var6_6;
            var1_1 = var1_1.C((Continuation)var3_3);
            if (var1_1 == var7_7) {
                return var7_7;
            }
        }
        var1_1 = (List)var1_1;
        var3_3 = new ArrayList<E>();
        if (var1_1 != null) {
            var7_7 = var1_1;
            var7_7 = (Collection)var1_1;
            var5_5 = (int)var7_7.isEmpty();
            if (var5_5 == 0) {
                block10: {
                    var5_5 = var7_7.size();
                    var6_6 = 0;
                    for (var8_8 = 0; var8_8 < var5_5; ++var8_8) {
                        var9_9 = (DownloadBean)var1_1.get(var8_8);
                        var10_10 = var9_9.isDownloading();
                        if (!var10_10 || (var11_11 = var9_9.isPreDownload())) {
                            continue;
                        }
                        break block10;
                    }
                    var8_8 = -1;
                }
                if (var8_8 > 0) {
                    Collections.swap(var1_1, var8_8, 0);
                }
                var3_3.addAll(var7_7);
            }
        }
        var9_9 = lg.a.a;
        var12_12 = var3_3.size();
        var7_7 = new StringBuilder();
        var7_7.append("1 -- get getDownloadingList success = ");
        var7_7.append(var12_12);
        var13_13 = var7_7.toString();
        a$a.f((a$a)var9_9, "DownloadPanel", var13_13, false, 4, null);
        return var3_3;
    }

    private static final b0 y() {
        b0 b02 = new b0();
        return b02;
    }

    public final ConcurrentHashMap A() {
        return this.i;
    }

    public final b0 B() {
        return (b0)this.c.getValue();
    }

    public final Map C() {
        return this.l;
    }

    public final b0 D() {
        return this.h;
    }

    public final void E() {
        n0 n02 = o0.a(y0.b());
        DownloadListManager$getDownloadedList$1 downloadListManager$getDownloadedList$1 = new DownloadListManager$getDownloadedList$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadListManager$getDownloadedList$1, 3, null);
    }

    public final b0 F() {
        return (b0)this.d.getValue();
    }

    public final b0 G() {
        return (b0)this.e.getValue();
    }

    public final void H(boolean bl, boolean bl2, BiddingNativeManager biddingNativeManager) {
        this.E();
        n0 n02 = o0.a(y0.b());
        DownloadListManager$getList$1 downloadListManager$getList$1 = new DownloadListManager$getList$1(bl2, this, bl, biddingNativeManager, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadListManager$getList$1, 3, null);
    }

    public final Object J(int n8, Continuation continuation) {
        return DownloadEsHelper.m.a().G(n8, continuation);
    }

    public final b0 K() {
        return (b0)this.f.getValue();
    }

    public final void M(String string2, int n8, int n9, String string3, int n10) {
        n0 n02 = o0.a(y0.b());
        DownloadListManager$getShortTVList$1 downloadListManager$getShortTVList$1 = new DownloadListManager$getShortTVList$1(n10, this, string2, n8, n9, string3, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadListManager$getShortTVList$1, 3, null);
    }

    public final Object O(Continuation continuation) {
        return DownloadEsHelper.m.a().M(continuation);
    }

    public final void P(String object, String object2) {
        Intrinsics.h(object2, "linkUrl");
        Object object3 = this.j;
        if (object3 == null) {
            this.j = object3 = new b0();
        }
        object3 = this.L();
        String string2 = vg.a.a.a();
        object = object3.e(string2, (String)object2, (String)object);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new DownloadListManager$b(this);
        ((j)object).subscribe((o)object2);
    }

    public final b0 Q() {
        return this.j;
    }

    public final boolean V() {
        return this.k;
    }

    public final void Y(b0 b02) {
        this.g = b02;
    }

    public final void Z(b0 b02) {
        this.h = b02;
    }

    public final void a0(boolean bl) {
        this.k = bl;
    }

    public final void b0(b0 b02) {
        this.j = b02;
    }

    public final void p(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        b0 b02 = this.h;
        if (b02 == null) {
            this.h = b02 = new b0();
        }
        if ((b02 = this.h) != null) {
            b02.q(downloadBean);
        }
    }

    public final void r(int n8) {
        ConcurrentHashMap concurrentHashMap = this.i;
        Object object = n8;
        boolean bl = concurrentHashMap.containsKey(object);
        if (!bl) {
            Integer n9 = n8;
            concurrentHashMap = this.i;
            object = new b0();
            concurrentHashMap.put(n9, object);
        }
    }

    public final b0 z() {
        return this.g;
    }
}

