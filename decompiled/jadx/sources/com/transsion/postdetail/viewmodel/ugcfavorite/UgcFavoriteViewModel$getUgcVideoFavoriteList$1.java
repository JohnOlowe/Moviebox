package com.transsion.postdetail.viewmodel.ugcfavorite;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.favorite.FeedFavorData;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.List;
import jq.a;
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
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel$getUgcVideoFavoriteList$1", f = "UgcFavoriteViewModel.kt", l = {114}, m = "invokeSuspend")
/* compiled from: source */
final class UgcFavoriteViewModel$getUgcVideoFavoriteList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $page;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ UgcFavoriteViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UgcFavoriteViewModel$getUgcVideoFavoriteList$1(UgcFavoriteViewModel ugcFavoriteViewModel, String str, String str2, Continuation<? super UgcFavoriteViewModel$getUgcVideoFavoriteList$1> continuation) {
        super(2, continuation);
        this.this$0 = ugcFavoriteViewModel;
        this.$page = str;
        this.$userId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcFavoriteViewModel$getUgcVideoFavoriteList$1(this.this$0, this.$page, this.$userId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        List<UGCVideo> items;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a d11 = this.this$0.f59156d;
            String a11 = vg.a.f27554a.a();
            String str = this.$page;
            int c11 = UgcFavoriteViewModel.f59153i;
            String str2 = this.$userId;
            this.label = 1;
            obj = d11.a(a11, str, c11, str2, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                a.C0299a aVar = lg.a.f27369a;
                String simpleName = UgcFavoriteViewModel.class.getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                String message = e11.getMessage();
                aVar.i(simpleName, "exceptionHandler " + message, true);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "subscription", "favorite data " + baseDto, false, 4, (Object) null);
        FeedFavorData feedFavorData = (FeedFavorData) baseDto.getData();
        if (feedFavorData == null || (items = feedFavorData.getItems()) == null) {
            num = null;
        } else {
            num = Boxing.d(items.size());
        }
        a.C0299a.f(aVar2, "subscription", "favorite data size " + num, false, 4, (Object) null);
        this.this$0.e().n(baseDto.getData());
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UgcFavoriteViewModel$getUgcVideoFavoriteList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
