package com.transsion.ad.ps.distribute;

import bh.b;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.model.PsLinkDto;
import com.transsion.ad.ps.model.RecommendInfo;
import hi.f;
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
import oi.a;
import okhttp3.RequestBody;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkListBySlot$2", f = "PsDistributeRequestManager.kt", l = {92, 106}, m = "invokeSuspend")
/* compiled from: source */
final class PsDistributeRequestManager$getPsLinkListBySlot$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $nonId;
    final /* synthetic */ int $pageIndex;
    final /* synthetic */ int $pageSize;
    final /* synthetic */ Integer $psScene;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PsDistributeRequestManager$getPsLinkListBySlot$2(int i11, int i12, Integer num, String str, Continuation<? super PsDistributeRequestManager$getPsLinkListBySlot$2> continuation) {
        super(2, continuation);
        this.$pageIndex = i11;
        this.$pageSize = i12;
        this.$psScene = num;
        this.$nonId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PsDistributeRequestManager$getPsLinkListBySlot$2(this.$pageIndex, this.$pageSize, this.$psScene, this.$nonId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        List<RecommendInfo> data;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PsDistributeRequestManager psDistributeRequestManager = PsDistributeRequestManager.f51549a;
            JSONObject d11 = psDistributeRequestManager.l(this.$pageIndex, this.$pageSize, this.$psScene);
            f fVar = f.f61639a;
            if (fVar.e()) {
                str = "https://feature-api.palmplaystore.com";
            } else {
                str = "https://test-feature-api.palmplaystore.com";
            }
            if (fVar.b()) {
                a aVar = a.f62864a;
                String c11 = psDistributeRequestManager.k();
                Integer num2 = this.$psScene;
                a.k(aVar, c11 + " --> getPsLinkListBySlot() --> psScene = " + num2 + " --> url = " + str + " --> jsonObject = " + d11, 0, false, 6, (Object) null);
            }
            qi.a g11 = psDistributeRequestManager.o();
            b.a aVar2 = b.f21719a;
            String jSONObject = d11.toString();
            Intrinsics.g(jSONObject, "toString(...)");
            RequestBody a11 = aVar2.a(jSONObject);
            this.label = 1;
            obj = g11.b(a11, str, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                a aVar3 = a.f62864a;
                String c12 = PsDistributeRequestManager.f51549a.k();
                Integer num3 = this.$psScene;
                a.k(aVar3, c12 + " --> getPsLinkList() --> psScene = " + num3 + " --> it = " + e11, 6, false, 4, (Object) null);
                PSReportUtil.f51528a.d(PSReportUtil.PSRequestState.REQUEST_FAIL, (Integer) null, String.valueOf(e11.getMessage()), PSReportUtil.PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN.getValue(), String.valueOf(this.$psScene));
            } catch (Throwable th2) {
                PsDistributeRequestManager.f51551c.remove(this.$psScene);
                throw th2;
            }
            PsDistributeRequestManager.f51551c.remove(this.$psScene);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PsLinkDto psLinkDto = (PsLinkDto) obj;
        PSReportUtil pSReportUtil = PSReportUtil.f51528a;
        PSReportUtil.PSRequestState pSRequestState = PSReportUtil.PSRequestState.REQUEST_SUCCESS;
        if (psLinkDto == null || (data = psLinkDto.getData()) == null) {
            num = null;
        } else {
            num = Boxing.d(data.size());
        }
        pSReportUtil.d(pSRequestState, num, "", String.valueOf(this.$psScene), PSReportUtil.PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN.getValue());
        PsDistributeRequestManager psDistributeRequestManager2 = PsDistributeRequestManager.f51549a;
        String valueOf = String.valueOf(this.$psScene);
        String str2 = this.$nonId;
        this.label = 2;
        if (psDistributeRequestManager2.h(valueOf, str2, psLinkDto, this) == f11) {
            return f11;
        }
        PsDistributeRequestManager.f51551c.remove(this.$psScene);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PsDistributeRequestManager$getPsLinkListBySlot$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
