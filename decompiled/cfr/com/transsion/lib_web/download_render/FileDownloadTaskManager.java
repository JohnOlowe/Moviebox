/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import android.app.Application;
import com.tn.lib.logger.xlog.LogType;
import com.transsion.lib_web.download_render.FileDownloadTaskManager$executeTask$2$1;
import com.transsion.lib_web.download_render.FileDownloadTaskManager$init$1;
import com.transsion.lib_web.download_render.FileDownloadTaskManager$startDownloadExecution$1;
import com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1;
import com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1;
import com.transsion.lib_web.download_render.d;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.init.b;
import hj.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import jm.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.sync.g;
import kotlinx.coroutines.y0;
import mg.c;
import mg.c$a;

public final class FileDownloadTaskManager {
    public static final FileDownloadTaskManager a;
    private static final AtomicBoolean b;
    private static AtomicLong c;
    private static final kotlinx.coroutines.sync.a d;
    private static final n0 e;
    private static final n0 f;
    private static final LinkedHashMap g;
    private static final AtomicBoolean h;
    private static String i;
    private static d j;
    private static final List k;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList = new ArrayList(false);
        b = arrayList;
        arrayList = new ArrayList(1L);
        c = arrayList;
        d = kotlinx.coroutines.sync.g.b(false, 1, null);
        arrayList = Executors.newSingleThreadExecutor();
        Intrinsics.g(arrayList, "newSingleThreadExecutor(...)");
        e = o0.a(m1.c((ExecutorService)((Object)arrayList)));
        f = o0.a(y0.b());
        arrayList = new ArrayList();
        g = arrayList;
        arrayList = new ArrayList(false);
        h = arrayList;
        arrayList = new ArrayList();
        j = arrayList;
        k = arrayList = new ArrayList();
    }

    private FileDownloadTaskManager() {
    }

    public static final /* synthetic */ LinkedHashMap a() {
        return g;
    }

    public static final /* synthetic */ List b() {
        return k;
    }

    public static final /* synthetic */ kotlinx.coroutines.sync.a c() {
        return d;
    }

    public static final /* synthetic */ AtomicBoolean d() {
        return h;
    }

    public static final /* synthetic */ void e(String string2) {
        i = string2;
    }

    public static final /* synthetic */ Object f(FileDownloadTaskManager fileDownloadTaskManager, List list2, Continuation continuation) {
        return fileDownloadTaskManager.m(list2, continuation);
    }

    private final void k() {
        gm.i i8 = gm.i.a;
        Object object = h;
        boolean bl = ((AtomicBoolean)object).get();
        CharSequence charSequence = new StringBuilder();
        Object object2 = "<startDownloadExecution> isDownloadRunning value: ";
        charSequence.append((String)object2);
        charSequence.append(bl);
        charSequence.append(", if value is true -> can't load download");
        String string2 = charSequence.toString();
        charSequence = "DR_FileDownloadTaskManager";
        i8.a((String)charSequence, string2);
        i8 = null;
        bl = true;
        boolean bl2 = ((AtomicBoolean)object).compareAndSet(false, bl);
        if (bl2) {
            object = f;
            bl2 = false;
            i8 = null;
            object2 = new FileDownloadTaskManager$startDownloadExecution$1(null);
            int n8 = 3;
            bl = false;
            string2 = null;
            charSequence = null;
            kotlinx.coroutines.i.d((n0)object, null, null, (Function2)object2, n8, null);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object m(List var1_1, Continuation var2_2) {
        block36: {
            block35: {
                block33: {
                    block34: {
                        var3_3 = this;
                        var4_4 = var2_2;
                        var5_8 = 1;
                        var6_9 = var2_2 instanceof FileDownloadTaskManager$updateTask$1;
                        if (!var6_9) ** GOTO lbl-1000
                        var7_10 = var2_2;
                        var7_10 = (FileDownloadTaskManager$updateTask$1)var2_2;
                        var8_11 = var7_10.label;
                        var9_12 = -1 << -1;
                        var10_13 = var8_11 & var9_12;
                        if (var10_13 != 0) {
                            var7_10.label = var8_11 -= var9_12;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var7_10 = new FileDownloadTaskManager$updateTask$1((FileDownloadTaskManager)var3_3, (Continuation)var4_4);
                        }
                        var4_4 = var7_10.result;
                        var11_14 = IntrinsicsKt.f();
                        var9_12 = var7_10.label;
                        var12_15 = "DR_FileDownloadTaskManager";
                        var13_16 = null;
                        if (var9_12 != 0) {
                            if (var9_12 != var5_8) {
                                var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var4_4;
                            }
                            var11_14 = (kotlinx.coroutines.sync.a)var7_10.L$2;
                            var14_17 = (List)var7_10.L$1;
                            var7_10 = (FileDownloadTaskManager)var7_10.L$0;
                            ResultKt.b(var4_4);
                        } else {
                            ResultKt.b(var4_4);
                            gm.i.a.a(var12_15, "<updateTask> start");
                            var4_4 = FileDownloadTaskManager.d;
                            var7_10.L$0 = var3_3;
                            var14_17 = var1_1;
                            var7_10.L$1 = var1_1;
                            var7_10.L$2 = var4_4;
                            var7_10.label = var5_8;
                            var7_10 = var4_4.h(null, (Continuation)var7_10);
                            if (var7_10 == var11_14) {
                                return var11_14;
                            }
                            var11_14 = var4_4;
                            var7_10 = var3_3;
                        }
                        try {
                            var4_4 = new LinkedHashSet();
                            var15_18 = new LinkedHashSet();
                            var16_19 = new LinkedHashSet();
                            var17_20 = var14_17;
                            var17_20 = (Iterable)var14_17;
                            var17_20 = var17_20.iterator();
                            var18_21 = 0;
                            var19_22 = null;
lbl51:
                            // 2 sources

                            while (var20_23 = var17_20.hasNext()) {
                                var21_24 = var17_20.next();
                                var22_25 = var18_21 + 1;
                                if (var18_21 >= 0) break block33;
                                break block34;
                            }
                            break block35;
                        }
                        catch (Throwable var4_6) {
                            var23_26 = 0;
                            var3_3 = null;
                            break block36;
                        }
                    }
                    try {
                        CollectionsKt.u();
                    }
                    catch (Throwable var4_5) {
                        var23_26 = 0;
                        var3_3 = null;
                        break block36;
                    }
                }
                var21_24 = (PageData)var21_24;
                var24_27 = new Ref$ObjectRef();
                var25_28 = new Ref$LongRef();
                var1_1 = var7_10;
                var25_28.element = var26_29 = (long)-1;
                var28_30 = FileDownloadTaskManager.g;
                var28_30 = var28_30.entrySet();
                var28_30 = var28_30.iterator();
                while (var29_31 = var28_30.hasNext()) {
                    var30_32 /* !! */  = var28_30.next();
                    var30_32 /* !! */  = (Map.Entry)var30_32 /* !! */ ;
                    var31_33 = var30_32 /* !! */ .getKey();
                    var31_33 = (Number)var31_33;
                    var32_34 = var15_18;
                    var33_35 = var31_33.longValue();
                    var30_32 /* !! */  = var30_32 /* !! */ .getValue();
                    var35_36 = var30_32 /* !! */ ;
                    var35_36 = (a)var30_32 /* !! */ ;
                    var7_10 = var35_36.a();
                    var23_26 = (int)Intrinsics.c(var7_10 = var7_10.getUrl(), var3_3 = var21_24.getUrl());
                    if (var23_26 != 0) {
                        var24_27.element = var35_36;
                        var25_28.element = var33_35;
                    }
                    var3_3 = this;
                    var15_18 = var32_34;
                    var26_29 = -1;
                    var13_16 = null;
                }
                var32_34 = var15_18;
                var36_37 = var25_28.element;
                var33_35 = -1;
                cfr_temp_0 = var36_37 - var33_35;
                var23_26 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                if (var23_26 == 0) {
                    var3_3 = Boxing.d(var18_21);
                    var16_19.add(var3_3);
lbl107:
                    // 2 sources

                    while (true) {
                        var35_36 = var32_34;
                        break;
                    }
                } else {
                    var3_3 = var21_24.getVersionCode();
                    var35_36 = var24_27.element;
                    if ((var35_36 = (a)var35_36) != null && (var35_36 = var35_36.a()) != null) {
                        var35_36 = var35_36.getVersionCode();
                    } else {
                        var5_8 = 0;
                        var35_36 = null;
                    }
                    var23_26 = (int)Intrinsics.c(var3_3, var35_36);
                    if (var23_26 == 0) {
                        var36_37 = var25_28.element;
                        var3_3 = Boxing.e(var36_37);
                        var4_4.add(var3_3);
                        var3_3 = Boxing.d(var18_21);
                        var16_19.add(var3_3);
                        ** continue;
                    }
                    var36_37 = var25_28.element;
                    var3_3 = Boxing.e(var36_37);
                    var35_36 = var32_34;
                    var32_34.add(var3_3);
                }
                var3_3 = this;
                var7_10 = var1_1;
                var15_18 = var35_36;
                var18_21 = var22_25;
                var5_8 = 1;
                var13_16 = null;
                ** GOTO lbl51
            }
            var1_1 = var7_10;
            var35_36 = var15_18;
            var3_3 = FileDownloadTaskManager.g;
            var3_3 = var3_3.entrySet();
            var3_3 = var3_3.iterator();
            while (var6_9 = var3_3.hasNext()) {
                var7_10 = var3_3.next();
                var7_10 = (Map.Entry)var7_10;
                var7_10 = var7_10.getKey();
                var7_10 = (Number)var7_10;
                var33_35 = var7_10.longValue();
                var6_9 = var35_36.contains(var7_10 = Boxing.e(var33_35));
                if (var6_9) continue;
                var7_10 = Boxing.e(var33_35);
                var4_4.add(var7_10);
            }
            var4_4 = var4_4.iterator();
            while (true) {
                var23_26 = var4_4.hasNext();
                var35_36 = ", manifestUrl:";
                var7_10 = ", priority:";
                var13_16 = ", versionCode:";
                var15_18 = ", url:";
                if (var23_26 == 0) break;
                var3_3 = var4_4.next();
                var3_3 = (Number)var3_3;
                var38_38 = var3_3.longValue();
                var3_3 = FileDownloadTaskManager.g;
                var17_20 = Boxing.e(var38_38);
                var3_3 = var3_3.remove(var17_20);
                var3_3 = (a)var3_3;
                var17_20 = gm.i.a;
                if (var3_3 != null) {
                    var40_39 = var3_3.b();
                    var19_22 = Boxing.e(var40_39);
                } else {
                    var18_21 = 0;
                    var19_22 = null;
                }
                if (var3_3 != null && (var21_24 = var3_3.a()) != null) {
                    var21_24 = var21_24.getUrl();
                } else {
                    var20_23 = false;
                    var21_24 = null;
                }
                if (var3_3 != null && (var42_40 = var3_3.a()) != null) {
                    var42_40 = var42_40.getVersionCode();
                } else {
                    var22_25 = 0;
                    var42_40 = null;
                }
                var24_27 = var3_3 != null && (var24_27 = var3_3.a()) != null ? var24_27.getPriority() : null;
                if (var3_3 != null && (var3_3 = var3_3.a()) != null) {
                    var3_3 = var3_3.getManifestUrl();
                } else {
                    var23_26 = 0;
                    var3_3 = null;
                }
                var25_28 = new StringBuilder();
                var43_41 = var4_4;
                var4_4 = "<updateTask> downloadTaskQueue \u79fb\u9664\u6389\u7684\u4efb\u52a1 taskId: ";
                var25_28.append((String)var4_4);
                var25_28.append(var19_22);
                var25_28.append((String)var15_18);
                var25_28.append((String)var21_24);
                var25_28.append(var13_16);
                var25_28.append((String)var42_40);
                var25_28.append((String)var7_10);
                var25_28.append(var24_27);
                var25_28.append((String)var35_36);
                var25_28.append((String)var3_3);
                var4_4 = var25_28.toString();
                var17_20.a(var12_15, (String)var4_4);
                var4_4 = var43_41;
            }
            var4_4 = var16_19.iterator();
            while ((var23_26 = var4_4.hasNext()) != 0) {
                var3_3 = var4_4.next();
                var3_3 = (Number)var3_3;
                var23_26 = var3_3.intValue();
                var16_19 = FileDownloadTaskManager.c;
                var38_38 = 1L;
                var44_42 = var16_19.getAndAdd(var38_38);
                var3_3 = var14_17.get(var23_26);
                var3_3 = (PageData)var3_3;
                var19_22 = gm.i.a;
                var21_24 = var3_3.getUrl();
                var42_40 = var3_3.getVersionCode();
                var24_27 = var3_3.getPriority();
                var25_28 = var3_3.getManifestUrl();
                var43_41 = var4_4;
                var4_4 = new StringBuilder();
                var28_30 = var14_17;
                var14_17 = "<updateTask> downloadTaskQueue \u6dfb\u52a0\u65b0\u4efb\u52a1 taskId: ";
                var4_4.append((String)var14_17);
                var4_4.append(var44_42);
                var4_4.append((String)var15_18);
                var4_4.append((String)var21_24);
                var4_4.append(var13_16);
                var4_4.append((String)var42_40);
                var4_4.append((String)var7_10);
                var4_4.append(var24_27);
                var4_4.append((String)var35_36);
                var4_4.append((String)var25_28);
                var4_4 = var4_4.toString();
                var19_22.a(var12_15, (String)var4_4);
                var4_4 = Boxing.e(var44_42);
                var14_17 = FileDownloadTaskManager.g;
                var19_22 = new a(var44_42, (PageData)var3_3);
                var14_17.put(var4_4, var19_22);
                var4_4 = var43_41;
                var14_17 = var28_30;
            }
            var4_4 = FileDownloadTaskManager.g;
            var3_3 = var4_4.values();
            var35_36 = "<get-values>(...)";
            Intrinsics.g(var3_3, (String)var35_36);
            var3_3 = (Iterable)var3_3;
            var35_36 = new FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1();
            var3_3 = CollectionsKt.I0((Iterable)var3_3, (Comparator)var35_36);
            var4_4.clear();
            var4_4 = var3_3.iterator();
            while (true) {
                if ((var23_26 = (int)var4_4.hasNext()) == 0) {
                    var4_4 = Unit.a;
                    var11_14.unlock(null);
                    super.k();
                    return Unit.a;
                }
                var3_3 = var4_4.next();
                var35_36 = "next(...)";
                Intrinsics.g(var3_3, (String)var35_36);
                var3_3 = (a)var3_3;
                var35_36 = FileDownloadTaskManager.g;
                var46_43 = var3_3.b();
                var7_10 = Boxing.e(var46_43);
                var35_36.put(var7_10, var3_3);
            }
        }
        var11_14.unlock(null);
        throw var4_7;
    }

    public final void g(List object) {
        block6: {
            String string2;
            Object object2;
            block5: {
                int n8;
                FileDownloadTaskManager$executeTask$2$1 fileDownloadTaskManager$executeTask$2$1;
                n0 n02;
                object2 = b;
                boolean bl = ((AtomicBoolean)object2).get();
                string2 = "DR_FileDownloadTaskManager";
                if (!bl) {
                    gm.i.a.b(string2, "<executeTask> fail, plz init first");
                    return;
                }
                if (object == null) break block5;
                object2 = object;
                object2 = (Collection)object;
                bl = object2.isEmpty();
                if (bl) {
                    object = null;
                }
                if (object != null && (object = kotlinx.coroutines.i.d(n02 = e, null, null, fileDownloadTaskManager$executeTask$2$1 = new FileDownloadTaskManager$executeTask$2$1((List)object, null), n8 = 3, null)) != null) break block6;
            }
            object = gm.i.a;
            object2 = "<executeTask> fail: h5Pages is null or empty";
            ((gm.i)object).f(string2, (String)object2);
            object = Unit.a;
        }
    }

    public final d h() {
        return j;
    }

    public final String i() {
        return i;
    }

    public final void j(Application object, boolean bl, boolean bl2, boolean bl3, j j8, String string2) {
        Object object2;
        Object object3;
        Object object4;
        Intrinsics.h(object, "context");
        Intrinsics.h(j8, "api");
        Object object5 = "path";
        Intrinsics.h(string2, (String)object5);
        if (bl2) {
            object4 = mg.c.a;
            object3 = LogType.TYPE_LOGCAT;
            int n8 = 24;
            long l8 = 0L;
            object2 = object;
            c$a.g((c$a)object4, (Application)object, object3, bl3, null, l8, n8, null);
        }
        object5 = b;
        int n9 = 0;
        boolean bl4 = true;
        boolean bl5 = ((AtomicBoolean)object5).compareAndSet(false, bl4);
        object4 = "DR_FileDownloadTaskManager";
        if (bl5) {
            FileDownloadTaskManager$init$1 fileDownloadTaskManager$init$1;
            gm.i.a.a((String)object4, "<init> start");
            object5 = e;
            object4 = fileDownloadTaskManager$init$1;
            object2 = string2;
            object3 = object;
            fileDownloadTaskManager$init$1 = new FileDownloadTaskManager$init$1(string2, (Application)object, bl, j8, null);
            n9 = 3;
            bl4 = false;
            object2 = null;
            object3 = null;
            object = object5;
            bl = false;
            bl2 = false;
            string2 = null;
            kotlinx.coroutines.i.d((n0)object5, null, null, fileDownloadTaskManager$init$1, n9, null);
        } else {
            object5 = gm.i.a;
            object2 = "<init> already done";
            ((gm.i)object5).f((String)object4, (String)object2);
        }
    }

    public final void l() {
        b b9 = new b();
        b9.invoke();
    }
}

