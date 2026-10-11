package com.transsion.player.longvideo.ui.dialog;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.a;
import go.b;
import hj.i;
import java.util.LinkedHashMap;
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
@DebugMetadata(c = "com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$onViewCreated$1$1$1", f = "LongVdPlayerConfigDialog.kt", l = {142}, m = "invokeSuspend")
/* compiled from: source */
final class LongVdPlayerConfigDialog$onViewCreated$1$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ b $config;
    int label;
    final /* synthetic */ LongVdPlayerConfigDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVdPlayerConfigDialog$onViewCreated$1$1$1(b bVar, LongVdPlayerConfigDialog longVdPlayerConfigDialog, Continuation<? super LongVdPlayerConfigDialog$onViewCreated$1$1$1> continuation) {
        super(2, continuation);
        this.$config = bVar;
        this.this$0 = longVdPlayerConfigDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVdPlayerConfigDialog$onViewCreated$1$1$1(this.$config, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            boolean z10 = false;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("module_name", "clarity");
            linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, this.$config.d());
            a r02 = this.this$0.f57207d;
            if (r02 != null) {
                str = r02.o();
            } else {
                str = null;
            }
            linkedHashMap.put("subject_id", str);
            linkedHashMap.put("is_member", String.valueOf(z10 ? 1 : 0));
            i iVar = i.f61672a;
            String t02 = this.this$0.f57208e;
            if (t02 == null) {
                t02 = "vip_resolution";
            }
            iVar.p(t02, linkedHashMap);
            LongVdPlayerConfigDialog longVdPlayerConfigDialog = this.this$0;
            b bVar = this.$config;
            a r03 = longVdPlayerConfigDialog.f57207d;
            this.label = 1;
            obj = longVdPlayerConfigDialog.A0(bVar, r03, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!((Boolean) obj).booleanValue()) {
            this.this$0.F0(this.$config);
        } else {
            LongVodPlayerView s02 = this.this$0.f57206c;
            if (s02 != null) {
                s02.showResolutionIntercept(this.$config, "LongVdPlayerConfigDialogResolution");
            }
            this.this$0.dismissAllowingStateLoss();
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVdPlayerConfigDialog$onViewCreated$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
