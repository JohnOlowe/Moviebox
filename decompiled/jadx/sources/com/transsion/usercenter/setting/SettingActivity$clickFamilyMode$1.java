package com.transsion.usercenter.setting;

import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$string;
import com.transsion.usercenter.R$layout;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import cx.a;
import hj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import uh.b;
import yg.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.setting.SettingActivity$clickFamilyMode$1", f = "SettingActivity.kt", l = {682}, m = "invokeSuspend")
/* compiled from: source */
final class SettingActivity$clickFamilyMode$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ SettingActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SettingActivity$clickFamilyMode$1(SettingActivity settingActivity, Continuation<? super SettingActivity$clickFamilyMode$1> continuation) {
        super(2, continuation);
        this.this$0 = settingActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingActivity$clickFamilyMode$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        SettingActivity settingActivity;
        boolean z10;
        int i11;
        String str;
        String str2;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            b bVar = b.f1681a;
            boolean z11 = bVar.b().getBoolean("k_is_family_mode", false);
            SettingActivity settingActivity2 = this.this$0;
            bVar.b().putBoolean("k_is_family_mode", !z11);
            settingActivity2.L0().p(!z11);
            settingActivity2.t1(settingActivity2.L0());
            b.a aVar = yg.b.f27678a;
            if (!z11) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            aVar.b("X-Family-Mode", str2);
            a aVar2 = new a(z11);
            String name = a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar2, 0);
            settingActivity2.showLoading();
            this.L$0 = settingActivity2;
            this.Z$0 = z11;
            this.label = 1;
            if (u0.a(2000, this) == f11) {
                return f11;
            }
            z10 = z11;
            settingActivity = settingActivity2;
        } else if (i12 == 1) {
            z10 = this.Z$0;
            settingActivity = (SettingActivity) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        settingActivity.H0();
        if (z10) {
            i11 = R$string.family_mode_off_toast;
        } else {
            i11 = R$string.family_mode_on_toast;
        }
        b.a aVar3 = uh.b.f35468a;
        int i13 = R$layout.toast_family_mode;
        String string = Utils.a().getString(i11);
        Intrinsics.g(string, "getString(...)");
        b.a.h(aVar3, i13, string, 0, 0, 0, 28, (Object) null);
        i iVar = i.f61672a;
        String pageName = settingActivity.getPageName();
        if (z10) {
            str = "on";
        } else {
            str = "off";
        }
        iVar.p(pageName, MapsKt.l(TuplesKt.a("state", str), TuplesKt.a("opt_type", "family_mode_switch")));
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SettingActivity$clickFamilyMode$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
