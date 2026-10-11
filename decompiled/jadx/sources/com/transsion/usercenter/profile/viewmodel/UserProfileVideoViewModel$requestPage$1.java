package com.transsion.usercenter.profile.viewmodel;

import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import java.util.ArrayList;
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
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$requestPage$1", f = "UserProfileVideoViewModel.kt", l = {129}, m = "invokeSuspend")
/* compiled from: source */
final class UserProfileVideoViewModel$requestPage$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ boolean $isSelf;
    final /* synthetic */ String $pageToken;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ UserProfileVideoViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UserProfileVideoViewModel$requestPage$1(UserProfileVideoViewModel userProfileVideoViewModel, boolean z10, boolean z11, String str, String str2, Continuation<? super UserProfileVideoViewModel$requestPage$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileVideoViewModel;
        this.$isRefresh = z10;
        this.$isSelf = z11;
        this.$pageToken = str;
        this.$uid = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserProfileVideoViewModel$requestPage$1(this.this$0, this.$isRefresh, this.$isSelf, this.$pageToken, this.$uid, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        Pager pager;
        boolean z10;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i0 b11 = y0.b();
            UserProfileVideoViewModel$requestPage$1$dto$1 userProfileVideoViewModel$requestPage$1$dto$1 = new UserProfileVideoViewModel$requestPage$1$dto$1(this.$isSelf, this.this$0, this.$pageToken, this.$uid, (Continuation<? super UserProfileVideoViewModel$requestPage$1$dto$1>) null);
            this.label = 1;
            obj = i.g(b11, userProfileVideoViewModel$requestPage$1$dto$1, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                this.this$0.f69417m.q(TmcConstants.COLD_OPEN_TYPE);
                this.this$0.f69415k.q((Object) null);
                a.f27369a.i("UserProfileVideoVM", "requestPage exception: " + e11.getMessage(), false);
            } catch (Throwable th2) {
                this.this$0.f69412h.q(Boxing.a(false));
                this.this$0.f69414j = false;
                throw th2;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            UGCVideoList uGCVideoList = (UGCVideoList) baseDto.getData();
            this.this$0.f69415k.q(uGCVideoList);
            if (uGCVideoList == null || (list = uGCVideoList.getItems()) == null) {
                list = new ArrayList();
            }
            if (this.$isRefresh) {
                this.this$0.f69411g.clear();
            }
            if (!list.isEmpty()) {
                this.this$0.f69411g.addAll(list);
            }
            if (uGCVideoList != null) {
                pager = uGCVideoList.getPager();
            } else {
                pager = null;
            }
            UserProfileVideoViewModel userProfileVideoViewModel = this.this$0;
            if (pager != null) {
                z10 = Intrinsics.c(pager.getHasMore(), Boxing.a(true));
            } else {
                z10 = false;
            }
            userProfileVideoViewModel.f69410f = z10;
            UserProfileVideoViewModel userProfileVideoViewModel2 = this.this$0;
            if (pager != null) {
                str = pager.getNextPage();
            } else {
                str = null;
            }
            userProfileVideoViewModel2.f69408d = str;
            this.this$0.f69417m.q((Object) null);
            a.f27369a.c("UserProfileVideoVM", "requestPage success size=" + Boxing.d(list.size()) + " hasMore=" + this.this$0.f69410f, false);
        } else {
            this.this$0.f69417m.q(baseDto.getCode());
            this.this$0.f69415k.q((Object) null);
            a.f27369a.i("UserProfileVideoVM", "requestPage failure code=" + baseDto.getCode(), false);
        }
        this.this$0.f69412h.q(Boxing.a(false));
        this.this$0.f69414j = false;
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UserProfileVideoViewModel$requestPage$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
