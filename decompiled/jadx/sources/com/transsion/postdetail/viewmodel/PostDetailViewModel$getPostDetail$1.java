package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import retrofit2.HttpException;
import vg.a;
import xo.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.PostDetailViewModel$getPostDetail$1", f = "PostDetailViewModel.kt", l = {76}, m = "invokeSuspend")
/* compiled from: source */
final class PostDetailViewModel$getPostDetail$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $postId;
    Object L$0;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PostDetailViewModel$getPostDetail$1(PostDetailViewModel postDetailViewModel, String str, Continuation<? super PostDetailViewModel$getPostDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = postDetailViewModel;
        this.$postId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PostDetailViewModel$getPostDetail$1(this.this$0, this.$postId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        PostDetailViewModel postDetailViewModel;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PostDetailViewModel postDetailViewModel2 = this.this$0;
            String str = this.$postId;
            Result.Companion companion = Result.Companion;
            b m11 = postDetailViewModel2.D();
            String a11 = a.f27554a.a();
            this.L$0 = postDetailViewModel2;
            this.label = 1;
            Object a12 = m11.a(a11, str, this);
            if (a12 == f11) {
                return f11;
            }
            postDetailViewModel = postDetailViewModel2;
            obj = a12;
        } else if (i11 == 1) {
            postDetailViewModel = (PostDetailViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        postDetailViewModel.z().q(((BaseDto) obj).getData());
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        PostDetailViewModel postDetailViewModel3 = this.this$0;
        Throwable r62 = Result.m4exceptionOrNullimpl(obj2);
        if (r62 != null) {
            if (r62 instanceof HttpException) {
                HttpException httpException = (HttpException) r62;
                if (httpException.code() == 404) {
                    postDetailViewModel3.y().q(String.valueOf(httpException.code()));
                }
            }
            postDetailViewModel3.z().q((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PostDetailViewModel$getPostDetail$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
