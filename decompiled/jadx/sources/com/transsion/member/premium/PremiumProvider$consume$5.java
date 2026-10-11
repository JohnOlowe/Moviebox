package com.transsion.member.premium;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.PremiumConsumeDto;
import com.transsion.memberapi.PropertiesBean;
import java.util.List;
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
import okhttp3.RequestBody;
import vm.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.premium.PremiumProvider$consume$5", f = "PremiumProvider.kt", l = {436}, m = "invokeSuspend")
/* compiled from: source */
final class PremiumProvider$consume$5 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RequestBody $body;
    Object L$0;
    int label;
    final /* synthetic */ PremiumProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PremiumProvider$consume$5(PremiumProvider premiumProvider, RequestBody requestBody, Continuation<? super PremiumProvider$consume$5> continuation) {
        super(2, continuation);
        this.this$0 = premiumProvider;
        this.$body = requestBody;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PremiumProvider$consume$5(this.this$0, this.$body, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        PremiumProvider premiumProvider;
        Unit unit;
        MemberDetail b11;
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PremiumProvider premiumProvider2 = this.this$0;
            RequestBody requestBody = this.$body;
            Result.Companion companion = Result.Companion;
            a B = premiumProvider2.E();
            this.L$0 = premiumProvider2;
            this.label = 1;
            Object a11 = a.C0729a.a(B, (String) null, requestBody, this, 1, (Object) null);
            if (a11 == f11) {
                return f11;
            }
            premiumProvider = premiumProvider2;
            obj = a11;
        } else if (i11 == 1) {
            premiumProvider = (PremiumProvider) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PremiumConsumeDto premiumConsumeDto = (PremiumConsumeDto) ((BaseDto) obj).getData();
        if (premiumConsumeDto != null) {
            if (!(!Intrinsics.c(premiumConsumeDto.getSuccess(), Boxing.a(true)) || (b11 = premiumProvider.b()) == null || (entitlements = b11.getEntitlements()) == null)) {
                for (EntitlementsBean entitlementsBean : entitlements) {
                    if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_download") && (properties = entitlementsBean.getProperties()) != null) {
                        for (PropertiesBean propertiesBean : properties) {
                            if (Intrinsics.c(propertiesBean.getKey(), "free_download_count")) {
                                propertiesBean.setRemaining(premiumConsumeDto.getRemaining());
                                c0.f1968a.b().putString("a81j4vNmh4ta13ST", o.j(b11));
                                premiumProvider.f80c = b11;
                            }
                        }
                    }
                }
            }
            unit = Unit.f74408a;
        } else {
            unit = null;
        }
        obj2 = Result.m1constructorimpl(unit);
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            com.transsion.member.a aVar = com.transsion.member.a.f55325a;
            aVar.b("PremiumProvider --> checkMemberRights() ---> getOrElse() --> it = " + r102);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PremiumProvider$consume$5) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
