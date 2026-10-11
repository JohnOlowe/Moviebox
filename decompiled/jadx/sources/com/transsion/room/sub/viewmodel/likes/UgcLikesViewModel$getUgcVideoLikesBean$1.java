package com.transsion.room.sub.viewmodel.likes;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel$getUgcVideoLikesBean$1", f = "UgcLikesViewModel.kt", l = {125}, m = "invokeSuspend")
/* compiled from: source */
final class UgcLikesViewModel$getUgcVideoLikesBean$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $page;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ UgcLikesViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UgcLikesViewModel$getUgcVideoLikesBean$1(String str, String str2, UgcLikesViewModel ugcLikesViewModel, Continuation<? super UgcLikesViewModel$getUgcVideoLikesBean$1> continuation) {
        super(2, continuation);
        this.$page = str;
        this.$userId = str2;
        this.this$0 = ugcLikesViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcLikesViewModel$getUgcVideoLikesBean$1(this.$page, this.$userId, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        List<UGCVideo> items;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String str = this.$page;
            a.C0299a.f(aVar, "UgcLikesViewModel", "Likes page:" + str, false, 4, (Object) null);
            int c11 = UgcLikesViewModel.f60621j;
            a.C0299a.f(aVar, "UgcLikesViewModel", "Likes perPage:" + c11, false, 4, (Object) null);
            String str2 = this.$userId;
            a.C0299a.f(aVar, "UgcLikesViewModel", "Likes userId:" + str2, false, 4, (Object) null);
            kq.a d11 = this.this$0.f60624d;
            String a11 = vg.a.f27554a.a();
            String str3 = this.$page;
            int c12 = UgcLikesViewModel.f60621j;
            String str4 = this.$userId;
            this.label = 1;
            obj = d11.b(a11, str3, c12, str4, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                a.C0299a aVar2 = a.f27369a;
                String simpleName = UgcLikesViewModel.class.getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                String message = e11.getMessage();
                aVar2.i(simpleName, "exceptionHandler " + message, true);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        a.C0299a aVar3 = a.f27369a;
        a.C0299a.f(aVar3, "UgcLikesViewModel", "Likes getUgcVideoLikesBean " + baseDto, false, 4, (Object) null);
        GetUgcVideoLikesBean getUgcVideoLikesBean = (GetUgcVideoLikesBean) baseDto.getData();
        if (getUgcVideoLikesBean == null || (items = getUgcVideoLikesBean.getItems()) == null) {
            num = null;
        } else {
            num = Boxing.d(items.size());
        }
        a.C0299a.f(aVar3, "UgcLikesViewModel", "Likes getUgcVideoLikesBean size:" + num, false, 4, (Object) null);
        this.this$0.f().n(baseDto.getData());
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UgcLikesViewModel$getUgcVideoLikesBean$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
