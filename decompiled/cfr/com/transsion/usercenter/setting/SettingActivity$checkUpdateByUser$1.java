/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.content.Context;
import com.tn.lib.widget.toast.core.h;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.SettingActivity;
import com.transsion.version.update.UpdateManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SettingActivity$checkUpdateByUser$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SettingActivity this$0;

    SettingActivity$checkUpdateByUser$1(SettingActivity settingActivity, Continuation continuation) {
        this.this$0 = settingActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SettingActivity settingActivity = this.this$0;
        object = new SettingActivity$checkUpdateByUser$1(settingActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SettingActivity$checkUpdateByUser$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SettingActivity$checkUpdateByUser$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            UpdateManager updateManager = UpdateManager.f.a();
            SettingActivity settingActivity = this.this$0;
            this.label = n9;
            String string2 = "setting_page";
            String string3 = "wefeed-mobile-bff";
            String string4 = "";
            boolean bl = true;
            object = updateManager.i(settingActivity, string2, string3, string4, bl, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (Boolean)object;
        boolean bl = (Boolean)object;
        object2 = this.this$0;
        SettingActivity.v0((SettingActivity)object2);
        if (!bl) {
            object = h.a;
            object2 = this.this$0;
            n8 = R$string.profile_setting_check_update_tip;
            object2 = ((Context)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
        }
        return Unit.a;
    }
}

