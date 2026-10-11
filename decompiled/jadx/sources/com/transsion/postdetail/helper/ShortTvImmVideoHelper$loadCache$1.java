package com.transsion.postdetail.helper;

import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.helper.ShortTvImmVideoHelper$loadCache$1", f = "ShortTvImmVideoHelper.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvImmVideoHelper$loadCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ShortTvImmVideoHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvImmVideoHelper$loadCache$1(ShortTvImmVideoHelper shortTvImmVideoHelper, Continuation<? super ShortTvImmVideoHelper$loadCache$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvImmVideoHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvImmVideoHelper$loadCache$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                String string = b.f1681a.b().getString("k_save_video", "");
                if (string == null || string.length() <= 0) {
                    list = null;
                } else {
                    list = (List) o.e(string, o.g(Subject.class));
                }
                Collection collection = list;
                if (collection == null || collection.isEmpty()) {
                    list = this.this$0.f57753i;
                    this.this$0.f57753i = null;
                }
                if (list == null || !(!list.isEmpty())) {
                    this.this$0.n().n((Object) null);
                } else {
                    this.this$0.n().n(list);
                }
            } catch (Exception unused) {
                this.this$0.n().n((Object) null);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvImmVideoHelper$loadCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
