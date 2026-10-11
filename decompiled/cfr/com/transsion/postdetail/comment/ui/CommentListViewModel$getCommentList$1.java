/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.MyCommentListBean;
import com.transsion.postdetail.bean.PagerBody;
import com.transsion.postdetail.comment.ui.CommentListViewModel;
import java.util.Collection;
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
import kotlinx.coroutines.n0;
import xo.a;
import xo.a$a;

final class CommentListViewModel$getCommentList$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentListViewModel this$0;

    CommentListViewModel$getCommentList$1(CommentListViewModel commentListViewModel, Continuation continuation) {
        this.this$0 = commentListViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CommentListViewModel commentListViewModel = this.this$0;
        CommentListViewModel$getCommentList$1 commentListViewModel$getCommentList$1 = new CommentListViewModel$getCommentList$1(commentListViewModel, continuation);
        commentListViewModel$getCommentList$1.L$0 = object;
        return commentListViewModel$getCommentList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CommentListViewModel$getCommentList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentListViewModel$getCommentList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block10: {
            var2_3 = IntrinsicsKt.f();
            var3_4 = this.label;
            var4_5 = true;
            if (!var3_4) ** GOTO lbl14
            if (var3_4 != var4_5) {
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            var2_3 = (CommentListViewModel)this.L$0;
            try {
                ResultKt.b(var1_1);
                ** break block12
                ** finally { 
lbl13:
                // 1 sources

                break block10;
lbl14:
                // 1 sources

                ResultKt.b(var1_1);
                var1_1 = (n0)this.L$0;
                var1_1 = this.this$0;
                var5_6 = Result.Companion;
                var5_6 = b.a;
                var7_8 = CommentListViewModel.g((CommentListViewModel)var1_1);
                var8_9 = CommentListViewModel.f((CommentListViewModel)var1_1);
                var9_10 = Boxing.d(var8_9);
                var6_7 = new PagerBody(var7_8, (Integer)var9_10);
                var6_7 = o.j(var6_7);
                var7_8 = "toJson(...)";
                Intrinsics.g(var6_7, var7_8);
                var10_11 = var5_6.a(var6_7);
                if (var10_11 == null) break block11;
                var9_10 = CommentListViewModel.e((CommentListViewModel)var1_1);
                this.L$0 = var1_1;
                this.label = var4_5;
                var11_12 = 2;
                var5_6 = a$a.a((a)var9_10, var10_11, null, this, var11_12, null);
                if (var5_6 == var2_3) {
                    return var2_3;
                }
                var2_3 = var1_1;
                var1_1 = var5_6;
            }
            catch (Throwable var1_2) {}
lbl-1000:
            // 2 sources

            {
                block11: {
                    var1_1 = (BaseDto)var1_1;
                    var1_1 = var1_1.getData();
                    var1_1 = (MyCommentListBean)var1_1;
                    if (var1_1 != null) {
                        var5_6 = var1_1.getPager();
                        if (var5_6 != null) {
                            var6_7 = var5_6.getNextPage();
                            var6_7 = String.valueOf(var6_7);
                            CommentListViewModel.i((CommentListViewModel)var2_3, (String)var6_7);
                            var5_6.getNextPage();
                            var5_6 = var5_6.getHasMore();
                            var12_13 = Boxing.a(var4_5);
                            var3_4 = Intrinsics.c(var5_6, var12_13);
                            CommentListViewModel.h((CommentListViewModel)var2_3, var3_4);
                        }
                        var5_6 = CommentListViewModel.d((CommentListViewModel)var2_3);
                        if ((var1_1 = var1_1.getCommentList()) == null) {
                            var1_1 = CollectionsKt.l();
                        }
                        var1_1 = (Collection)var1_1;
                        var5_6.addAll(var1_1);
                        var1_1 = var2_3.m();
                        var2_3 = CommentListViewModel.d((CommentListViewModel)var2_3);
                        var1_1.n(var2_3);
                    }
                }
                var1_1 = Unit.a;
                var1_1 = Result.constructor-impl(var1_1);
                return var1_1;
            }
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) return Unit.a;
        var2_3 = new StringBuilder();
        var5_6 = "error:";
        var2_3.append((String)var5_6);
        var2_3.append(var1_1);
        return Unit.a;
    }
}

