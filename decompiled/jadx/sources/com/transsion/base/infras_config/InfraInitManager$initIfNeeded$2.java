package com.transsion.base.infras_config;

import com.transsion.base.infras_config.model.ConfigInitData;
import com.transsion.base.infras_config.model.ConfigLocalState;
import gj.b;
import java.util.List;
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
import lg.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/Result;", "Lcom/transsion/base/infras_config/model/ConfigInitData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.base.infras_config.InfraInitManager$initIfNeeded$2", f = "InfraInitManager.kt", l = {154}, m = "invokeSuspend")
/* compiled from: source */
final class InfraInitManager$initIfNeeded$2 extends SuspendLambda implements Function2<n0, Continuation<? super Result<? extends ConfigInitData>>, Object> {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ long $minIntervalMs;
    final /* synthetic */ List<ConfigLocalState> $sourceVersions;
    final /* synthetic */ String $version;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InfraInitManager$initIfNeeded$2(long j11, List<ConfigLocalState> list, String str, String str2, Continuation<? super InfraInitManager$initIfNeeded$2> continuation) {
        super(2, continuation);
        this.$minIntervalMs = j11;
        this.$sourceVersions = list;
        this.$version = str;
        this.$baseUrl = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfraInitManager$initIfNeeded$2(this.$minIntervalMs, this.$sourceVersions, this.$version, this.$baseUrl, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            long currentTimeMillis = System.currentTimeMillis();
            b bVar = b.f61322a;
            long d11 = bVar.d();
            if (d11 <= 0 || currentTimeMillis - d11 >= this.$minIntervalMs) {
                a.C0299a.f(a.f27369a, "InfraInitManager", "initIfNeeded() expired or never initialized, will request from network", false, 4, (Object) null);
            } else {
                ConfigInitData b11 = bVar.b(this.$sourceVersions);
                if (b11 != null) {
                    a.C0299a aVar = a.f27369a;
                    a.C0299a.z(aVar, "InfraInitManager", "initIfNeeded() hit cache, sourceCount=" + this.$sourceVersions.size() + ", version=" + this.$version, false, 4, (Object) null);
                    return Result.m0boximpl(Result.m1constructorimpl(b11));
                }
                a.C0299a.z(a.f27369a, "InfraInitManager", "initIfNeeded() cache miss, will request from network", false, 4, (Object) null);
            }
            InfraInitManager infraInitManager = InfraInitManager.f52296a;
            List<ConfigLocalState> list = this.$sourceVersions;
            String str = this.$version;
            String str2 = this.$baseUrl;
            this.label = 1;
            Object e11 = infraInitManager.e(list, str, str2, this);
            if (e11 == f11) {
                return f11;
            }
            obj2 = e11;
        } else if (i11 == 1) {
            ResultKt.b(obj);
            obj2 = ((Result) obj).m10unboximpl();
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Result.m0boximpl(obj2);
    }

    public final Object invoke(n0 n0Var, Continuation<? super Result<ConfigInitData>> continuation) {
        return ((InfraInitManager$initIfNeeded$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
