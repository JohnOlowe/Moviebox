/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.baselib.db.room.RoomItemBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RoomDetailViewModel$insertRecentlyRoom$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RoomItem $roomItem;
    int label;
    final /* synthetic */ RoomDetailViewModel this$0;

    RoomDetailViewModel$insertRecentlyRoom$1(RoomItem roomItem, RoomDetailViewModel roomDetailViewModel, Continuation continuation) {
        this.$roomItem = roomItem;
        this.this$0 = roomDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomItem roomItem = this.$roomItem;
        RoomDetailViewModel roomDetailViewModel = this.this$0;
        object = new RoomDetailViewModel$insertRecentlyRoom$1(roomItem, roomDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomDetailViewModel$insertRecentlyRoom$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomDetailViewModel$insertRecentlyRoom$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block12: {
            block15: {
                block13: {
                    block14: {
                        block8: {
                            block9: {
                                block10: {
                                    block11: {
                                        var2_2 = this;
                                        var3_3 = IntrinsicsKt.f();
                                        var4_4 = this.label;
                                        var5_5 = null;
                                        var6_6 = 3;
                                        var7_7 = 2;
                                        var8_8 = 1;
                                        if (var4_4 == 0) break block8;
                                        if (var4_4 == var8_8) break block9;
                                        if (var4_4 == var7_7) break block10;
                                        if (var4_4 != var6_6) break block11;
                                        ResultKt.b(var1_1);
                                        break block12;
                                    }
                                    var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var3_3;
                                }
                                ResultKt.b(var1_1);
                                var9_9 = var1_1;
                                break block13;
                            }
                            ResultKt.b(var1_1);
                            break block14;
                        }
                        ResultKt.b(var1_1);
                        var9_9 = this.$roomItem;
                        var10_10 = var9_9.getGroupId();
                        if (var10_10 != null) {
                            var9_9 = this.$roomItem;
                            var12_12 = var9_9.getName();
                            var13_13 = var9_9.getAvatar();
                            var14_14 = var9_9.getHasJoin();
                            var15_15 = var9_9.getNewPostCount();
                            var16_16 = var9_9.getDescription();
                            var17_17 = var9_9.getPostCount();
                            var18_18 = var9_9.getUserCount();
                            var19_19 = var9_9.getLevel();
                            var20_20 = System.currentTimeMillis();
                            var22_21 = var11_11;
                            var11_11 = new RoomItemBean(var10_10, var12_12, var13_13, var14_14, var15_15, var16_16, var17_17, var18_18, var19_19, var20_20);
                            var9_9 = var11_11;
                        } else {
                            var4_4 = 0;
                            var9_9 = null;
                        }
                        if (var9_9 != null && (var22_21 = RoomDetailViewModel.i(var2_2.this$0)) != null) {
                            var2_2.label = var8_8;
                            if ((var9_9 = var22_21.b((RoomItemBean)var9_9, var2_2)) == var3_3) {
                                return var3_3;
                            }
                        }
                    }
                    var9_9 = RoomDetailViewModel.i(var2_2.this$0);
                    if (var9_9 != null) {
                        var2_2.label = var7_7;
                        if ((var9_9 = var9_9.a(var2_2)) == var3_3) {
                            return var3_3;
                        } else {
                            ** GOTO lbl56
                        }
                    }
                    break block15;
                }
                var5_5 = var9_9;
                var5_5 = (List)var9_9;
            }
            if (var5_5 != null && (var4_4 = var5_5.size()) > (var7_7 = 5) && (var9_9 = RoomDetailViewModel.i(var2_2.this$0)) != null) {
                var7_7 = var5_5.size() - var8_8;
                var5_5 = (RoomItemBean)var5_5.get(var7_7);
                var2_2.label = var6_6;
                if ((var9_9 = var9_9.c((RoomItemBean)var5_5, var2_2)) == var3_3) {
                    return var3_3;
                }
            }
        }
        return Unit.a;
    }
}

