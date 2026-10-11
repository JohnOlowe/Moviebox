/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import android.app.Application;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1;
import com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1;
import com.transsnet.downloader.core.task.c;
import com.transsnet.downloader.core.task.d;
import com.transsnet.downloader.core.task.e;
import com.transsnet.downloader.core.task.f;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import lj.n0;

public final class DownloadTaskUtil {
    public static final DownloadTaskUtil a;
    private static final Lazy b;
    private static final Lazy c;
    private static final Lazy d;

    static {
        Object object = new DownloadTaskUtil();
        a = object;
        object = new d();
        b = LazyKt.b((Function0)object);
        object = new e();
        c = LazyKt.b((Function0)object);
        object = new f();
        d = LazyKt.b((Function0)object);
    }

    private DownloadTaskUtil() {
    }

    public static /* synthetic */ boolean a() {
        return DownloadTaskUtil.h();
    }

    public static /* synthetic */ boolean b() {
        return DownloadTaskUtil.g();
    }

    public static /* synthetic */ n0 c() {
        return DownloadTaskUtil.m();
    }

    private static final boolean g() {
        Object object = sm.f.c.a();
        String string2 = "downloadInCoroutine";
        int n8 = 0;
        object = (object = ((sm.f)object).c(string2, false)) != null ? ((ConfigBean)object).getValue() : null;
        boolean bl = true;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    private static final boolean h() {
        Object object = sm.f.c.a();
        String string2 = "downloadNewRange";
        int n8 = 0;
        object = (object = ((sm.f)object).c(string2, false)) != null ? ((ConfigBean)object).getValue() : null;
        boolean bl = true;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    private final n0 l() {
        return (n0)b.getValue();
    }

    private static final n0 m() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    /*
     * Unable to fully structure code
     */
    public final Object d(long var1_1, DownloadBean var3_2, List var4_3, Continuation var5_4) {
        block16: {
            block15: {
                block14: {
                    block12: {
                        block13: {
                            var6_5 = this;
                            var7_6 = var4_3;
                            var8_7 = var5_4;
                            var9_8 = var5_4 instanceof DownloadTaskUtil$checkOldRanges$1;
                            if (!var9_8) ** GOTO lbl-1000
                            var10_9 = var5_4;
                            var10_9 = (DownloadTaskUtil$checkOldRanges$1)var5_4;
                            var11_10 = var10_9.label;
                            var12_11 = -1 << -1;
                            var13_12 = var11_10 & var12_11;
                            if (var13_12 != 0) {
                                var10_9.label = var11_10 -= var12_11;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var10_9 = new DownloadTaskUtil$checkOldRanges$1((DownloadTaskUtil)var6_5, (Continuation)var8_7);
                            }
                            var8_7 = var10_9.result;
                            var14_13 = IntrinsicsKt.f();
                            var12_11 = var10_9.label;
                            var15_14 = "download";
                            var16_15 = 1;
                            if (var12_11 == 0) break block12;
                            if (var12_11 != var16_15) break block13;
                            var7_6 = (List)var10_9.L$1;
                            var10_9 = (DownloadBean)var10_9.L$0;
                            ResultKt.b(var8_7);
                            var14_13 = var6_5;
                            var6_5 = var10_9;
                            var8_7 = var15_14;
                            break block14;
                        }
                        var7_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var7_6;
                    }
                    ResultKt.b(var8_7);
                    var8_7 = new ArrayList();
                    var17_16 = var4_3.iterator();
                    while (var18_17 = var17_16.hasNext()) {
                        var19_18 = (DownloadRange)var17_16.next();
                        var20_19 = var19_18.isRangeDownloadSuccess();
                        if (var20_19 == 0 && (var20_19 = (cfr_temp_0 = (var21_20 = var19_18.getRangeSize()) - (var23_21 = var1_1 + 0x300000L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) >= 0) {
                            var27_24 = lg.a.a;
                            var28_25 = var19_18.getRangeId();
                            var23_21 = var19_18.getStart();
                            var29_26 = var19_18.getEnd();
                            var5_4 = var14_13;
                            var31_27 = var17_16;
                            var32_28 = var19_18.getProgress();
                            var34_29 = new StringBuilder();
                            var26_23 = var17_16;
                            var31_27 = "checkOldRanges, rangeId:";
                            var34_29.append((String)var31_27);
                            var34_29.append(var28_25);
                            var34_29.append(",start:");
                            var34_29.append(var23_21);
                            var34_29.append(",end:");
                            var34_29.append(var29_26);
                            var35_30 = ",progress:";
                            var34_29.append((String)var35_30);
                            var34_29.append(var32_28);
                            var14_13 = var34_29.toString();
                            var12_11 = 1;
                            var27_24.c(var15_14, (String)var14_13, (boolean)var12_11);
                            var14_13 = new Ref$LongRef();
                            var14_13.element = var21_20 = (long)-1;
                            var17_16 = new Ref$LongRef();
                            var17_16.element = var21_20;
                            var21_20 = var19_18.totalProgress();
                            var23_21 = var19_18.getEnd();
                            while ((var16_15 = (cfr_temp_1 = (var29_26 = var14_13.element) - var23_21) == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) < 0) {
                                var36_31 = var17_16.element;
                                var38_32 = 0L;
                                var40_33 = var36_31 == var38_32 ? 0 : (var36_31 < var38_32 ? -1 : 1);
                                var41_34 = 1L;
                                var36_31 = var40_33 < 0 ? var19_18.getStart() : var29_26 + var41_34;
                                var17_16.element = var36_31;
                                var14_13.element = var36_31 = var36_31 + var1_1 - var41_34;
                                var40_33 = var36_31 == var23_21 ? 0 : (var36_31 < var23_21 ? -1 : 1);
                                if (var40_33 >= 0) {
                                    var14_13.element = var23_21;
                                }
                                if ((var40_33 = (int)((cfr_temp_2 = var21_20 - (var36_31 = var14_13.element)) == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1))) > 0) {
                                    var36_31 = var1_1;
                                } else {
                                    var36_31 = var17_16.element;
                                    cfr_temp_3 = var21_20 - var36_31;
                                    var16_15 = cfr_temp_3 == 0L ? 0 : (cfr_temp_3 < 0L ? -1 : 1);
                                    if (var16_15 > 0) {
                                        var38_32 = var21_20 - var36_31;
                                    }
                                    var36_31 = var38_32;
                                }
                                var29_26 = var17_16.element;
                                var38_32 = var19_18.getStart();
                                var16_15 = var29_26 == var38_32 ? 0 : (var29_26 < var38_32 ? -1 : 1);
                                var43_35 = ", progress:";
                                var44_36 = ", end:";
                                var31_27 = ", start:";
                                if (var16_15 == 0) {
                                    var38_32 = var23_21;
                                    var23_21 = var14_13.element;
                                    var19_18.setEnd(var23_21);
                                    var19_18.setProgress(var36_31);
                                    var34_29 = lg.a.a;
                                    var45_37 = var19_18.getRangeId();
                                    var46_38 = var8_7;
                                    var47_39 = var10_9;
                                    var48_40 = var17_16.element;
                                    var50_41 = var17_16;
                                    var51_42 = var14_13.element;
                                    var25_22 = var10_9;
                                    var47_39 = new StringBuilder();
                                    var53_43 = var14_13;
                                    var47_39.append("checkOldRanges,oldRange rangeId:");
                                    var47_39.append(var45_37);
                                    var47_39.append((String)var31_27);
                                    var47_39.append(var48_40);
                                    var47_39.append(var44_36);
                                    var47_39.append(var51_42);
                                    var47_39.append(var43_35);
                                    var47_39.append(var36_31);
                                    var47_39.append(", totalProgress:");
                                    var47_39.append(var21_20);
                                    var6_5 = var47_39.toString();
                                    var8_7 = var15_14;
                                    var54_44 = true;
                                    var34_29.c(var15_14, (String)var6_5, var54_44);
                                    var6_5 = this;
                                    var7_6 = var4_3;
                                    var23_21 = var38_32;
                                    var8_7 = var46_38;
                                    continue;
                                }
                                var46_38 = var8_7;
                                var25_22 = var10_9;
                                var53_43 = var14_13;
                                var50_41 = var17_16;
                                var8_7 = var15_14;
                                var38_32 = var23_21;
                                var10_9 = new DownloadRange();
                                var11_10 = var19_18.getThreadId();
                                var10_9.setThreadId(var11_10);
                                var14_13 = var17_16;
                                var51_42 = var17_16.element;
                                var34_29 = var53_43;
                                var23_21 = var53_43.element;
                                var12_11 = s.a(var51_42 + var23_21);
                                var10_9.setRangeId(var12_11);
                                var17_16 = var19_18.getResourceId();
                                var10_9.setResourceId((String)var17_16);
                                var51_42 = var50_41.element;
                                var10_9.setStart(var51_42);
                                var51_42 = var53_43.element;
                                var10_9.setEnd(var51_42);
                                var10_9.setProgress(var36_31);
                                var17_16 = lg.a.a;
                                var13_12 = var10_9.getRangeId();
                                var23_21 = var50_41.element;
                                var55_45 = var53_43.element;
                                var35_30 = new StringBuilder();
                                var35_30.append("checkOldRanges,newRange rangeId:");
                                var35_30.append(var13_12);
                                var35_30.append((String)var31_27);
                                var35_30.append(var23_21);
                                var35_30.append(var44_36);
                                var35_30.append(var55_45);
                                var35_30.append(var43_35);
                                var35_30.append(var36_31);
                                var6_5 = var35_30.toString();
                                var17_16.c(var15_14, (String)var6_5, true);
                                var6_5 = var46_38;
                                var54_44 = var46_38.add(var10_9);
                                Boxing.a(var54_44);
                                var7_6 = var4_3;
                                var14_13 = var53_43;
                                var23_21 = var38_32;
                                var17_16 = var50_41;
                                var10_9 = var25_22;
                                var8_7 = var46_38;
                                var6_5 = this;
                            }
                            var6_5 = this;
                            var7_6 = var4_3;
                            var14_13 = var5_4;
                            var17_16 = var26_23;
                            var16_15 = 1;
                            continue;
                        }
                        var6_5 = var8_7;
                        var25_22 = var10_9;
                        var5_4 = var14_13;
                        var26_23 = var17_16;
                        var8_7 = var15_14;
                        var7_6 = var4_3;
                        var16_15 = 1;
                        var8_7 = var6_5;
                        var6_5 = this;
                    }
                    var6_5 = var8_7;
                    var25_22 = var10_9;
                    var5_4 = var14_13;
                    var8_7 = var15_14;
                    var54_44 = var6_5.isEmpty();
                    if (!var54_44) {
                        var7_6 = var4_3;
                        var4_3.addAll(var6_5);
                        var6_5 = var3_2;
                        var10_9.L$0 = var3_2;
                        var10_9.L$1 = var4_3;
                        var10_9.label = var11_10 = 1;
                        var14_13 = this;
                        var10_9 = this.n(var4_3, (Continuation)var10_9);
                        var17_16 = var5_4;
                        if (var10_9 == var5_4) {
                            return var5_4;
                        } else {
                            ** GOTO lbl238
                        }
                    }
                    break block15;
                }
                var10_9 = lg.a.a;
                var40_33 = var6_5.getDownloadRanges().size();
                var17_16 = new StringBuilder();
                var15_14 = "checkOldRanges, set new range, size:";
                var17_16.append(var15_14);
                var17_16.append(var40_33);
                var6_5 = var17_16.toString();
                var12_11 = 1;
                var10_9.c((String)var8_7, (String)var6_5, (boolean)var12_11);
                break block16;
            }
            var14_13 = this;
            var7_6 = var4_3;
        }
        return var7_6;
    }

    public final void e(DownloadBean stringArray) {
        int n8;
        Intrinsics.h(stringArray, "downloadBean");
        Object object = stringArray.getPath();
        if (object == null || (n8 = object.length()) == 0) {
            object = DownloadUtil.a.s((DownloadBean)stringArray);
            stringArray.setPath((String)object);
            object = lg.a.a;
            stringArray = stringArray.getPath();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DownloadTaskImpl \u65b0\u4efb\u52a1, set download path, path = ");
            stringBuilder.append((String)stringArray);
            stringArray = stringBuilder.toString();
            stringArray = new String[]{stringArray};
            boolean bl = true;
            String string2 = "download";
            ((a$a)object).p(string2, stringArray, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long f(DownloadBean object, DownloadTaskImpl2 downloadTaskImpl2, c object2) {
        int n8;
        Object object3;
        boolean bl;
        Intrinsics.h(object, "downloadBean");
        Intrinsics.h(downloadTaskImpl2, "downloadTask");
        Object object4 = new ArrayList();
        Object object5 = ((DownloadBean)object).getDownloadRanges();
        object4.addAll(object5);
        long l8 = 0L;
        object5 = new AtomicLong(l8);
        object4 = object4.iterator();
        while (bl = object4.hasNext()) {
            long l9;
            long l10;
            object3 = (DownloadRange)object4.next();
            n8 = ((DownloadRange)object3).getReDownload();
            if (n8 != 0 || (n8 = (l10 = (l9 = ((DownloadRange)object3).getProgress()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0) continue;
            long l11 = ((DownloadRange)object3).getProgress();
            ((AtomicLong)object5).getAndAdd(l11);
        }
        long l12 = ((AtomicLong)object5).get();
        synchronized (downloadTaskImpl2) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        long l13;
                        ((DownloadBean)object).setProgress(l12);
                        int n9 = ((DownloadBean)object).isPreDownload();
                        if (n9 == 0 || (n9 = (l13 = l12 - (l8 = 0x500000L)) == 0L ? 0 : (l13 < 0L ? -1 : 1)) < 0 || object2 == null) break block4;
                        object2.I((DownloadBean)object);
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                a$a a$a = lg.a.a;
                String string2 = "DownloadThread";
                object2 = ((DownloadBean)object).getSize();
                boolean bl2 = ((DownloadBean)object).isPreDownload();
                object3 = new StringBuilder();
                String string3 = "------------total size:";
                ((StringBuilder)object3).append(string3);
                ((StringBuilder)object3).append(object2);
                object2 = " progress:";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(l12);
                object2 = ", isPreDownload: ";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(bl2);
                object3 = ((StringBuilder)object3).toString();
                int n10 = 4;
                n8 = 0;
                string3 = null;
                a$a.f(a$a, string2, (String)object3, false, n10, null);
                object = Unit.a;
                return l12;
            }
            throw throwable2;
        }
    }

    public final boolean i() {
        return (Boolean)d.getValue();
    }

    public final boolean j() {
        return (Boolean)c.getValue();
    }

    public final List k(int n8, DownloadBean object) {
        int n9;
        int n10;
        Iterator iterator;
        long l8;
        long l9;
        ArrayList<DownloadRange> arrayList = "downloadBean";
        Intrinsics.h(object, (String)((Object)arrayList));
        long l10 = ((DownloadBean)object).getCurrentOffset();
        long l11 = 0L;
        long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        if (l12 > 0 && (l12 = (l9 = (l10 = ((DownloadBean)object).getCurrentOffset()) - (l8 = (iterator = ((DownloadBean)object).getSize()) != null ? (Long)((Object)iterator) : l11)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l11 = ((DownloadBean)object).getCurrentOffset();
        }
        arrayList = new ArrayList<DownloadRange>();
        Object object2 = new ArrayList();
        iterator = ((DownloadBean)object).getDownloadRanges();
        object2.addAll(iterator);
        iterator = object2.iterator();
        while ((n10 = iterator.hasNext()) != 0) {
            long l13;
            long l14;
            DownloadRange downloadRange = (DownloadRange)iterator.next();
            int n11 = downloadRange.isRangeDownloadSuccess();
            if (n11 != 0 || (n11 = downloadRange.isDownloading()) != 0 || (n11 = ((DownloadBean)object).isDownloadingPlay()) != 0 && (n11 = (l14 = (l13 = downloadRange.getEnd()) - l11) == 0L ? 0 : (l14 < 0L ? -1 : 1)) < 0) continue;
            arrayList.add(downloadRange);
            n10 = arrayList.size();
            if (n10 < n8) continue;
        }
        if ((n9 = arrayList.size()) < n8) {
            int n12;
            object = object2.iterator();
            while ((n12 = object.hasNext()) != 0) {
                object2 = (DownloadRange)object.next();
                boolean bl = ((DownloadRange)object2).isRangeDownloadSuccess();
                if (bl || (bl = ((DownloadRange)object2).isDownloading()) || (bl = arrayList.contains(object2))) continue;
                arrayList.add((DownloadRange)object2);
                n12 = arrayList.size();
                if (n12 < n8) continue;
            }
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     */
    public final Object n(List var1_1, Continuation var2_2) {
        block50: {
            block51: {
                var3_3 = var2_2;
                var4_4 = var2_2 instanceof DownloadTaskUtil$updateDBRanges$1;
                if (!var4_4) ** GOTO lbl-1000
                var5_5 = var2_2;
                var5_5 = (DownloadTaskUtil$updateDBRanges$1)var2_2;
                var6_6 = var5_5.label;
                var7_7 = -1 << -1;
                var8_8 = var6_6 & var7_7;
                if (var8_8 != 0) {
                    var5_5.label = var6_6 -= var7_7;
                } else lbl-1000:
                // 2 sources

                {
                    var5_5 = new DownloadTaskUtil$updateDBRanges$1(this, (Continuation)var3_3);
                }
                var3_3 = var5_5.result;
                var9_9 = IntrinsicsKt.f();
                var8_8 = var5_5.label;
                var10_10 = "updateDBRanges, size= ";
                var11_11 = 1;
                if (var8_8 == 0) break block50;
                if (var8_8 != var11_11) break block51;
                var12_12 = (DownloadRange)var5_5.L$2;
                var13_13 = (Iterator)var5_5.L$1;
                var14_14 = (List)var5_5.L$0;
                ResultKt.b(var3_3);
                ** GOTO lbl85
            }
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
        }
        ResultKt.b(var3_3);
        var3_3 = new ArrayList();
        var12_12 = var1_1;
        var12_12 = (Collection)var1_1;
        var3_3.addAll(var12_12);
        var13_13 = lg.a.a;
        var14_14 = "Download_TaskImpl";
        var8_8 = var3_3.size();
        var15_15 = new StringBuilder();
        var15_15.append(var10_10);
        var15_15.append(var8_8);
        var12_12 = " ------------------start";
        var15_15.append((String)var12_12);
        var15_15 = var15_15.toString();
        var16_16 = 4;
        var17_17 = null;
        a$a.v((a$a)var13_13, (String)var14_14, (String)var15_15, false, var16_16, null);
        var12_12 = var3_3.iterator();
        var14_14 = var3_3;
        var13_13 = var12_12;
        while (true) {
            block49: {
                var18_18 = (int)var13_13.hasNext();
                if (var18_18 == 0) break;
                var12_12 = var3_3 = var13_13.next();
                var12_12 = (DownloadRange)var3_3;
                var3_3 = DownloadTaskUtil.a;
                var3_3 = super.l();
                var5_5.L$0 = var14_14;
                var5_5.L$1 = var13_13;
                var5_5.L$2 = var12_12;
                var5_5.label = var11_11;
                var3_3 = var3_3.d((DownloadRange)var12_12, (Continuation)var5_5);
                if (var3_3 != var9_9) break block49;
                return var9_9;
            }
            var15_15 = lg.a.a;
            var17_17 = "Download_TaskImpl";
            var18_18 = var12_12.getRangeId();
            var19_19 = var12_12.getStart();
            var21_20 = var12_12.getEnd();
            var1_1 = var13_13;
            var23_21 = var12_12.getProgress();
            var12_12 = new StringBuilder();
            var25_22 = "updateDBRanges,rangeId = ";
            var12_12.append((String)var25_22);
            var12_12.append(var18_18);
            var3_3 = ", start = ";
            var12_12.append((String)var3_3);
            var12_12.append(var19_19);
            var3_3 = ", end = ";
            var12_12.append((String)var3_3);
            var12_12.append(var21_20);
            var3_3 = ", progress = ";
            var12_12.append((String)var3_3);
            var12_12.append(var23_21);
            var3_3 = var12_12.toString();
            var26_23 = new String[]{var3_3};
            var27_24 = 4;
            a$a.r((a$a)var15_15, var17_17, var26_23, false, var27_24, null);
            var11_11 = 1;
            continue;
            break;
        }
        try {
            var25_22 = lg.a.a;
            var28_25 = "Download_TaskImpl";
        }
        catch (Throwable v0) {
            ** continue;
        }
        var18_18 = var14_14.size();
        var5_5 = new StringBuilder();
        var5_5.append(var10_10);
        var5_5.append(var18_18);
        var3_3 = " ------------------end";
        var5_5.append((String)var3_3);
        var29_26 = var5_5.toString();
        var30_27 = 4;
        a$a.v((a$a)var25_22, var28_25, var29_26, false, var30_27, null);
lbl159:
        // 2 sources

        return Unit.a;
    }
}

