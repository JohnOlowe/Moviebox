/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class RoomPostExploreFragment$saveExposedDataCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $data;
    final /* synthetic */ int $maxCount;
    int label;
    final /* synthetic */ RoomPostExploreFragment this$0;

    RoomPostExploreFragment$saveExposedDataCache$1(List list2, RoomPostExploreFragment roomPostExploreFragment, int n8, Continuation continuation) {
        this.$data = list2;
        this.this$0 = roomPostExploreFragment;
        this.$maxCount = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$data;
        RoomPostExploreFragment roomPostExploreFragment = this.this$0;
        int n8 = this.$maxCount;
        object = new RoomPostExploreFragment$saveExposedDataCache$1(list2, roomPostExploreFragment, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostExploreFragment$saveExposedDataCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostExploreFragment$saveExposedDataCache$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block14: {
            block16: {
                block15: {
                    IntrinsicsKt.f();
                    var2_2 = this.label;
                    if (var2_2 != 0) break block14;
                    ResultKt.b(var1_1);
                    var1_1 = this.$data;
                    var3_3 = new ArrayList();
                    var1_1 = var1_1.iterator();
                    while ((var4_4 = var1_1.hasNext()) != 0) {
                        var5_5 /* !! */  = var1_1.next();
                        var6_6 = var5_5 /* !! */ ;
                        var6_6 = (PostSubjectItem)var5_5 /* !! */ ;
                        var7_7 = var6_6.getBuiltIn();
                        if (var7_7 || (var8_8 = var6_6.isRoomCache()) != 0) continue;
                        var3_3.add(var5_5 /* !! */ );
                    }
                    var1_1 = this.this$0;
                    var9_9 = RoomPostExploreFragment.access$isNewCacheStrategy((RoomPostExploreFragment)var1_1);
                    var4_4 = 0;
                    var5_5 /* !! */  = null;
                    if (var9_9 != 0) {
                        var9_9 = var3_3.size();
                        if (var9_9 <= (var8_8 = 8)) {
                            var8_8 = var3_3.size();
                        }
                        var9_9 = var3_3.size() - var8_8;
                        if (var9_9 <= 0) {
                            var1_1 = CollectionsKt.l();
                        } else {
                            var8_8 = this.$maxCount;
                            var8_8 = RangesKt.f(var9_9 - var8_8, 0);
                            var1_1 = var3_3.subList(var8_8, var9_9);
                        }
                    } else {
                        var9_9 = this.$maxCount;
                        var1_1 = CollectionsKt.L0(var3_3, var9_9);
                    }
                    var6_6 = a.a;
                    var10_10 = this.this$0.getTAG();
                    var11_11 = this.$data;
                    var12_12 = var11_11.size();
                    var2_2 = var3_3.size();
                    var13_13 = var1_1.size();
                    var14_14 = this.$data;
                    var15_15 = var14_14 instanceof Collection;
                    if (var15_15 == 0) ** GOTO lbl-1000
                    var16_16 = var14_14;
                    var16_16 = (Collection)var14_14;
                    var15_15 = var16_16.isEmpty();
                    if (var15_15 != 0) {
                        var15_15 = 0;
                        var16_16 = null;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var14_14 = var14_14.iterator();
                        var15_15 = 0;
                        var16_16 = null;
                        while (var17_17 = var14_14.hasNext()) {
                            var18_18 = (PostSubjectItem)var14_14.next();
                            var17_17 = var18_18.getBuiltIn();
                            if (!var17_17 || ++var15_15 >= 0) continue;
                            CollectionsKt.t();
                        }
                    }
                    var14_14 = this.$data;
                    var17_17 = var14_14 instanceof Collection;
                    if (!var17_17) break block15;
                    var18_18 = var14_14;
                    var18_18 = (Collection)var14_14;
                    var17_17 = var18_18.isEmpty();
                    if (var17_17) break block16;
                }
                var14_14 = ((Iterable)var14_14).iterator();
                while (var17_17 = var14_14.hasNext()) {
                    var18_18 = (PostSubjectItem)var14_14.next();
                    var17_17 = var18_18.isRoomCache();
                    if (!var17_17 || ++var4_4 >= 0) continue;
                    CollectionsKt.t();
                }
            }
            var14_14 = new StringBuilder();
            var18_18 = "saveExposedDataCache, \u603b\u6761\u6570:";
            var14_14.append((String)var18_18);
            var14_14.append(var12_12);
            var14_14.append(", \u8fc7\u6ee4\u540e:");
            var14_14.append(var2_2);
            var14_14.append(", \u5b9e\u9645\u4fdd\u5b58:");
            var14_14.append(var13_13);
            var14_14.append(" (builtIn:");
            var14_14.append(var15_15);
            var14_14.append(", isRoomCache:");
            var14_14.append(var4_4);
            var3_3 = ")";
            var14_14.append((String)var3_3);
            var11_11 = var14_14.toString();
            var19_19 = 4;
            var15_15 = 0;
            var16_16 = null;
            var13_13 = 0;
            a$a.f((a$a)var6_6, var10_10, (String)var11_11, false, var19_19, null);
            var2_2 = (int)var1_1.isEmpty();
            var5_5 /* !! */  = "post_explore_exposed_cache";
            if (var2_2 != 0) {
                b.a.b().M((String)var5_5 /* !! */ );
                return Unit.a;
            }
            var1_1 = CollectionsKt.U0((Collection)var1_1);
            var3_3 = new PostSubjectBean((List)var1_1, null, null, null);
            var1_1 = b.a.b();
            var3_3 = o.j(var3_3);
            var1_1.putString((String)var5_5 /* !! */ , (String)var3_3);
            return Unit.a;
        }
        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw var1_1;
    }
}

