/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;

final class ShortTvViewModel$requestFirstVideo$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ ShorttvModel$UGCVideo $downloadVideo;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ Ref$ObjectRef $ugcVideo;
    final /* synthetic */ Ref$ObjectRef $ugcVideoIdMutable;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$requestFirstVideo$1$2(Ref$ObjectRef ref$ObjectRef, ShortTvViewModel shortTvViewModel, Ref$ObjectRef ref$ObjectRef2, String string2, String string3, ShorttvModel$UGCVideo shorttvModel$UGCVideo, Continuation continuation) {
        this.$ugcVideo = ref$ObjectRef;
        this.this$0 = shortTvViewModel;
        this.$ugcVideoIdMutable = ref$ObjectRef2;
        this.$collectionId = string2;
        this.$subjectId = string3;
        this.$downloadVideo = shorttvModel$UGCVideo;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$ugcVideo;
        ShortTvViewModel shortTvViewModel = this.this$0;
        Ref$ObjectRef ref$ObjectRef2 = this.$ugcVideoIdMutable;
        String string2 = this.$collectionId;
        String string3 = this.$subjectId;
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = this.$downloadVideo;
        ShortTvViewModel$requestFirstVideo$1$2 shortTvViewModel$requestFirstVideo$1$2 = new ShortTvViewModel$requestFirstVideo$1$2(ref$ObjectRef, shortTvViewModel, ref$ObjectRef2, string2, string3, shorttvModel$UGCVideo, continuation);
        shortTvViewModel$requestFirstVideo$1$2.L$0 = object;
        return shortTvViewModel$requestFirstVideo$1$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$requestFirstVideo$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$requestFirstVideo$1$2)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block33: {
            block31: {
                block34: {
                    block35: {
                        block36: {
                            var2_2 = this;
                            var3_3 = 1;
                            var4_4 = IntrinsicsKt.f();
                            var5_5 = this.label;
                            var6_6 = 3;
                            var7_7 = 2;
                            var8_8 = null;
                            if (var5_5 == 0) break block34;
                            if (var5_5 == var3_3) break block35;
                            if (var5_5 == var7_7) break block36;
                            if (var5_5 != var6_6) {
                                var14_15 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var14_15;
                            }
                            var4_4 = (ShortTvViewModel)this.L$4;
                            var9_9 = (ShorttvModel$PlayStreamItem)this.L$3;
                            var10_10 = (ShorttvModel$UGCVideo)this.L$2;
                            var11_11 = (ShortTvViewModel)this.L$1;
                            var12_12 = (Ref$ObjectRef)this.L$0;
                            try {
                                ResultKt.b(var1_1);
                                var13_13 = var12_12;
                                var12_12 = var9_9;
                                var9_9 = var1_1;
                                ** GOTO lbl-1000
                            }
                            catch (Throwable var14_14) {
                                break block31;
                            }
                        }
                        var9_9 = (Ref$ObjectRef)this.L$4;
                        var11_11 = (ShorttvModel$PlayStreamItem)this.L$3;
                        var12_12 = (ShorttvModel$UGCVideo)this.L$2;
                        var15_17 = (ShortTvViewModel)this.L$1;
                        var13_13 = (Ref$ObjectRef)this.L$0;
                        {
                            ResultKt.b(var1_1);
                            var16_18 = var15_17;
                            var15_17 = var12_12;
                            var12_12 = var11_11;
                            var11_11 = var1_1;
                            ** GOTO lbl-1000
                        }
                    }
                    var9_9 = (r0)this.L$3;
                    var12_12 = (ShorttvModel$UGCVideo)this.L$2;
                    var15_17 = (ShortTvViewModel)this.L$1;
                    var13_13 = (Ref$ObjectRef)this.L$0;
                    {
                        ResultKt.b(var1_1);
                        var8_8 = var9_9;
                        var16_18 = var15_17;
                        var9_9 = var13_13;
                        var15_17 = var12_12;
                        var12_12 = var1_1;
                        ** GOTO lbl-1000
                    }
                }
                ResultKt.b(var1_1);
                var9_9 = (n0)this.L$0;
                var17_19 = this.$ugcVideo;
                var16_18 = this.this$0;
                var18_20 = this.$ugcVideoIdMutable;
                var19_21 = this.$collectionId;
                var20_22 = this.$subjectId;
                var21_23 = this.$downloadVideo;
                {
                    var12_12 = Result.Companion;
                    var13_13 = new ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1((ShortTvViewModel)var16_18, (Ref$ObjectRef)var18_20, null);
                    var22_24 = 3;
                    var23_25 = null;
                    var15_17 = null;
                    var24_26 = null;
                    var12_12 = var9_9;
                    var25_27 = var13_13;
                    var13_13 = null;
                    var8_8 = var21_23;
                    var21_23 = var25_27;
                    var25_27 = var20_22;
                    var26_28 = var22_24;
                    var27_29 = var19_21;
                    var19_21 = null;
                    var19_21 = i.b((n0)var9_9, null, null, (Function2)var21_23, var22_24, null);
                    var28_30 = 0;
                    var12_12 = var23_25;
                    var15_17 = var18_20;
                    var13_13 = var16_18;
                    var21_23 = var27_29;
                    var18_20 = var19_21;
                    var19_21 = null;
                    var23_25 = new ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1((Ref$ObjectRef)var15_17, (ShortTvViewModel)var16_18, var27_29, var20_22, null);
                    var26_28 = 3;
                    var19_21 = null;
                    var15_17 = null;
                    var13_13 = null;
                    var12_12 = var9_9;
                    var21_23 = var23_25;
                    var9_9 = i.b((n0)var9_9, null, null, var23_25, var26_28, null);
                    this.L$0 = var17_19;
                    this.L$1 = var16_18;
                    this.L$2 = var8_8;
                    this.L$3 = var9_9;
                    this.label = var3_3;
                    var12_12 = var18_20.i(this);
                    if (var12_12 == var4_4) {
                        return var4_4;
                    }
                    var15_17 = var8_8;
                    var8_8 = var9_9;
                    var9_9 = var17_19;
                }
lbl-1000:
                // 2 sources

                {
                    var12_12 = (ShorttvModel$PlayStreamItem)var12_12;
                    var2_2.L$0 = var9_9;
                    var2_2.L$1 = var16_18;
                    var2_2.L$2 = var15_17;
                    var2_2.L$3 = var12_12;
                    var2_2.L$4 = var9_9;
                    var2_2.label = var7_7;
                    var11_11 = var8_8.i(var2_2);
                    if (var11_11 == var4_4) {
                        return var4_4;
                    }
                    var13_13 = var9_9;
                }
lbl-1000:
                // 2 sources

                {
                    var9_9.element = var11_11;
                    var9_9 = var13_13.element;
                    if (var9_9 == null) ** GOTO lbl247
                    var9_9 = var16_18.v();
                    if ((var9_9 = (Collection)var9_9) != null && (var5_5 = (int)var9_9.isEmpty()) == 0) ** GOTO lbl156
                    var9_9 = var16_18.L();
                    if (var9_9 == null) ** GOTO lbl150
                    var11_11 = var13_13.element;
                    if ((var11_11 = (ShorttvModel$UGCVideo)var11_11) != null && (var11_11 = var11_11.getBelongToCollection()) != null) {
                        var11_11 = var11_11.getCollectionId();
                    } else {
                        var7_7 = 0;
                        var11_11 = null;
                    }
                    var2_2.L$0 = var13_13;
                    var2_2.L$1 = var16_18;
                    var2_2.L$2 = var15_17;
                    var2_2.L$3 = var12_12;
                    var2_2.L$4 = var16_18;
                    var2_2.label = var6_6;
                    var9_9 = var9_9.b((String)var11_11, var2_2);
                    if (var9_9 == var4_4) {
                        return var4_4;
                    }
                    var10_10 = var15_17;
                    var4_4 = var16_18;
                    var11_11 = var16_18;
                }
lbl-1000:
                // 2 sources

                {
                    block32: {
                        block37: {
                            var9_9 = (List)var9_9;
                            if (var9_9 != null) {
                                var9_9 = (Collection)var9_9;
                                var9_9 = CollectionsKt.U0((Collection)var9_9);
                                var15_17 = var10_10;
lbl143:
                                // 2 sources

                                while (true) {
                                    var16_18 = var11_11;
                                    var4_4.f0((List)var9_9);
                                    break block32;
                                    break;
                                }
                            }
                            var16_18 = var4_4;
                            var15_17 = var10_10;
                            break block37;
lbl150:
                            // 1 sources

                            var11_11 = var16_18;
                        }
                        var4_4 = var16_18;
                        var5_5 = 0;
                        var9_9 = null;
                        ** continue;
                    }
                    var4_4 = var13_13.element;
                    Intrinsics.e(var4_4);
                    var4_4 = (ShorttvModel$UGCVideo)var4_4;
                    if (var12_12 != null) {
                        var9_9 = var12_12.getFirstImage();
                    } else {
                        var5_5 = 0;
                        var9_9 = null;
                    }
                    var4_4.overrideCoverByFirstImage((ShorttvModel$FirstImage)var9_9);
                    var4_4 = var13_13.element;
                    Intrinsics.e(var4_4);
                    var4_4 = (ShorttvModel$UGCVideo)var4_4;
                    var4_4 = var4_4.getBelongToCollection();
                    if (var4_4 != null) {
                        var9_9 = var4_4.getCollectionId();
                        var16_18.e0((String)var9_9);
                        var4_4 = var4_4.getCollectionName();
                        var16_18.d0((String)var4_4);
                    }
                    var4_4 = var13_13.element;
                    Intrinsics.e(var4_4);
                    var4_4 = (ShorttvModel$UGCVideo)var4_4;
                    var4_4 = var4_4.getBelongToCollection();
                    if (var4_4 != null && (var4_4 = var4_4.getVideoNum()) != null) {
                        var29_31 = var4_4.intValue();
                        var9_9 = var13_13.element;
                        if ((var9_9 = (ShorttvModel$UGCVideo)var9_9) != null) {
                            if (var12_12 != null) {
                                var10_10 = var12_12.getResources();
                            } else {
                                var6_6 = 0;
                                var10_10 = null;
                            }
                            var9_9.setStreams((List)var10_10);
                        }
                        var9_9 = var13_13.element;
                        if ((var9_9 = (ShorttvModel$UGCVideo)var9_9) != null) {
                            if (var15_17 != null && (var10_10 = var15_17.getPlayUrl()) != null) {
                                var8_8 = var10_10;
                            } else {
                                var10_10 = var13_13.element;
                                var8_8 = (var10_10 = (ShorttvModel$UGCVideo)var10_10) != null ? var10_10.getPlayUrl() : null;
                            }
                            var9_9.setPlayUrl((String)var8_8);
                        }
                        var9_9 = var16_18.z();
                        var10_10 = var13_13.element;
                        Intrinsics.e(var10_10);
                        var9_9.add(var10_10);
                        if (var3_3 <= var29_31) {
                            var5_5 = var3_3;
                            while (true) {
                                var10_10 = var13_13.element;
                                Intrinsics.e(var10_10);
                                var10_10 = (ShorttvModel$UGCVideo)var10_10;
                                var6_6 = var10_10.getEp();
                                if (var5_5 != var6_6) {
                                    var10_10 = var16_18.p();
                                    var24_26 = Boxing.d(var5_5);
                                    var28_30 = 11;
                                    var22_24 = 0;
                                    var27_29 = null;
                                    var23_25 = null;
                                    var25_27 = null;
                                    var18_20 = var30_32;
                                    var30_32 = new ShorttvModel$UGCVideoCollection(null, null, var24_26, null, var28_30, null);
                                    var31_33 = 0xFFBFFF;
                                    var22_24 = 0;
                                    var27_29 = null;
                                    var23_25 = null;
                                    var24_26 = null;
                                    var25_27 = null;
                                    var28_30 = 0;
                                    var18_20 = var11_11;
                                    var11_11 = new ShorttvModel$UGCVideo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, var30_32, null, null, null, null, null, 0, false, null, false, var31_33, null);
                                    var10_10.add(var11_11);
                                }
                                if (var5_5 == var29_31) break;
                                var5_5 += var3_3;
                            }
                        }
                        var14_16 = var16_18.p();
                        var4_4 = var13_13.element;
                        Intrinsics.e(var4_4);
                        var4_4 = (ShorttvModel$UGCVideo)var4_4;
                        var29_31 = var4_4.getEp();
                        var29_31 = ShortTvExtKt.d(var29_31);
                        var9_9 = var13_13.element;
                        Intrinsics.e(var9_9);
                        var14_16.add(var29_31, var9_9);
                        var14_16 = var13_13.element;
                        Intrinsics.e(var14_16);
                        var14_16 = (ShorttvModel$UGCVideo)var14_16;
                        var3_3 = var14_16.getEp();
                        var16_18.c0(var3_3);
                    }
lbl247:
                    // 4 sources

                    var14_16 = Unit.a;
                    var14_16 = Result.constructor-impl(var14_16);
                    break block33;
                }
            }
            var4_4 = Result.Companion;
            var14_16 = Result.constructor-impl(ResultKt.a(var14_14));
        }
        var4_4 = var2_2.this$0;
        var9_9 = var2_2.$ugcVideo;
        var6_6 = (int)Result.isSuccess-impl(var14_16);
        if (var6_6 != 0) {
            var10_10 = var14_16;
            var10_10 = (Unit)var14_16;
            var4_4 = ShortTvViewModel.k((ShortTvViewModel)var4_4);
            var9_9 = var9_9.element;
            var4_4.n(var9_9);
        }
        if ((var4_4 = Result.exceptionOrNull-impl(var14_16)) != null) {
            var4_4.printStackTrace();
        }
        return Result.box-impl(var14_16);
    }
}

