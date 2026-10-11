/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.bean.SubtitleItem;
import com.transsion.subtitle_download.bean.SubtitleListBean;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$1;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$1;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$2$2;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$disposeResponse$3$1;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$1;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$download$2;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$saveAdnDownload$1;
import com.transsion.subtitle_download.task.c;
import com.transsion.subtitle_download.task.p;
import com.transsion.subtitle_download.utils.ObserveNetworkState;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.d;
import com.transsion.subtitle_download.utils.e;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ku.a;
import nh.m;

public final class GetInStationSubtitleListTask {
    public static final GetInStationSubtitleListTask a;
    private static final Lazy b;

    static {
        Object object = new GetInStationSubtitleListTask();
        a = object;
        object = new c();
        b = LazyKt.b((Function0)object);
    }

    private GetInStationSubtitleListTask() {
    }

    public static /* synthetic */ a a() {
        return GetInStationSubtitleListTask.f();
    }

    public static final /* synthetic */ Object b(GetInStationSubtitleListTask getInStationSubtitleListTask, BaseDto baseDto, Function1 function1, String string2, String string3, String string4, int n8, int n9, int n10, String string5, String string6, String string7, Continuation continuation) {
        return getInStationSubtitleListTask.g(baseDto, function1, string2, string3, string4, n8, n9, n10, string5, string6, string7, continuation);
    }

    public static final /* synthetic */ a c(GetInStationSubtitleListTask getInStationSubtitleListTask) {
        return getInStationSubtitleListTask.k();
    }

    public static final /* synthetic */ String d(GetInStationSubtitleListTask getInStationSubtitleListTask) {
        return getInStationSubtitleListTask.l();
    }

    public static final /* synthetic */ Object e(GetInStationSubtitleListTask getInStationSubtitleListTask, String string2, String string3, String string4, int n8, int n9, int n10, SubtitleItem subtitleItem, boolean bl, String string5, String string6, String string7, Continuation continuation) {
        return getInStationSubtitleListTask.o(string2, string3, string4, n8, n9, n10, subtitleItem, bl, string5, string6, string7, continuation);
    }

    private static final a f() {
        return (a)zg.c.e.a().h(a.class);
    }

    /*
     * Unable to fully structure code
     */
    private final Object g(BaseDto var1_1, Function1 var2_2, String var3_3, String var4_4, String var5_5, int var6_6, int var7_7, int var8_8, String var9_9, String var10_10, String var11_11, Continuation var12_12) {
        block45: {
            block34: {
                block37: {
                    block41: {
                        block39: {
                            block40: {
                                block35: {
                                    block36: {
                                        block38: {
                                            var13_13 = this;
                                            var14_14 = var2_2;
                                            var15_15 = var3_3;
                                            var16_16 = var4_4;
                                            var17_17 = var12_12;
                                            var18_18 = var12_12 instanceof GetInStationSubtitleListTask$disposeResponse$1;
                                            if (var18_18 == 0) ** GOTO lbl-1000
                                            var19_19 = var12_12;
                                            var19_19 = (GetInStationSubtitleListTask$disposeResponse$1)var12_12;
                                            var20_20 = var19_19.label;
                                            var21_21 = -1 << -1;
                                            var22_22 = var20_20 & var21_21;
                                            if (var22_22 != 0) {
                                                var19_19.label = var20_20 -= var21_21;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var19_19 = new GetInStationSubtitleListTask$disposeResponse$1((GetInStationSubtitleListTask)var13_13, (Continuation)var17_17);
                                            }
                                            var17_17 = var19_19.result;
                                            var23_23 = IntrinsicsKt.f();
                                            var21_21 = var19_19.label;
                                            var24_24 = "getApp(...)";
                                            var25_25 = "toUpperCase(...)";
                                            switch (var21_21) {
                                                default: {
                                                    var14_14 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    throw var14_14;
                                                }
                                                case 6: {
                                                    var14_14 = (GetInStationSubtitleListTask)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var26_26 = var14_14;
                                                    var14_14 = var13_13;
                                                    var13_13 = var26_26;
                                                    break block34;
                                                }
                                                case 5: {
                                                    var27_28 = var19_19.I$2;
                                                    var28_30 = var19_19.I$1;
                                                    var29_31 = var19_19.I$0;
                                                    var30_32 = (Iterator)var19_19.L$8;
                                                    var24_24 = (Ref$BooleanRef)var19_19.L$7;
                                                    var31_34 = (List)var19_19.L$6;
                                                    var32_35 = (Ref$BooleanRef)var19_19.L$5;
                                                    var33_36 = (String)var19_19.L$4;
                                                    var34_37 = (String)var19_19.L$3;
                                                    var35_39 = (String)var19_19.L$2;
                                                    var36_40 = (String)var19_19.L$1;
                                                    var37_41 = var27_28;
                                                    var14_14 = (Function1)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var13_13 = var17_17;
                                                    var2_2 = var25_25;
                                                    var38_42 = var28_30;
                                                    var15_15 = var23_23;
                                                    var23_23 = var19_19;
                                                    var18_18 = var29_31;
                                                    var16_16 = var14_14;
                                                    ** GOTO lbl449
                                                }
                                                case 4: {
                                                    var27_28 = var19_19.I$2;
                                                    var28_30 = var19_19.I$1;
                                                    var29_31 = var19_19.I$0;
                                                    var30_32 = (Iterator)var19_19.L$9;
                                                    var34_37 = (Ref$BooleanRef)var19_19.L$8;
                                                    var24_24 = (Ref$BooleanRef)var19_19.L$7;
                                                    var35_39 = (String)var19_19.L$6;
                                                    var36_40 = (String)var19_19.L$5;
                                                    var31_34 = (String)var19_19.L$4;
                                                    var32_35 = (String)var19_19.L$3;
                                                    var33_36 = (String)var19_19.L$2;
                                                    var37_41 = var27_28;
                                                    var2_2 = (String)var19_19.L$1;
                                                    var14_14 = (Function1)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var39_43 = var2_2;
                                                    var13_13 = var30_32;
                                                    var21_21 = var27_28;
                                                    var26_27 = var23_23;
                                                    var20_20 = var28_30;
                                                    var15_15 = var23_23;
                                                    ** GOTO lbl320
                                                }
                                                case 3: {
                                                    var27_28 = var19_19.I$2;
                                                    var28_30 = var19_19.I$1;
                                                    var29_31 = var19_19.I$0;
                                                    var30_32 = (List)var19_19.L$7;
                                                    var34_37 = (String)var19_19.L$6;
                                                    var35_39 = (String)var19_19.L$5;
                                                    var36_40 = (String)var19_19.L$4;
                                                    var31_34 = (String)var19_19.L$3;
                                                    var32_35 = (String)var19_19.L$2;
                                                    var33_36 = (String)var19_19.L$1;
                                                    var37_41 = var27_28;
                                                    var14_14 = (Function1)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var39_43 = var25_25;
                                                    var13_13 = var32_35;
                                                    var32_35 = var30_32;
                                                    var21_21 = var27_28;
                                                    break block35;
                                                }
                                                case 2: {
                                                    var27_28 = var19_19.I$2;
                                                    var28_30 = var19_19.I$1;
                                                    var29_31 = var19_19.I$0;
                                                    var30_32 = (List)var19_19.L$7;
                                                    var34_37 = (String)var19_19.L$6;
                                                    var35_39 = (String)var19_19.L$5;
                                                    var36_40 = (String)var19_19.L$4;
                                                    var31_34 = (String)var19_19.L$3;
                                                    var32_35 = (String)var19_19.L$2;
                                                    var33_36 = (String)var19_19.L$1;
                                                    var37_41 = var27_28;
                                                    var14_14 = (Function1)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var38_42 = var28_30;
                                                    var28_30 = var29_31;
                                                    var16_16 = var32_35;
                                                    var32_35 = var30_32;
                                                    var21_21 = var27_28;
                                                    var26_27 = var31_34;
                                                    var31_34 = var35_39;
                                                    var35_39 = var26_27;
                                                    break block36;
                                                }
                                                case 1: {
                                                    var14_14 = (String)var19_19.L$1;
                                                    var15_15 = (String)var19_19.L$0;
                                                    ResultKt.b(var17_17);
                                                    var16_16 = var14_14;
                                                    break;
                                                }
                                                case 0: {
                                                    ResultKt.b(var17_17);
                                                    var17_17 = (SubtitleListBean)var1_1.getData();
                                                    if (var17_17 != null) {
                                                        var17_17 = var17_17.getExtSubtitle();
                                                    } else {
                                                        var38_42 = 0;
                                                        var17_17 = null;
                                                    }
                                                    super.q((List)var17_17);
                                                    if (var17_17 == null) break block37;
                                                    var21_21 = (int)var17_17.isEmpty();
                                                    if (var21_21 != 0) {
                                                        var17_17 = y0.c();
                                                        var22_22 = 0;
                                                        var34_38 = null;
                                                        var30_33 = new GetInStationSubtitleListTask$disposeResponse$2$1((Function1)var14_14, null);
                                                        var19_19.L$0 = var15_15;
                                                        var19_19.L$1 = var16_16;
                                                        var19_19.label = var27_29 = 1;
                                                        var14_14 = i.g((CoroutineContext)var17_17, var30_33, (Continuation)var19_19);
                                                        if (var14_14 != var23_23) break;
                                                        return var23_23;
                                                    }
                                                    break block38;
                                                }
                                            }
                                            var14_14 = com.transsion.subtitle_download.utils.b.a;
                                            var17_17 = GetInStationSubtitleListTask.a.l();
                                            var19_19 = new StringBuilder();
                                            var19_19.append((String)var17_17);
                                            var19_19.append(" --> disposeResponse() --> subtitleItemList.isEmpty() == true -- \u5f53\u524d\u8d44\u6e90\u6ca1\u6709\u5bf9\u5e94\u7684\u5b57\u5e55\u8d44\u6e90 --> resourceId = ");
                                            var19_19.append((String)var15_15);
                                            var19_19.append(" -- subjectId = ");
                                            var19_19.append((String)var16_16);
                                            var15_15 = var19_19.toString();
                                            var14_14.c((String)var15_15);
                                            return Unit.a;
                                        }
                                        var30_32 = y0.c();
                                        var40_44 = 0;
                                        var34_37 = new GetInStationSubtitleListTask$disposeResponse$2$2((Function1)var14_14, null);
                                        var19_19.L$0 = var14_14;
                                        var19_19.L$1 = var15_15;
                                        var19_19.L$2 = var16_16;
                                        var35_39 = var5_5;
                                        var19_19.L$3 = var5_5;
                                        var36_40 = var9_9;
                                        var19_19.L$4 = var9_9;
                                        var31_34 = var10_10;
                                        var19_19.L$5 = var10_10;
                                        var32_35 = var11_11;
                                        var19_19.L$6 = var11_11;
                                        var19_19.L$7 = var17_17;
                                        var19_19.I$0 = var6_6;
                                        var28_30 = var7_7;
                                        var19_19.I$1 = var7_7;
                                        var28_30 = var8_8;
                                        var19_19.I$2 = var8_8;
                                        var19_19.label = var28_30 = 2;
                                        var15_15 = i.g((CoroutineContext)var30_32, (Function2)var34_37, (Continuation)var19_19);
                                        if (var15_15 == var23_23) {
                                            return var23_23;
                                        }
                                        var21_21 = var8_8;
                                        var34_37 = var11_11;
                                        var28_30 = var6_6;
                                        var33_36 = var3_3;
                                        var32_35 = var17_17;
                                        var38_42 = var7_7;
                                    }
                                    var13_13 = SubtitleDownloadDatabase.p;
                                    var39_43 = var25_25;
                                    var25_25 = Utils.a();
                                    Intrinsics.g(var25_25, (String)var24_24);
                                    var13_13 = var13_13.b((Context)var25_25).l0();
                                    var25_25 = var33_36 == null ? "" : var33_36;
                                    var19_19.L$0 = var14_14;
                                    var19_19.L$1 = var33_36;
                                    var19_19.L$2 = var16_16;
                                    var19_19.L$3 = var35_39;
                                    var19_19.L$4 = var36_40;
                                    var19_19.L$5 = var31_34;
                                    var19_19.L$6 = var34_37;
                                    var19_19.L$7 = var32_35;
                                    var19_19.I$0 = var28_30;
                                    var19_19.I$1 = var38_42;
                                    var19_19.I$2 = var21_21;
                                    var1_1 = var14_14;
                                    var19_19.label = var27_28 = 3;
                                    var13_13 = var13_13.a((String)var25_25, (Continuation)var19_19);
                                    if (var13_13 == var23_23) {
                                        return var23_23;
                                    }
                                    var17_17 = var13_13;
                                    var13_13 = var16_16;
                                    var29_31 = var28_30;
                                    var28_30 = var38_42;
                                    var41_45 = var31_34;
                                    var31_34 = var35_39;
                                    var35_39 = var41_45;
                                }
                                var17_17 = (List)var17_17;
                                var25_25 = new Ref$BooleanRef();
                                var1_1 = var13_13;
                                if (var17_17 == null) break block39;
                                var42_46 = var17_17.isEmpty();
                                var2_2 = var14_14;
                                var27_28 = 1;
                                if (var42_46 != var27_28) break block40;
                                var13_13 = com.transsion.subtitle_download.utils.b.a;
                                var14_14 = GetInStationSubtitleListTask.a.l();
                                var38_42 = var32_35.size();
                                var24_24 = e.a.f();
                                var43_47 = var28_30;
                                var15_15 = new StringBuilder();
                                var15_15.append((String)var14_14);
                                var15_15.append(" --> disposeResponse() --> \u6570\u636e\u5e93\u8fd8\u6ca1\u6709\u5bf9\u5e94\u7684\u6570\u636e --> \u5168\u90e8\u4fdd\u5b58 --> \u4e0b\u8f7d\u5bf9\u5e94\u7cfb\u7edf\u8bed\u8a00\u7684\u5b57\u5e55 -- subtitleItemList.size = ");
                                var15_15.append(var38_42);
                                var15_15.append(" -- getSystemLanguage = ");
                                var15_15.append((String)var24_24);
                                var14_14 = var15_15.toString();
                                var13_13.a((String)var14_14);
                                var13_13 = new Ref$BooleanRef();
                                var27_28 = 1;
                                var13_13.element = var27_28;
                                var14_14 = ((Iterable)var32_35).iterator();
                                var17_17 = var1_1;
                                var24_24 = var25_25;
                                var32_35 = var31_34;
                                var31_34 = var36_40;
                                var36_40 = var35_39;
                                var35_39 = var34_37;
                                var34_37 = var13_13;
                                var13_13 = var14_14;
                                var14_14 = var2_2;
                                while (var44_49 = var13_13.hasNext()) {
                                    var45_51 = var25_25 = var13_13.next();
                                    var45_51 = (SubtitleItem)var25_25;
                                    var25_25 = var45_51.getLanAbbr();
                                    var46_52 = var23_23;
                                    if (var25_25 != null) {
                                        var23_23 = Locale.ROOT;
                                        var23_23 = var25_25.toUpperCase((Locale)var23_23);
                                        var25_25 = var39_43;
                                        Intrinsics.g(var23_23, (String)var39_43);
                                    } else {
                                        var25_25 = var39_43;
                                        var20_20 = 0;
                                        var23_23 = null;
                                    }
                                    var39_43 = e.a;
                                    var37_41 = var21_21;
                                    var30_32 = var39_43.f();
                                    var47_54 = var28_30;
                                    var15_15 = Locale.ROOT;
                                    var15_15 = var30_32.toUpperCase((Locale)var15_15);
                                    Intrinsics.g(var15_15, (String)var25_25);
                                    var28_30 = (int)TextUtils.equals(var23_23, (CharSequence)var15_15);
                                    if (var28_30 != 0) {
                                        var28_30 = 0;
                                        var15_15 = null;
                                        var34_37.element = false;
                                    }
                                    var48_55 = GetInStationSubtitleListTask.a;
                                    var28_30 = (int)var34_37.element;
                                    var19_19.L$0 = var14_14;
                                    var19_19.L$1 = var33_36;
                                    var19_19.L$2 = var17_17;
                                    var19_19.L$3 = var32_35;
                                    var19_19.L$4 = var31_34;
                                    var19_19.L$5 = var36_40;
                                    var19_19.L$6 = var35_39;
                                    var19_19.L$7 = var24_24;
                                    var19_19.L$8 = var34_37;
                                    var19_19.L$9 = var13_13;
                                    var19_19.I$0 = var29_31;
                                    var20_20 = var47_54;
                                    var19_19.I$1 = var47_54;
                                    var21_21 = var37_41;
                                    var19_19.I$2 = var37_41;
                                    var1_1 = var13_13;
                                    var19_19.label = var42_46 = 4;
                                    var13_13 = var48_55.o((String)var17_17, (String)var33_36, (String)var32_35, var29_31, var47_54, var37_41, (SubtitleItem)var45_51, (boolean)var28_30, (String)var31_34, (String)var36_40, (String)var35_39, (Continuation)var19_19);
                                    var15_15 = var46_52;
                                    if (var13_13 == var46_52) {
                                        return var46_52;
                                    }
                                    var39_43 = var33_36;
                                    var33_36 = var17_17;
                                    var17_17 = var13_13;
                                    var13_13 = var1_1;
lbl320:
                                    // 2 sources

                                    var17_17 = (Boolean)var17_17;
                                    var38_42 = (int)var17_17.booleanValue();
                                    if (var38_42 != 0) {
                                        var38_42 = 1;
                                        var24_24.element = var38_42;
                                    }
                                    var17_17 = var33_36;
                                    var33_36 = var39_43;
                                    var39_43 = var25_25;
                                    var23_23 = var15_15;
                                    var28_30 = var20_20;
                                }
                                break block41;
                            }
lbl333:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                        var2_2 = var14_14;
                        ** while (true)
                        var43_48 = var28_30;
                        var15_15 = var23_23;
                        var13_13 = var39_43;
                        var14_14 = com.transsion.subtitle_download.utils.b.a;
                        var23_23 = GetInStationSubtitleListTask.a.l();
                        var35_39 = new StringBuilder();
                        var35_39.append((String)var23_23);
                        var35_39.append(" --> disposeResponse() --> \u83b7\u53d6\u5230\u4e86\u5b57\u5e55\u5217\u8868\uff0c\u5bf9\u6bd4\u672c\u5730\u6570\u636e\u5e93\uff0c\u589e\u91cf\u66f4\u65b0 --> \u6570\u636e\u5e93\u6709\u6570\u636e\u4e86\uff0c\u589e\u91cf\u66f4\u65b0");
                        var23_23 = var35_39.toString();
                        var14_14.a((String)var23_23);
                        if (var17_17 != null) {
                            var14_14 = var17_17.iterator();
                            while ((var20_20 = (int)var14_14.hasNext()) != 0) {
                                var23_23 = (SubtitleDownloadTable)var14_14.next();
                                var40_44 = var23_23.getResourceStreamType();
                                if (var40_44 != var29_31 || (var40_44 = (int)var23_23.isDownloaded()) != 0 && (var40_44 = (int)var23_23.isInner()) == 0 || (var49_57 = super.n((String)(var36_40 = var23_23.getId()), (List)var32_35)) || !(var49_57 = (var36_40 = m.a).e())) continue;
                                var36_40 = e.a;
                                var4_4 = var14_14;
                                var14_14 = var23_23.getPath();
                                var36_40.b((String)var14_14);
                                var14_14 = SubtitleDownloadDatabase.p;
                                var36_40 = Utils.a();
                                Intrinsics.g(var36_40, (String)var24_24);
                                var14_14.b((Context)var36_40).l0().g((SubtitleDownloadTable)var23_23);
                                var14_14 = com.transsion.subtitle_download.utils.b.a;
                                var35_39 = super.l();
                                var36_40 = new StringBuilder();
                                var36_40.append((String)var35_39);
                                var35_39 = " --> disposeResponse() --> delete(dbItem) --> \u5220\u9664\u65e0\u6548\u5b57\u5e55\u6570\u636e&\u8d44\u6e90\u6587\u4ef6\u6210\u529f --> it = ";
                                var36_40.append((String)var35_39);
                                var36_40.append(var23_23);
                                var23_23 = var36_40.toString();
                                var14_14.a((String)var23_23);
                                var14_14 = var4_4;
                            }
                        }
                        var14_14 = new Ref$BooleanRef();
                        var20_20 = 1;
                        var14_14.element = var20_20;
                        var23_23 = ((Iterable)var32_35).iterator();
                        var35_39 = var1_1;
                        var24_24 = var14_14;
                        var27_28 = var21_21;
                        var32_35 = var25_25;
                        var36_40 = var33_36;
                        var30_32 = var23_23;
                        var33_36 = var34_37;
                        var34_37 = var31_34;
                        var31_34 = var17_17;
                        var23_23 = var19_19;
                        var38_42 = var43_48;
                        var18_18 = var29_31;
                        var16_16 = var2_2;
                        while (var44_50 = var30_32.hasNext()) {
                            block44: {
                                block43: {
                                    block42: {
                                        var50_58 = var25_25 = var30_32.next();
                                        var50_58 = (SubtitleItem)var25_25;
                                        var25_25 = var50_58.getLanAbbr();
                                        var1_1 = var15_15;
                                        if (var25_25 != null) {
                                            var15_15 = Locale.ROOT;
                                            var15_15 = var25_25.toUpperCase((Locale)var15_15);
                                            Intrinsics.g(var15_15, (String)var13_13);
                                        } else {
                                            var28_30 = 0;
                                            var15_15 = null;
                                        }
                                        var25_25 = e.a.f();
                                        var51_59 = var27_28;
                                        var14_14 = Locale.ROOT;
                                        var14_14 = var25_25.toUpperCase((Locale)var14_14);
                                        Intrinsics.g(var14_14, (String)var13_13);
                                        var27_28 = (int)TextUtils.equals((CharSequence)var15_15, (CharSequence)var14_14);
                                        if (var27_28 != 0) {
                                            var27_28 = 0;
                                            var14_14 = null;
                                            var24_24.element = false;
                                        } else {
                                            var27_28 = 0;
                                            var14_14 = null;
                                        }
                                        var15_15 = GetInStationSubtitleListTask.a;
                                        var25_25 = var50_58.getId();
                                        var44_50 = super.m((String)var25_25, var18_18, (List)var31_34);
                                        if (!var44_50) {
                                            var44_50 = var24_24.element;
                                            var23_23.L$0 = var16_16;
                                            var23_23.L$1 = var36_40;
                                            var23_23.L$2 = var35_39;
                                            var23_23.L$3 = var34_37;
                                            var23_23.L$4 = var33_36;
                                            var23_23.L$5 = var32_35;
                                            var23_23.L$6 = var31_34;
                                            var23_23.L$7 = var24_24;
                                            var23_23.L$8 = var30_32;
                                            var23_23.I$0 = var18_18;
                                            var23_23.I$1 = var38_42;
                                            var27_28 = var51_59;
                                            var23_23.I$2 = var51_59;
                                            var2_2 = var13_13;
                                            var23_23.label = var42_46 = 5;
                                            var52_60 = 768;
                                            var46_53 = null;
                                            var39_43 = var15_15;
                                            var48_56 = var35_39;
                                            var13_13 = GetInStationSubtitleListTask.p(var15_15, (String)var35_39, (String)var36_40, (String)var34_37, var18_18, var38_42, var51_59, (SubtitleItem)var50_58, var44_50, null, null, (String)var33_36, (Continuation)var23_23, var52_60, null);
                                            var15_15 = var1_1;
                                            if (var13_13 == var1_1) {
                                                return var1_1;
                                            } else {
                                                ** GOTO lbl449
                                            }
                                        }
                                        break block42;
lbl449:
                                        // 3 sources

                                        var13_13 = (Boolean)var13_13;
                                        var42_46 = var13_13.booleanValue();
                                        if (var42_46 == 0) break block43;
                                        var42_46 = 1;
                                        var32_35.element = var42_46;
                                        break block44;
                                    }
                                    var15_15 = var1_1;
                                    var27_28 = var51_59;
                                    var2_2 = var13_13;
                                }
                                var42_46 = 1;
                            }
                            var13_13 = var2_2;
                        }
                        var24_24 = var32_35;
                    }
                    if ((var42_46 = (int)var24_24.element) == 0) {
                        var13_13 = com.transsion.subtitle_download.utils.b.a;
                        var14_14 = GetInStationSubtitleListTask.a;
                        var15_15 = super.l();
                        var16_16 = new StringBuilder();
                        var16_16.append((String)var15_15);
                        var16_16.append(" --> disposeResponse() --> \u672c\u6b21\u6ca1\u6709\u751f\u6210\u65b0\u7684\u5b57\u5e55\u4e0b\u8f7d\u4efb\u52a1");
                        var15_15 = var16_16.toString();
                        var13_13.a((String)var15_15);
                        var13_13 = ObserveNetworkState.a;
                        var14_14 = super.l();
                        var15_15 = new StringBuilder();
                        var15_15.append((String)var14_14);
                        var15_15.append(" --> disposeResponse()");
                        var14_14 = var15_15.toString();
                        var13_13.c((String)var14_14);
                    }
                    var14_14 = this;
                    break block45;
                }
                var15_15 = var23_23;
                var13_13 = y0.c();
                var17_17 = null;
                var16_16 = new GetInStationSubtitleListTask$disposeResponse$3$1((Function1)var14_14, null);
                var14_14 = this;
                var19_19.L$0 = this;
                var19_19.L$1 = null;
                var19_19.L$2 = null;
                var19_19.L$3 = null;
                var19_19.L$4 = null;
                var19_19.L$5 = null;
                var19_19.L$6 = null;
                var19_19.L$7 = null;
                var19_19.L$8 = null;
                var19_19.L$9 = null;
                var19_19.label = var38_42 = 6;
                if ((var13_13 = i.g((CoroutineContext)var13_13, (Function2)var16_16, (Continuation)var19_19)) == var23_23) {
                    return var23_23;
                }
                var13_13 = this;
            }
            var15_15 = com.transsion.subtitle_download.utils.b.a;
            var13_13 = super.l();
            var16_16 = new StringBuilder();
            var16_16.append((String)var13_13);
            var16_16.append(" --> disposeResponse() --> subtitles.data?.extSubtitle == null -- \u5f53\u524d\u8d44\u6e90\u6ca1\u6709\u5bf9\u5e94\u7684\u5b57\u5e55\u8d44\u6e90");
            var13_13 = var16_16.toString();
            var15_15.b((String)var13_13);
        }
        return Unit.a;
    }

    private final a k() {
        return (a)b.getValue();
    }

    private final String l() {
        String string2 = GetInStationSubtitleListTask.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final boolean m(String string2, int n8, List object) {
        boolean bl = false;
        if (object != null) {
            int n9;
            object = ((Iterable)object).iterator();
            while ((n9 = object.hasNext()) != 0) {
                SubtitleDownloadTable subtitleDownloadTable = (SubtitleDownloadTable)object.next();
                String string3 = subtitleDownloadTable.getId();
                boolean bl2 = TextUtils.equals(string2, string3);
                if (!bl2 || n8 != (n9 = subtitleDownloadTable.getResourceStreamType())) continue;
                bl = true;
            }
        }
        return bl;
    }

    private final boolean n(String string2, List object) {
        boolean bl;
        object = ((Iterable)object).iterator();
        boolean bl2 = false;
        while (bl = object.hasNext()) {
            String string3 = ((SubtitleItem)object.next()).getId();
            bl = TextUtils.equals(string2, string3);
            if (!bl) continue;
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object o(String var1_1, String var2_2, String var3_3, int var4_4, int var5_5, int var6_6, SubtitleItem var7_7, boolean var8_8, String var9_9, String var10_10, String var11_11, Continuation var12_12) {
        block18: {
            block19: {
                var13_13 = var12_12;
                var14_14 = var12_12 instanceof GetInStationSubtitleListTask$saveAdnDownload$1;
                if (var14_14 == 0) ** GOTO lbl-1000
                var15_15 = var12_12;
                var15_15 = (GetInStationSubtitleListTask$saveAdnDownload$1)var12_12;
                var16_16 = var15_15.label;
                var17_17 = -1 << -1;
                var18_18 = var16_16 & var17_17;
                if (var18_18) {
                    var15_15.label = var16_16 -= var17_17;
                } else lbl-1000:
                // 2 sources

                {
                    var15_15 = new GetInStationSubtitleListTask$saveAdnDownload$1(this, (Continuation)var13_13);
                }
                var13_13 = var15_15.result;
                var19_19 = IntrinsicsKt.f();
                var18_18 = var15_15.label;
                var20_20 = true;
                if (!var18_18) break block18;
                if (var18_18 != var20_20) break block19;
                var17_17 = (int)var15_15.Z$0;
                var15_15 = (SubtitleDownloadTable)var15_15.L$0;
                ResultKt.b(var13_13);
                ** GOTO lbl54
            }
            var13_13 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var13_13;
        }
        ResultKt.b(var13_13);
        var13_13 = SubtitleDownloadDatabase.p;
        var21_21 = Utils.a();
        var22_22 = "getApp(...)";
        Intrinsics.g(var21_21, var22_22);
        var21_21 = var13_13.b((Context)var21_21).l0();
        var23_23 = var7_7.getId();
        if (var23_23 == null) {
            var23_23 = "";
        }
        if ((var21_21 = var21_21.c((String)var23_23, var4_4)) == null) {
            var24_24 = lu.a.a;
            var25_25 = var1_1;
            var26_26 = var2_2;
            var27_27 = var3_3;
            var21_21 = var24_24.b(var1_1, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var9_9, var10_10, var11_11);
            var21_21.setType((int)var20_20);
            var23_23 = Utils.a();
            Intrinsics.g(var23_23, var22_22);
            var13_13 = var13_13.b((Context)var23_23).l0();
            var15_15.L$0 = var21_21;
            var15_15.Z$0 = var8_8;
            var15_15.label = var20_20;
            var13_13 = var13_13.e((SubtitleDownloadTable)var21_21, (Continuation)var15_15);
            if (var13_13 == var19_19) {
                return var19_19;
            }
            var15_15 = var21_21;
            var17_17 = (int)var8_8;
lbl54:
            // 2 sources

            var13_13 = SubtitleDownloadManager.a;
            var13_13.q((SubtitleDownloadTable)var15_15);
            var21_21 = var15_15;
        } else {
            var17_17 = (int)var8_8;
        }
        var13_13 = d.a.b();
        var15_15 = "k_subtitle_select_lan";
        var22_22 = null;
        var13_13 = var13_13.getString((String)var15_15, null);
        var14_14 = 2;
        var23_23 = null;
        var24_24 = "toUpperCase(...)";
        if (var13_13 != null && (var28_28 = var13_13.length()) != 0) {
            var25_25 = Locale.ROOT;
            var13_13 = var13_13.toUpperCase((Locale)var25_25);
            Intrinsics.g(var13_13, (String)var24_24);
            var26_26 = var21_21.getLanAbbr();
            if (var26_26 != null) {
                var25_25 = var26_26.toUpperCase((Locale)var25_25);
                Intrinsics.g(var25_25, (String)var24_24);
            } else {
                var28_28 = 0;
                var25_25 = null;
            }
            var29_29 = Intrinsics.c(var13_13, var25_25);
            if (var29_29) {
                p.e(p.a, (SubtitleDownloadTable)var21_21, false, var14_14, null);
                return Boxing.a(var20_20);
            }
        }
        if ((var13_13 = var21_21.getLanAbbr()) != null) {
            var25_25 = Locale.ROOT;
            var13_13 = var13_13.toUpperCase((Locale)var25_25);
            Intrinsics.g(var13_13, (String)var24_24);
        } else {
            var29_29 = false;
            var13_13 = null;
        }
        var25_25 = e.a;
        var26_26 = var25_25.f();
        var27_27 = Locale.ROOT;
        var26_26 = var26_26.toUpperCase((Locale)var27_27);
        Intrinsics.g(var26_26, (String)var24_24);
        var29_29 = TextUtils.equals((CharSequence)var13_13, var26_26);
        if (var29_29) {
            var13_13 = p.a;
            p.e((p)var13_13, (SubtitleDownloadTable)var21_21, false, var14_14, null);
        } else {
            var13_13 = var21_21.getLanAbbr();
            if (var13_13 != null) {
                var13_13 = var13_13.toUpperCase((Locale)var27_27);
                Intrinsics.g(var13_13, (String)var24_24);
            } else {
                var29_29 = false;
                var13_13 = null;
            }
            var25_25 = var25_25.e().toUpperCase((Locale)var27_27);
            Intrinsics.g(var25_25, (String)var24_24);
            var29_29 = TextUtils.equals((CharSequence)var13_13, (CharSequence)var25_25);
            if (var29_29 && var17_17 != 0) {
                var13_13 = p.a;
                p.e((p)var13_13, (SubtitleDownloadTable)var21_21, false, var14_14, null);
            } else {
                var20_20 = false;
            }
        }
        return Boxing.a(var20_20);
    }

    static /* synthetic */ Object p(GetInStationSubtitleListTask getInStationSubtitleListTask, String string2, String string3, String string4, int n8, int n9, int n10, SubtitleItem subtitleItem, boolean n11, String string5, String string6, String string7, Continuation continuation, int n12, Object object) {
        int n13 = n12;
        int n14 = n12 & 0x10;
        int n15 = n14 != 0 ? 0 : n9;
        n14 = n13 & 0x20;
        int n16 = n14 != 0 ? 0 : n10;
        n14 = n13 & 0x80;
        int n17 = n14 != 0 ? (n14 = 1) : n11;
        n14 = n13 & 0x100;
        String string8 = n14 != 0 ? null : string5;
        n14 = n13 & 0x200;
        String string9 = n14 != 0 ? null : string6;
        String string10 = (n13 &= 0x400) != 0 ? null : string7;
        return getInStationSubtitleListTask.o(string2, string3, string4, n8, n15, n16, subtitleItem, n17 != 0, string8, string9, string10, continuation);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q(List object) {
        Throwable throwable2;
        block11: {
            try {
                // empty try
            }
            catch (Throwable throwable2) {
                break block11;
            }
            int n8 = -1;
            if (object != null) {
                boolean bl;
                Object object2 = object;
                object2 = (Iterable)object;
                object2 = object2.iterator();
                int n9 = 0;
                while (bl = object2.hasNext()) {
                    Object object3;
                    Object object4 = object2.next();
                    int n10 = n9 + 1;
                    if (n9 < 0) {
                        CollectionsKt.u();
                    }
                    object4 = (SubtitleItem)object4;
                    object4 = ((SubtitleItem)object4).getLanAbbr();
                    String string2 = "toUpperCase(...)";
                    if (object4 != null) {
                        object3 = Locale.ROOT;
                        object4 = ((String)object4).toUpperCase((Locale)object3);
                        Intrinsics.g(object4, string2);
                    } else {
                        bl = false;
                        object4 = null;
                    }
                    object3 = e.a;
                    object3 = ((e)object3).f();
                    Locale locale = Locale.ROOT;
                    object3 = ((String)object3).toUpperCase(locale);
                    Intrinsics.g(object3, string2);
                    bl = TextUtils.equals((CharSequence)object4, (CharSequence)object3);
                    if (bl) {
                        n8 = n9;
                    }
                    n9 = n10;
                }
            }
            if (n8 > 0 && object != null) {
                Object object5 = object.remove(n8);
                if ((object5 = (SubtitleItem)object5) != null) {
                    object.add(0, object5);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
    }

    public final void h(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        n0 n02 = o0.a(y0.b());
        GetInStationSubtitleListTask$download$2 getInStationSubtitleListTask$download$2 = new GetInStationSubtitleListTask$download$2(subtitleDownloadTable, null);
        i.d(n02, null, null, getInStationSubtitleListTask$download$2, 3, null);
    }

    public final void i(String object, String string2, String string3, int n8, int n9, int n10, String string4, String string5, String string6, int n11, Function1 function1) {
        n0 n02 = o0.a(y0.b());
        GetInStationSubtitleListTask$download$1 getInStationSubtitleListTask$download$1 = new GetInStationSubtitleListTask$download$1(n11, (String)object, string4, string3, n8, string2, n9, function1, string5, n10, string6, null);
        object = n02;
        n9 = 3;
        i.d(n02, null, null, getInStationSubtitleListTask$download$1, n9, null);
    }

    public final void j(String object, String string2, String string3, String object2, String string4, String string5, String string6, Function1 function1) {
        Intrinsics.h(string3, "videoResourceId");
        Intrinsics.h(string6, "idType");
        n0 n02 = o0.a(y0.b());
        GetInStationSubtitleListTask$downloadUGCVideo$1 getInStationSubtitleListTask$downloadUGCVideo$1 = new GetInStationSubtitleListTask$downloadUGCVideo$1((String)object2, string3, string6, (String)object, string2, string4, function1, string5, null);
        object = n02;
        object2 = getInStationSubtitleListTask$downloadUGCVideo$1;
        int n8 = 3;
        i.d(n02, null, null, getInStationSubtitleListTask$downloadUGCVideo$1, n8, null);
    }
}

