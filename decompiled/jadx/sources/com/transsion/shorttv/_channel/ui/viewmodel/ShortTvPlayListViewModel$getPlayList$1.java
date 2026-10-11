package com.transsion.shorttv._channel.ui.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import nr.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv._channel.ui.viewmodel.ShortTvPlayListViewModel$getPlayList$1", f = "ShortTvPlayListViewModel.kt", l = {22}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvPlayListViewModel$getPlayList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $category;
    final /* synthetic */ String $label;
    final /* synthetic */ String $recType;
    final /* synthetic */ int $tabId;
    final /* synthetic */ String $topIds;
    int label;
    final /* synthetic */ ShortTvPlayListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvPlayListViewModel$getPlayList$1(ShortTvPlayListViewModel shortTvPlayListViewModel, String str, String str2, String str3, String str4, int i11, Continuation<? super ShortTvPlayListViewModel$getPlayList$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvPlayListViewModel;
        this.$label = str;
        this.$category = str2;
        this.$recType = str3;
        this.$topIds = str4;
        this.$tabId = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvPlayListViewModel$getPlayList$1(this.this$0, this.$label, this.$category, this.$recType, this.$topIds, this.$tabId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a d11 = this.this$0.f64849a;
            int e11 = this.this$0.e();
            int c11 = this.this$0.f64852d;
            String str = this.$label;
            String str2 = this.$category;
            String str3 = this.$recType;
            String str4 = this.$topIds;
            int i12 = this.$tabId;
            this.label = 1;
            obj2 = a.C0832a.a(d11, (String) null, e11, c11, str, str2, str3, str4, i12, this, 1, (Object) null);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
                obj2 = obj;
            } catch (Exception e12) {
                e12.printStackTrace();
                this.this$0.g().n((Object) null);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj2;
        if (baseDto.getData() != null) {
            this.this$0.g().n(baseDto.getData());
            int e13 = this.this$0.e();
            this.this$0.i(e13 + 1);
            Boxing.d(e13);
        } else {
            this.this$0.g().n((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvPlayListViewModel$getPlayList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
