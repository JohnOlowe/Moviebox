package com.transsion.postdetail.shorttv;

import androidx.lifecycle.b0;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import uy.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.shorttv.ShortTvPlayListViewModel$favorite$1", f = "ShortTvPlayListViewModel.kt", l = {250}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvPlayListViewModel$favorite$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ ShortTVFavInfo $favoriteInfo;
    final /* synthetic */ Subject $shortTvInfo;
    int label;
    final /* synthetic */ ShortTvPlayListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvPlayListViewModel$favorite$1(Subject subject, boolean z10, ShortTvPlayListViewModel shortTvPlayListViewModel, ShortTVFavInfo shortTVFavInfo, Continuation<? super ShortTvPlayListViewModel$favorite$1> continuation) {
        super(2, continuation);
        this.$shortTvInfo = subject;
        this.$favorite = z10;
        this.this$0 = shortTvPlayListViewModel;
        this.$favoriteInfo = shortTVFavInfo;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvPlayListViewModel$favorite$1(this.$shortTvInfo, this.$favorite, this.this$0, this.$favoriteInfo, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        long j11;
        long j12;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            Subject subject = this.$shortTvInfo;
            boolean z10 = this.$favorite;
            ShortTvPlayListViewModel shortTvPlayListViewModel = this.this$0;
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("subjectId", subject.getSubjectId());
            jSONObject.put(EventConstants.KEY_ACTION, z10 ^ true ? 1 : 0);
            a g11 = shortTvPlayListViewModel.g();
            RequestBody.Companion companion2 = RequestBody.Companion;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.g(jSONObject2, "toString(...)");
            RequestBody create = companion2.create(jSONObject2, MediaType.Companion.parse("application/json"));
            this.label = 1;
            obj = a.C0696a.a(g11, create, (String) null, this, 2, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj);
        ShortTVFavInfo shortTVFavInfo = this.$favoriteInfo;
        boolean z11 = this.$favorite;
        ShortTvPlayListViewModel shortTvPlayListViewModel2 = this.this$0;
        Subject subject2 = this.$shortTvInfo;
        if (Result.m8isSuccessimpl(obj2)) {
            BaseDto baseDto = (BaseDto) obj2;
            if (shortTVFavInfo.getHasFavorite() != (!z11)) {
                shortTVFavInfo.setHasFavorite(!z11);
                if (z11) {
                    String favoriteNum = shortTVFavInfo.getFavoriteNum();
                    if (favoriteNum != null) {
                        j12 = Long.parseLong(favoriteNum);
                    } else {
                        j12 = 1;
                    }
                    shortTVFavInfo.setFavoriteNum(String.valueOf(j12 - 1));
                } else {
                    String favoriteNum2 = shortTVFavInfo.getFavoriteNum();
                    if (favoriteNum2 != null) {
                        j11 = Long.parseLong(favoriteNum2);
                    } else {
                        j11 = 0;
                    }
                    shortTVFavInfo.setFavoriteNum(String.valueOf(j11 + 1));
                }
                shortTvPlayListViewModel2.e().q(Boxing.a(!z11));
                b0 f12 = shortTvPlayListViewModel2.f();
                if (!z11) {
                    str = "favorite_add";
                } else {
                    str = "favorite_cancel";
                }
                f12.q(str);
                String subjectId = subject2.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                c cVar = new c(subjectId, true ^ z11, String.valueOf(shortTVFavInfo.getFavoriteNum()));
                String name = c.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, cVar, 0);
                shortTvPlayListViewModel2.k(subject2);
            }
        }
        ShortTvPlayListViewModel shortTvPlayListViewModel3 = this.this$0;
        boolean z12 = this.$favorite;
        if (Result.m4exceptionOrNullimpl(obj2) != null) {
            shortTvPlayListViewModel3.e().q(Boxing.a(z12));
            shortTvPlayListViewModel3.f().q("favorite_fail");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvPlayListViewModel$favorite$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
