package com.transsion.shorttv.viewmodel;

import androidx.lifecycle.b0;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import js.g;
import js.h;
import js.i;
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
import os.a;
import uy.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$favorite$1", f = "ShortTvViewModel.kt", l = {680}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$favorite$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ ShortTVFavInfo $favoriteInfo;
    final /* synthetic */ Subject $subjectDetail;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$favorite$1(ShortTvViewModel shortTvViewModel, Subject subject, String str, boolean z10, ShortTVFavInfo shortTVFavInfo, Continuation<? super ShortTvViewModel$favorite$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvViewModel;
        this.$subjectDetail = subject;
        this.$subjectId = str;
        this.$favorite = z10;
        this.$favoriteInfo = shortTVFavInfo;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$favorite$1(this.this$0, this.$subjectDetail, this.$subjectId, this.$favorite, this.$favoriteInfo, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        long j11;
        long j12;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            String str = this.$subjectId;
            boolean z10 = this.$favorite;
            ShortTvViewModel shortTvViewModel = this.this$0;
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("subjectId", str);
            jSONObject.put(EventConstants.KEY_ACTION, z10 ^ true ? 1 : 0);
            a t11 = shortTvViewModel.f65884a;
            RequestBody.Companion companion2 = RequestBody.Companion;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.g(jSONObject2, "toString(...)");
            RequestBody create = companion2.create(jSONObject2, MediaType.Companion.parse("application/json"));
            this.label = 1;
            obj = a.C0833a.a(t11, create, (String) null, this, 2, (Object) null);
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
        ShortTvViewModel shortTvViewModel2 = this.this$0;
        String str2 = this.$subjectId;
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
                shortTvViewModel2.D.q(Boxing.a(!z11));
                b0 y10 = shortTvViewModel2.F;
                if (!z11) {
                    obj3 = g.f74185a;
                } else {
                    obj3 = h.f74186a;
                }
                y10.q(obj3);
                c cVar = new c(str2, true ^ shortTVFavInfo.getHasFavorite(), String.valueOf(shortTVFavInfo.getFavoriteNum()));
                String name = c.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, cVar, 0);
                shortTvViewModel2.r1(str2, shortTVFavInfo);
            }
        }
        ShortTvViewModel shortTvViewModel3 = this.this$0;
        boolean z12 = this.$favorite;
        if (Result.m4exceptionOrNullimpl(obj2) != null) {
            shortTvViewModel3.D.q(Boxing.a(z12));
            shortTvViewModel3.F.q(i.f74187a);
        }
        this.this$0.x0();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$favorite$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
