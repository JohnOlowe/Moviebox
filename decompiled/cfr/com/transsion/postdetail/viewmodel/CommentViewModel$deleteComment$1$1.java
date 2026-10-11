/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;

final class CommentViewModel$deleteComment$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $commentId;
    final /* synthetic */ String $topicType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$deleteComment$1$1(String string2, CommentViewModel commentViewModel, String string3, Continuation continuation) {
        this.$topicType = string2;
        this.this$0 = commentViewModel;
        this.$commentId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$topicType;
        CommentViewModel commentViewModel = this.this$0;
        String string3 = this.$commentId;
        CommentViewModel$deleteComment$1$1 commentViewModel$deleteComment$1$1 = new CommentViewModel$deleteComment$1$1(string2, commentViewModel, string3, continuation);
        commentViewModel$deleteComment$1$1.L$0 = object;
        return commentViewModel$deleteComment$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (CommentViewModel$deleteComment$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$deleteComment$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block9: {
            block13: {
                block10: {
                    block12: {
                        block11: {
                            block5: {
                                block6: {
                                    block7: {
                                        block8: {
                                            var2_2 = IntrinsicsKt.f();
                                            var3_3 = this.label;
                                            var4_4 = 3;
                                            var5_5 = 2;
                                            var6_6 = 1;
                                            if (var3_3 == 0) break block5;
                                            if (var3_3 == var6_6) break block6;
                                            if (var3_3 == var5_5) break block7;
                                            if (var3_3 != var4_4) break block8;
                                            ResultKt.b(var1_1);
                                            break block9;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    var7_7 = (c)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block10;
                                }
                                var7_7 = (c)this.L$0;
                                ResultKt.b(var1_1);
                                break block11;
                            }
                            ResultKt.b(var1_1);
                            var7_7 = var1_1 = this.L$0;
                            var7_7 = (c)var1_1;
                            var1_1 = this.$topicType;
                            var8_8 = CommentTopicType.POST.getValue();
                            var9_9 = Intrinsics.c(var1_1, var8_8);
                            if (var9_9) {
                                var1_1 = CommentViewModel.d(this.this$0);
                                var10_10 = a.a.a();
                                var8_8 = this.$commentId;
                                this.L$0 = var7_7;
                                this.label = var6_6;
                                if ((var1_1 = var1_1.c(var10_10, var8_8, this)) == var2_2) {
                                    return var2_2;
                                } else {
                                    ** GOTO lbl39
                                }
                            }
                            break block12;
                        }
                        var1_1 = (BaseDto)var1_1;
                        break block13;
                    }
                    var1_1 = CommentViewModel.d(this.this$0);
                    var11_11 = a.a.a();
                    var8_8 = this.$commentId;
                    this.L$0 = var7_7;
                    this.label = var5_5;
                    if ((var1_1 = var1_1.d(var11_11, var8_8, this)) == var2_2) {
                        return var2_2;
                    }
                }
                var1_1 = (BaseDto)var1_1;
            }
            if (var1_1 != null) {
                var10_10 = this.$commentId;
                var1_1.setData(var10_10);
            }
            var5_5 = 0;
            var10_10 = null;
            this.L$0 = null;
            this.label = var4_4;
            if ((var1_1 = var7_7.emit(var1_1, this)) == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

