/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.R$string;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.setting.SettingActivity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import cx.a;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import uh.b;
import uh.b$a;

final class SettingActivity$clickFamilyMode$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ SettingActivity this$0;

    SettingActivity$clickFamilyMode$1(SettingActivity settingActivity, Continuation continuation) {
        this.this$0 = settingActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SettingActivity settingActivity = this.this$0;
        object = new SettingActivity$clickFamilyMode$1(settingActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SettingActivity$clickFamilyMode$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SettingActivity$clickFamilyMode$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        String string3;
        Pair[] pairArray;
        Object object2;
        Pair[] pairArray2;
        int n8;
        Map map2 = null;
        int n9 = 1;
        Object object3 = IntrinsicsKt.f();
        int n10 = this.label;
        if (n10 != 0) {
            if (n10 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            n8 = this.Z$0;
            pairArray2 = (SettingActivity)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = com.transsion.baselib.report.launch.b.a;
            pairArray2 = ((com.transsion.baselib.report.launch.b)object).b();
            object2 = "k_is_family_mode";
            n10 = pairArray2.getBoolean((String)object2, false) ? 1 : 0;
            pairArray = this.this$0;
            object = ((com.transsion.baselib.report.launch.b)object).b();
            boolean bl = n10 ^ 1;
            ((MMKV)object).putBoolean((String)object2, bl);
            object = SettingActivity.w0((SettingActivity)pairArray);
            boolean bl2 = n10 ^ 1;
            ((vw.b)object).p(bl2);
            object = SettingActivity.w0((SettingActivity)pairArray);
            SettingActivity.y0((SettingActivity)pairArray, (vw.b)object);
            object = yg.b.a;
            object2 = n10 == 0 ? "1" : "0";
            ((yg.b$a)object).b("X-Family-Mode", (String)object2);
            object = new a(n10 != 0);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            string3 = a.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(string3, string2);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent(string3, object, l8);
            SettingActivity.x0((SettingActivity)pairArray);
            this.L$0 = pairArray;
            this.Z$0 = n10;
            this.label = n9;
            long l9 = 2000L;
            object = u0.a(l9, this);
            if (object == object3) {
                return object3;
            }
            n8 = n10;
            pairArray2 = pairArray;
        }
        SettingActivity.v0((SettingActivity)pairArray2);
        int n11 = n8 != 0 ? R$string.family_mode_off_toast : R$string.family_mode_on_toast;
        object2 = b.a;
        int n12 = R$layout.toast_family_mode;
        string3 = Utils.a().getString(n11);
        Intrinsics.g(string3, "getString(...)");
        int n13 = 28;
        string2 = null;
        b$a.h((b$a)object2, n12, string3, 0, 0, 0, n13, null);
        object = i.a;
        pairArray2 = pairArray2.getPageName();
        object3 = n8 != 0 ? "on" : "off";
        object3 = TuplesKt.a("state", object3);
        object2 = TuplesKt.a("opt_type", "family_mode_switch");
        pairArray = new Pair[2];
        pairArray[0] = object3;
        pairArray[n9] = object2;
        map2 = MapsKt.l(pairArray);
        ((i)object).p((String)pairArray2, map2);
        return Unit.a;
    }
}

