/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.CommentBody;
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
import okhttp3.RequestBody;
import vg.a;

final class CommentViewModel$postComment$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CommentBody $commentBody;
    final /* synthetic */ String $topicType;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$postComment$1$1(CommentBody commentBody, String string2, CommentViewModel commentViewModel, Continuation continuation) {
        this.$commentBody = commentBody;
        this.$topicType = string2;
        this.this$0 = commentViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CommentBody commentBody = this.$commentBody;
        String string2 = this.$topicType;
        CommentViewModel commentViewModel = this.this$0;
        CommentViewModel$postComment$1$1 commentViewModel$postComment$1$1 = new CommentViewModel$postComment$1$1(commentBody, string2, commentViewModel, continuation);
        commentViewModel$postComment$1$1.L$0 = object;
        return commentViewModel$postComment$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (CommentViewModel$postComment$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$postComment$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block12: {
            block8: {
                block9: {
                    block10: {
                        block11: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = 3;
                            var5_5 = 2;
                            var6_6 = 1;
                            if (var3_3 == 0) break block8;
                            if (var3_3 == var6_6) break block9;
                            if (var3_3 == var5_5) break block10;
                            if (var3_3 != var4_4) break block11;
                            var2_2 = (RequestBody)this.L$0;
                            ResultKt.b(var1_1);
                            break block12;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var7_7 = (RequestBody)this.L$1;
                    var8_8 = (c)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl63
                }
                var7_7 = (RequestBody)this.L$1;
                var8_8 = (c)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl50
            }
            ResultKt.b(var1_1);
            var1_1 = (c)this.L$0;
            var7_7 = b.a;
            var9_9 = o.j(this.$commentBody);
            var10_10 = "toJson(...)";
            Intrinsics.g(var9_9, (String)var10_10);
            var7_7 = var7_7.a(var9_9);
            if (var7_7 == null) break block12;
            var9_9 = this.$topicType;
            var10_10 = this.this$0;
            var11_11 = CommentTopicType.POST.getValue();
            var12_12 = Intrinsics.c(var9_9, var11_11);
            if (var12_12) {
                var8_8 = CommentViewModel.d((CommentViewModel)var10_10);
                var9_9 = a.a.a();
                this.L$0 = var1_1;
                this.L$1 = var7_7;
                this.label = var6_6;
                if ((var8_8 = var8_8.b(var9_9, (RequestBody)var7_7, this)) == var2_2) {
                    return var2_2;
                }
                var13_13 = var8_8;
                var8_8 = var1_1;
                var1_1 = var13_13;
lbl50:
                // 2 sources

                var1_1 = (BaseDto)var1_1;
            } else {
                var14_15 = CommentViewModel.d((CommentViewModel)var10_10);
                var9_9 = a.a.a();
                this.L$0 = var1_1;
                this.L$1 = var7_7;
                this.label = var5_5;
                var8_8 = var14_15.e(var9_9, (RequestBody)var7_7, this);
                if (var8_8 == var2_2) {
                    return var2_2;
                }
                var13_14 = var8_8;
                var8_8 = var1_1;
                var1_1 = var13_14;
lbl63:
                // 2 sources

                var1_1 = (BaseDto)var1_1;
            }
            var1_1 = var1_1.getData();
            this.L$0 = var7_7;
            var3_3 = 0;
            var7_7 = null;
            this.L$1 = null;
            this.label = var4_4;
            var1_1 = var8_8.emit(var1_1, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

