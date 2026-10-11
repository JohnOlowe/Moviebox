/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.ShorttvModel$PlayMultiDto;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.n0;
import lg.a$a;
import nh.m;
import ot.b$a;
import ot.b$b;
import rt.a;

final class ShortTvViewModel$requestVideoCollection$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $startPosition;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$requestVideoCollection$1(String string2, int n8, int n9, ShortTvViewModel shortTvViewModel, Continuation continuation) {
        this.$collectionId = string2;
        this.$startPosition = n8;
        this.$endPosition = n9;
        this.this$0 = shortTvViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$collectionId;
        int n8 = this.$startPosition;
        int n9 = this.$endPosition;
        ShortTvViewModel shortTvViewModel = this.this$0;
        ShortTvViewModel$requestVideoCollection$1 shortTvViewModel$requestVideoCollection$1 = new ShortTvViewModel$requestVideoCollection$1(string2, n8, n9, shortTvViewModel, continuation);
        shortTvViewModel$requestVideoCollection$1.L$0 = object;
        return shortTvViewModel$requestVideoCollection$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$requestVideoCollection$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$requestVideoCollection$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block46: {
            block56: {
                block55: {
                    block47: {
                        block54: {
                            block49: {
                                block48: {
                                    var2_2 = this;
                                    var3_3 = 1;
                                    var4_4 = IntrinsicsKt.f();
                                    var5_5 = this.label;
                                    var6_6 = 0;
                                    var7_7 = 10;
                                    var8_8 = 3;
                                    var9_9 = 2;
                                    var10_10 = 2.8E-45f;
                                    var11_11 = null;
                                    if (var5_5 != 0) {
                                        if (var5_5 != var3_3) {
                                            if (var5_5 != var9_9) {
                                                if (var5_5 != var8_8) {
                                                    var18_19 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    throw var18_19;
                                                }
                                                var12_12 = (BaseDto)this.L$6;
                                                var13_13 = (ShorttvModel$UGCVideoList)this.L$5;
                                                var14_14 = (n0)this.L$4;
                                                var14_14 = (String)this.L$3;
                                                var15_15 = (ShortTvViewModel)this.L$2;
                                                var16_16 = (List)this.L$1;
                                                var17_17 = (Ref$IntRef)this.L$0;
                                                ResultKt.b(var1_1);
                                                break block46;
                                            }
                                            var12_12 = (ShorttvModel$UGCVideoList)this.L$5;
                                            var13_13 = (n0)this.L$4;
                                            var14_14 = (String)this.L$3;
                                            var15_15 = (ShortTvViewModel)this.L$2;
                                            var16_16 = (List)this.L$1;
                                            var17_17 = (Ref$IntRef)this.L$0;
                                            ResultKt.b(var1_1);
                                            var18_20 = var1_1;
                                            var19_27 = var13_13;
                                            var13_13 = var12_12;
                                            break block47;
                                        }
                                        var12_12 = (n0)this.L$4;
                                        var13_13 = (String)this.L$3;
                                        var14_14 = (ShortTvViewModel)this.L$2;
                                        var16_16 = var15_15 = this.L$1;
                                        var16_16 = (List)var15_15;
                                        var15_15 = (Ref$IntRef)this.L$0;
                                        ResultKt.b(var1_1);
                                        var19_27 = var12_12;
                                        var20_28 = var13_13;
                                        var21_29 = var14_14;
                                        var17_17 = var16_16;
                                        var3_3 = var9_9;
                                        var12_12 = var1_1;
                                        var22_30 = var15_15;
                                        break block48;
                                    }
                                    ResultKt.b(var1_1);
                                    var12_12 = this.L$0;
                                    var21_29 = var12_12;
                                    var21_29 = (n0)var12_12;
                                    var12_12 = this.$collectionId;
                                    if (var12_12 == null) return Unit.a;
                                    var5_5 = var12_12.length();
                                    if (var5_5 == 0) {
                                        return Unit.a;
                                    }
                                    var19_27 = new ArrayList<E>();
                                    var5_5 = this.$startPosition;
                                    var19_27.element = var5_5 = Math.max(var3_3, var5_5);
                                    var23_31 = this.$endPosition;
                                    if (var5_5 == 0 && var23_31 == 0) {
                                        return Unit.a;
                                    }
                                    if (var5_5 > var23_31) {
                                        return Unit.a;
                                    }
                                    var24_32 = lg.a.a;
                                    var13_13 = new StringBuilder();
                                    var14_14 = "requestVideoCollection, startPosition: ";
                                    var13_13.append((String)var14_14);
                                    var13_13.append(var5_5);
                                    var13_13.append(", endPosition: ");
                                    var13_13.append(var23_31);
                                    var25_33 = var13_13.toString();
                                    var26_34 = 4;
                                    var27_35 = "ShortTvViewModel";
                                    var28_36 = 0;
                                    a$a.f((a$a)var24_32, (String)var27_35, (String)var25_33, false, var26_34, null);
                                    var12_12 = var2_2.this$0.z();
                                    var29_37 = CollectionsKt.v((Iterable)var12_12, var7_7);
                                    var13_13 = new ArrayList(var29_37);
                                    var12_12 = var12_12.iterator();
                                    while ((var29_37 = (int)var12_12.hasNext()) != 0) {
                                        var29_37 = ((ShorttvModel$UGCVideo)var12_12.next()).getEp();
                                        var14_14 = Boxing.d(var29_37);
                                        var13_13.add(var14_14);
                                    }
                                    var12_12 = CollectionsKt.W0((Iterable)var13_13);
                                    var29_37 = var19_27.element;
                                    var13_13 = new IntRange(var29_37, var23_31);
                                    var13_13 = CollectionsKt.W0((Iterable)var13_13);
                                    var5_5 = (int)Intrinsics.c(var12_12, var13_13);
                                    var30_26 = var5_5 ^ 1;
                                    var24_32 = lg.a.a;
                                    var14_14 = new StringBuilder();
                                    var16_16 = "isDifferent: ";
                                    var14_14.append((String)var16_16);
                                    var14_14.append(var30_26);
                                    var25_33 = var14_14.toString();
                                    var26_34 = 4;
                                    var27_35 = "ShortTvViewModel";
                                    var28_36 = 0;
                                    a$a.f((a$a)var24_32, (String)var27_35, (String)var25_33, false, var26_34, null);
                                    if (var5_5 != 0) {
                                        return Unit.a;
                                    }
                                    var12_12 = m.a;
                                    var5_5 = (int)var12_12.e();
                                    if (var5_5 == 0) {
                                        var18_25 = ShortTvViewModel.j(var2_2.this$0);
                                        var12_12 = b$a.a;
                                        var13_13 = var2_2.this$0.v();
                                        var12_12 = TuplesKt.a(var12_12, var13_13);
                                        var18_25.n(var12_12);
                                        return Unit.a;
                                    }
                                    var20_28 = new ArrayList();
                                    var17_17 = var2_2.this$0;
                                    var16_16 = var2_2.$collectionId;
                                    var12_12 = Result.Companion;
                                    var12_12 = ShortTvViewModel.i((ShortTvViewModel)var17_17);
                                    var29_37 = var19_27.element;
                                    var2_2.L$0 = var19_27;
                                    var2_2.L$1 = var20_28;
                                    var2_2.L$2 = var17_17;
                                    var2_2.L$3 = var16_16;
                                    var2_2.L$4 = var21_29;
                                    var2_2.label = var3_3;
                                    var28_36 = 56;
                                    var26_34 = 0;
                                    var13_13 = var16_16;
                                    var16_16 = null;
                                    var24_32 = var17_17;
                                    var17_17 = null;
                                    var27_35 = var20_28;
                                    var31_38 = 0;
                                    var20_28 = null;
                                    var25_33 = var19_27;
                                    var19_27 = this;
                                    var32_39 = var21_29;
                                    var33_40 = var28_36;
                                    var3_3 = var9_9;
                                    var9_9 = 0;
                                    var22_30 = null;
                                    var10_10 = 0.0f;
                                    var12_12 = rt.a$a.e((a)var12_12, (String)var13_13, var29_37, var23_31, 0, 0, null, this, var28_36, null);
                                    if (var12_12 == var4_4) {
                                        return var4_4;
                                    }
                                    var21_29 = var24_32;
                                    var17_17 = var27_35;
                                    var22_30 = var25_33;
                                    var20_28 = var13_13;
                                    var19_27 = var32_39;
                                }
                                var12_12 = (BaseDto)var12_12;
                                var16_16 = var12_12 = var12_12.getData();
                                var16_16 = (ShorttvModel$UGCVideoList)var12_12;
                                if (var16_16 == null) ** GOTO lbl272
                                var12_12 = ShortTvViewModel.i(var21_29);
                                var13_13 = var16_16.getItems();
                                if (var13_13 == null) break block49;
                                try {
                                    var13_13 = (Iterable)var13_13;
                                    var23_31 = CollectionsKt.v((Iterable)var13_13, var7_7);
                                    var14_14 = new ArrayList(var23_31);
                                    var13_13 = var13_13.iterator();
                                    while ((var23_31 = (int)var13_13.hasNext()) != 0) {
                                        var15_15 = var13_13.next();
                                        var15_15 = (ShorttvModel$UGCVideo)var15_15;
                                        var15_15 = var15_15.getUgcVideoId();
                                        var14_14.add(var15_15);
                                    }
                                }
                                catch (Throwable var18_21) {
                                    var16_16 = var17_17;
                                    ** GOTO lbl282
                                }
                                var13_13 = new String[]{};
                                var13_13 = var14_14.toArray((T[])var13_13);
                                break block54;
                            }
                            var30_26 = false;
                            var13_13 = null;
                        }
                        var2_2.L$0 = var22_30;
                        var2_2.L$1 = var17_17;
                        var2_2.L$2 = var21_29;
                        var2_2.L$3 = var20_28;
                        var2_2.L$4 = var19_27;
                        var2_2.L$5 = var16_16;
                        var2_2.label = var3_3;
                        var29_37 = 0;
                        var14_14 = null;
                        var3_3 = 2;
                        var7_7 = 0;
                        var34_41 = null;
                        var15_15 = this;
                        var24_32 = var16_16;
                        var27_35 = var17_17;
                        var17_17 = null;
                        var18_20 = rt.a$a.d((a)var12_12, (String[])var13_13, null, this, var3_3, null);
                        if (var18_20 == var4_4) {
                            return var4_4;
                        }
                        var14_14 = var20_28;
                        var15_15 = var21_29;
                        var17_17 = var22_30;
                        var13_13 = var16_16;
                        var16_16 = var27_35;
                    }
                    var12_12 = var18_20;
                    var12_12 = (BaseDto)var18_20;
                    var18_20 = var13_13.getItems();
                    if (var18_20 == null) break block55;
                    var18_20 = (Iterable)var18_20;
                    var20_28 = new ArrayList();
                    var18_20 = var18_20.iterator();
                    while ((var33_40 = var18_20.hasNext()) != 0) {
                        var21_29 = var18_20.next();
                        var21_29 = (ShorttvModel$UGCVideo)var21_29;
                        if ((var21_29 = var21_29.getUgcVideoId()) == null) continue;
                        var20_28.add(var21_29);
                    }
                    var18_20 = CollectionsKt.U0(var20_28);
                    if (var18_20 != null) break block56;
                }
                var18_20 = new ArrayList();
            }
            var20_28 = var18_20;
            var20_28 = (Collection)var18_20;
            var31_38 = var20_28.isEmpty();
            if (var31_38 != 0 || (var20_28 = var15_15.O()) == null) break block46;
            var2_2.L$0 = var17_17;
            var2_2.L$1 = var16_16;
            var2_2.L$2 = var15_15;
            var2_2.L$3 = var14_14;
            var2_2.L$4 = var19_27;
            var2_2.L$5 = var13_13;
            var2_2.L$6 = var12_12;
            var2_2.label = var8_8;
            if ((var18_20 = var20_28.a((String)var14_14, (List)var18_20, var2_2)) != var4_4) break block46;
            return var4_4;
        }
        var18_20 = var12_12.getData();
        var18_20 = (ShorttvModel$PlayMultiDto)var18_20;
        if (var18_20 == null || (var18_20 = var18_20.getItems()) == null) ** GOTO lbl274
        var18_20 = (Iterable)var18_20;
        var18_20 = var18_20.iterator();
        ** GOTO lbl313
        {
            block50: {
                block51: {
                    catch (Throwable var18_22) {}
                    ** GOTO lbl-1000
                    catch (Throwable var18_23) {
                        var27_35 = var17_17;
                        ** GOTO lbl-1000
                    }
lbl272:
                    // 1 sources

                    var27_35 = var17_17;
                    var16_16 = var17_17;
lbl274:
                    // 3 sources

                    while (true) {
                        var18_20 = Result.constructor-impl(var11_11);
                        break block50;
                        break;
                    }
                    catch (Throwable var18_24) {
                        var27_35 = var20_28;
                    }
lbl-1000:
                    // 3 sources

                    {
                        var16_16 = var27_35;
                        break block51;
                    }
                    catch (Throwable var18_18) {}
                }
                var12_12 = Result.Companion;
                var18_20 = Result.constructor-impl(ResultKt.a((Throwable)var18_20));
            }
            var12_12 = var2_2.this$0;
            var30_26 = Result.isSuccess-impl(var18_20);
            if (var30_26) {
                var13_13 = var18_20;
                var13_13 = (Unit)var18_20;
                var30_26 = var16_16.isEmpty();
                if (var30_26) {
                    var18_20 = ShortTvViewModel.j((ShortTvViewModel)var12_12);
                    var13_13 = b$a.a;
                    var12_12 = var12_12.v();
                    var12_12 = TuplesKt.a(var13_13, var12_12);
                    var18_20.n(var12_12);
                    return Unit.a;
                }
                var13_13 = var12_12.v();
                ShortTvExtKt.u((List)var16_16, (List)var13_13);
                ShortTvExtKt.h(var12_12.z(), (List)var16_16);
                ShortTvExtKt.e(var12_12.p(), (List)var16_16);
                var12_12 = ShortTvViewModel.j((ShortTvViewModel)var12_12);
                var13_13 = TuplesKt.a(b$b.a, var16_16);
                var12_12.n(var13_13);
            }
            Result.exceptionOrNull-impl(var18_20);
            Result.box-impl(var18_20);
            return Unit.a;
lbl313:
            // 2 sources

            while ((var5_5 = (int)var18_20.hasNext()) != 0) {
                block58: {
                    block57: {
                        block53: {
                            block52: {
                                var12_12 = var18_20.next();
                                var31_38 = 1;
                                var35_42 = var6_6 + 1;
                                if (var6_6 < 0) {
                                    CollectionsKt.u();
                                }
                                var12_12 = (ShorttvModel$PlayStreamItem)var12_12;
                                var20_28 = var13_13.getItems();
                                if (var20_28 == null) break block57;
                                var20_28 = (Iterable)var20_28;
                                var20_28 = var20_28.iterator();
                                while ((var33_40 = var20_28.hasNext()) != 0) {
                                    var21_29 = var20_28.next();
                                    var22_30 = var21_29;
                                    var22_30 = (ShorttvModel$UGCVideo)var21_29;
                                    var9_9 = (int)Intrinsics.c(var22_30 = var22_30.getUgcVideoId(), var4_4 = var12_12.getUgcVideoId());
                                    if (var9_9 == 0) continue;
                                    break block52;
                                }
                                var33_40 = 0;
                                var21_29 = null;
                            }
                            var21_29 = (ShorttvModel$UGCVideo)var21_29;
                            if (var21_29 == null) break block57;
                            var20_28 = var12_12.getFirstImage();
                            var21_29.overrideCoverByFirstImage((ShorttvModel$FirstImage)var20_28);
                            var31_38 = var21_29.getEp();
                            var9_9 = -1;
                            var10_10 = 0.0f / 0.0f;
                            if (var31_38 == var9_9) {
                                var20_28 = var15_15.q();
                                var22_30 = var15_15.p();
                                var9_9 = var22_30.size();
                                var36_43 = var17_17.element;
                                var6_6 = 1;
                                var17_17.element = var7_7 = var36_43 + 1;
                                var22_30 = Boxing.d(var9_9);
                                var4_4 = Boxing.d(var36_43);
                                var34_41 = new ShorttvModel$UGCVideoCollection((String)var14_14, (Integer)var22_30, (Integer)var4_4, (String)var20_28);
                                var21_29.setBelongToCollection((ShorttvModel$UGCVideoCollection)var34_41);
                            } else {
                                var6_6 = 1;
                            }
                            var20_28 = var15_15.v();
                            if (var20_28 == null) ** GOTO lbl-1000
                            var20_28 = (Iterable)var20_28;
                            var20_28 = var20_28.iterator();
                            while ((var9_9 = (int)var20_28.hasNext()) != 0) {
                                var4_4 = var22_30 = var20_28.next();
                                var4_4 = (ShorttvModel$UGCVideo)var22_30;
                                var36_43 = (int)Intrinsics.c(var4_4 = var4_4.getUgcVideoId(), var34_41 = var21_29.getUgcVideoId());
                                if (var36_43 == 0) continue;
                                break block53;
                            }
                            var9_9 = 0;
                            var22_30 = null;
                            var10_10 = 0.0f;
                        }
                        var22_30 = (ShorttvModel$UGCVideo)var22_30;
                        if (var22_30 != null) {
                            var12_12 = var22_30.getPlayUrl();
                            var21_29.setPlayUrl((String)var12_12);
                        } else lbl-1000:
                        // 2 sources

                        {
                            var12_12 = var12_12.getResources();
                            var21_29.setStreams((List)var12_12);
                        }
                        var16_16.add(var21_29);
                        break block58;
                    }
                    var6_6 = 1;
                }
                var6_6 = var35_42;
            }
            var11_11 = Unit.a;
            ** continue;
        }
    }
}

