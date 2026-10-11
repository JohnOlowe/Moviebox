/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tn.lib.widget.toast.core.h;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.version.update.UpdateManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ProfileFragment$onClick$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ FragmentActivity $it;
    int label;
    final /* synthetic */ ProfileFragment this$0;

    ProfileFragment$onClick$2$1(FragmentActivity fragmentActivity, ProfileFragment profileFragment, Continuation continuation) {
        this.$it = fragmentActivity;
        this.this$0 = profileFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FragmentActivity fragmentActivity = this.$it;
        ProfileFragment profileFragment = this.this$0;
        object = new ProfileFragment$onClick$2$1(fragmentActivity, profileFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ProfileFragment$onClick$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ProfileFragment$onClick$2$1)object).invokeSuspend(object2);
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
            FragmentActivity fragmentActivity = this.$it;
            this.label = n9;
            String string2 = "profile_page";
            String string3 = "wefeed-mobile-bff";
            String string4 = "";
            boolean bl = true;
            object = updateManager.i(fragmentActivity, string2, string3, string4, bl, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (Boolean)object;
        boolean bl = (Boolean)object;
        if (!bl) {
            object = h.a;
            object2 = this.this$0;
            n8 = R$string.profile_setting_check_update_tip;
            object2 = ((Fragment)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
        }
        return Unit.a;
    }
}

