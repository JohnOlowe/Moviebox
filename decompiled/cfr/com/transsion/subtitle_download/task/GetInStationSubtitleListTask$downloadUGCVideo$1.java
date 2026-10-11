/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask$downloadUGCVideo$1$2$1;
import com.transsion.subtitle_download.utils.b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import vg.a;

final class GetInStationSubtitleListTask$downloadUGCVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $idType;
    final /* synthetic */ String $ops;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ Function1 $resultCallback;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $ugcVideoId;
    final /* synthetic */ String $videoResourceId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    GetInStationSubtitleListTask$downloadUGCVideo$1(String string2, String string3, String string4, String string5, String string6, String string7, Function1 function1, String string8, Continuation continuation) {
        this.$ugcVideoId = string2;
        this.$videoResourceId = string3;
        this.$idType = string4;
        this.$subjectId = string5;
        this.$resourceId = string6;
        this.$collectionId = string7;
        this.$resultCallback = function1;
        this.$ops = string8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$ugcVideoId;
        String string3 = this.$videoResourceId;
        String string4 = this.$idType;
        String string5 = this.$subjectId;
        String string6 = this.$resourceId;
        String string7 = this.$collectionId;
        Function1 function1 = this.$resultCallback;
        String string8 = this.$ops;
        GetInStationSubtitleListTask$downloadUGCVideo$1 getInStationSubtitleListTask$downloadUGCVideo$1 = new GetInStationSubtitleListTask$downloadUGCVideo$1(string2, string3, string4, string5, string6, string7, function1, string8, continuation);
        getInStationSubtitleListTask$downloadUGCVideo$1.L$0 = object;
        return getInStationSubtitleListTask$downloadUGCVideo$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GetInStationSubtitleListTask$downloadUGCVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GetInStationSubtitleListTask$downloadUGCVideo$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block25: {
            block26: {
                var2_2 = this;
                var3_3 = IntrinsicsKt.f();
                var4_4 = this.label;
                var5_5 = " -- idType = ";
                var6_6 = " -- collectionId = ";
                var7_7 = " -- ugcVideoId = ";
                var8_8 = " -- videoResourceId = ";
                var9_9 = " -- resourceId = ";
                var10_10 = " --> downloadUGCVideo() --> \u8bf7\u6c42\u63a5\u53e3\u83b7\u53d6\u5b57\u5e55\u5217\u8868\u5e76\u8fdb\u884c\u5904\u7406 --> subjectId = ";
                var11_11 = 3;
                var12_12 = 2;
                var13_13 = 1;
                if (var4_4 != 0) {
                    if (var4_4 != var13_13) {
                        if (var4_4 != var12_12) {
                            if (var4_4 == var11_11) {
                                ResultKt.b(var1_1);
                                return Unit.a;
                            }
                            var14_14 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var14_14;
                        }
                        try {
                            ResultKt.b(var1_1);
                        }
                        finally {
                            var15_21 = var9_9;
                            var16_22 = var8_8;
                            var17_23 /* !! */  = var7_7;
                            var18_24 = var6_6;
                            var19_25 = var5_5;
                            var20_26 = var3_3;
                            var3_3 = var10_10;
                            break block25;
                        }
                    }
                    var14_16 = (String)this.L$7;
                    var20_26 = (Function1)this.L$6;
                    var21_27 = (String)this.L$5;
                    var22_28 = (String)this.L$4;
                    var23_29 = (String)this.L$3;
                    var24_30 = (String)this.L$2;
                    var25_31 = (String)this.L$1;
                    var26_32 = (String)this.L$0;
                    ResultKt.b(var1_1);
                    var27_33 = var14_16;
                    var14_16 = var24_30;
                    var24_30 = var23_29;
                    var23_29 = var22_28;
                    var22_28 = var20_26;
                    var20_26 = var1_1;
                    var28_34 = var26_32;
                    var26_32 = var21_27;
                    var21_27 = var28_34;
                    break block26;
                }
                ResultKt.b(var1_1);
                var14_16 = (n0)this.L$0;
                var14_16 = this.$ugcVideoId;
                var26_32 = this.$videoResourceId;
                var25_31 = this.$idType;
                var24_30 = this.$subjectId;
                var23_29 = this.$resourceId;
                var22_28 = this.$collectionId;
                var21_27 = this.$resultCallback;
                var20_26 = this.$ops;
                try {
                    var29_35 = Result.Companion;
                    var29_35 = GetInStationSubtitleListTask.a;
                    var29_35 = GetInStationSubtitleListTask.c((GetInStationSubtitleListTask)var29_35);
                    var30_36 = a.a;
                    var30_36 = var30_36.a();
                    this.L$0 = var14_16;
                    this.L$1 = var26_32;
                    this.L$2 = var25_31;
                    this.L$3 = var24_30;
                    this.L$4 = var23_29;
                    this.L$5 = var22_28;
                    this.L$6 = var21_27;
                    this.L$7 = var20_26;
                    var1_1 = var20_26;
                    this.label = var13_13 = 1;
                    var27_33 = var20_26;
                    var20_26 = var29_35;
                    var29_35 = var21_27;
                    var21_27 = var14_16;
                    var31_37 = var22_28;
                    var22_28 = var26_32;
                    var32_38 = var23_29;
                    var23_29 = var25_31;
                    var33_39 = var24_30;
                    var1_1 = var26_32;
                    var11_11 = 0;
                    var26_32 = null;
                    var24_30 = var30_36;
                    var34_40 = var25_31;
                    var25_31 = this;
                    var20_26 = var20_26.a((String)var14_16, (String)var22_28, var23_29, (String)var30_36, this);
                    if (var20_26 == var3_3) {
                        return var3_3;
                    }
                    var25_31 = var22_28;
                    var24_30 = var33_39;
                    var14_16 = var23_29;
                    var22_28 = var29_35;
                    var26_32 = var31_37;
                    var23_29 = var32_38;
                }
                catch (Throwable var14_15) {}
            }
            var20_26 = (BaseDto)var20_26;
            var34_40 = var3_3;
            var3_3 = b.a;
            var29_35 = GetInStationSubtitleListTask.a;
            var1_1 = var22_28;
            var22_28 = GetInStationSubtitleListTask.d((GetInStationSubtitleListTask)var29_35);
            var2_2 = new StringBuilder();
            var2_2.append((String)var22_28);
            var2_2.append((String)var10_10);
            var2_2.append((String)var24_30);
            var2_2.append((String)var9_9);
            var2_2.append(var23_29);
            var2_2.append((String)var8_8);
            var2_2.append((String)var25_31);
            var2_2.append((String)var7_7);
            var2_2.append((String)var21_27);
            var2_2.append((String)var6_6);
            var2_2.append((String)var26_32);
            var2_2.append((String)var5_5);
            var2_2.append((String)var14_16);
            var14_16 = " --> subtitles = ";
            var2_2.append((String)var14_16);
            var2_2.append(var20_26);
            var14_16 = var2_2.toString();
            var3_3.a((String)var14_16);
            var3_3 = null;
            var2_2 = this;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.label = var4_4 = 2;
            var12_12 = 0;
            var25_31 = null;
            var4_4 = 4;
            var33_39 = null;
            var30_36 = null;
            var22_28 = var20_26;
            var20_26 = var29_35;
            var29_35 = var21_27;
            var21_27 = var22_28;
            var22_28 = var1_1;
            var31_37 = var26_32;
            var11_11 = var4_4;
            var3_3 = var10_10;
            var10_10 = null;
            var15_21 = var9_9;
            var9_9 = null;
            var16_22 = var8_8;
            var8_8 = var29_35;
            var17_23 /* !! */  = var7_7;
            var7_7 = var26_32;
            var18_24 = var6_6;
            var6_6 = var27_33;
            var19_25 = var5_5;
            var5_5 = this;
            var14_16 = GetInStationSubtitleListTask.b((GetInStationSubtitleListTask)var20_26, (BaseDto)var21_27, (Function1)var1_1, var23_29, (String)var24_30, null, var4_4, 0, 0, (String)var29_35, (String)var26_32, (String)var27_33, this);
            var20_26 = var34_40;
            if (var14_16 != var34_40) break block25;
            return var34_40;
        }
        var14_16 = Unit.a;
        var14_16 = Result.constructor-impl(var14_16);
        return var14_16;
        ** finally { 
lbl195:
        // 2 sources

        while (true) {
            var21_27 = var2_2.$subjectId;
            var22_28 = var2_2.$resourceId;
            var23_29 = var2_2.$videoResourceId;
            var24_30 = var2_2.$ugcVideoId;
            var25_31 = var2_2.$collectionId;
            var26_32 = var2_2.$idType;
            var10_10 = var2_2.$resultCallback;
            if ((var14_16 = Result.exceptionOrNull-impl(var14_16)) == null) {
                return Unit.a;
            }
            var9_9 = b.a;
            var8_8 = GetInStationSubtitleListTask.d(GetInStationSubtitleListTask.a);
            var7_7 = new StringBuilder();
            var7_7.append((String)var8_8);
            var7_7.append((String)var3_3);
            var7_7.append((String)var21_27);
            var21_27 = var15_21;
            var7_7.append((String)var15_21);
            var7_7.append((String)var22_28);
            var21_27 = var16_22;
            var7_7.append(var16_22);
            var7_7.append(var23_29);
            var21_27 = var17_23 /* !! */ ;
            var7_7.append(var17_23 /* !! */ );
            var7_7.append((String)var24_30);
            var21_27 = var18_24;
            var7_7.append(var18_24);
            var7_7.append((String)var25_31);
            var21_27 = var19_25;
            var7_7.append(var19_25);
            var7_7.append((String)var26_32);
            var7_7.append(" - --> \u8bf7\u6c42\u63a5\u53e3\u53d1\u751f\u5f02\u5e38 --> Throwable.it = ");
            var7_7.append(var14_16);
            var14_16 = var7_7.toString();
            var9_9.b((String)var14_16);
            var14_16 = y0.c();
            var22_28 = null;
            var21_27 = new GetInStationSubtitleListTask$downloadUGCVideo$1$2$1((Function1)var10_10, null);
            var2_2.L$0 = null;
            var2_2.L$1 = null;
            var2_2.L$2 = null;
            var2_2.L$3 = null;
            var2_2.L$4 = null;
            var2_2.L$5 = null;
            var2_2.L$6 = null;
            var2_2.L$7 = null;
            var2_2.label = var35_41 = 3;
            var14_16 = i.g((CoroutineContext)var14_16, (Function2)var21_27, (Continuation)var2_2);
            if (var14_16 != var20_26) return Unit.a;
            return var20_26;
        }
        catch (Throwable var14_18) lbl-1000:
        // 2 sources

        {
            while (true) {
                var20_26 = var34_40;
                break;
            }
        }
lbl-1000:
        // 2 sources

        {
            while (true) {
                var3_3 = var10_10;
                var15_21 = var9_9;
                var16_22 = var8_8;
                var17_23 /* !! */  = var7_7;
                var18_24 = var6_6;
                var19_25 = var5_5;
                ** continue;
                break;
            }
        }
        catch (Throwable var14_20) {
            var2_2 = this;
            ** GOTO lbl-1000
        }
        catch (Throwable var14_19) {}
        ** while (true)
        var21_27 = Result.Companion;
        var14_16 = Result.constructor-impl(ResultKt.a((Throwable)var14_16));
        ** while (true)
    }
}

