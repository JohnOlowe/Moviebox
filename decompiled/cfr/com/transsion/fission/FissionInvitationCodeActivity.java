/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import ak.x;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import com.blankj.utilcode.util.i;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.fission.FissionInvitationCodeActivity$a;
import com.transsion.fission.FissionInvitationCodeActivity$b;
import com.transsion.fission.FissionInvitationCodeActivity$special$$inlined$viewModels$default$1;
import com.transsion.fission.FissionInvitationCodeActivity$special$$inlined$viewModels$default$2;
import com.transsion.fission.FissionInvitationCodeActivity$special$$inlined$viewModels$default$3;
import com.transsion.fission.R$string;
import com.transsion.fission.a;
import com.transsion.fission.b;
import com.transsion.fission.c;
import com.transsion.fission.d;
import com.transsion.fission.f;
import com.transsion.fissionapi.IFissionProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import oh.g;

public final class FissionInvitationCodeActivity
extends BaseActivity {
    private final Lazy a;
    private final Lazy b;

    public FissionInvitationCodeActivity() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new FissionInvitationCodeActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(f.class);
        FissionInvitationCodeActivity$special$$inlined$viewModels$default$2 fissionInvitationCodeActivity$special$$inlined$viewModels$default$2 = new FissionInvitationCodeActivity$special$$inlined$viewModels$default$2(this);
        FissionInvitationCodeActivity$special$$inlined$viewModels$default$3 fissionInvitationCodeActivity$special$$inlined$viewModels$default$3 = new FissionInvitationCodeActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, fissionInvitationCodeActivity$special$$inlined$viewModels$default$2, (Function0)object, fissionInvitationCodeActivity$special$$inlined$viewModels$default$3);
        this.b = viewModelLazy;
    }

    public static /* synthetic */ void e0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View view) {
        FissionInvitationCodeActivity.l0(fissionInvitationCodeActivity, view);
    }

    public static /* synthetic */ void f0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View view) {
        FissionInvitationCodeActivity.m0(fissionInvitationCodeActivity, view);
    }

    public static /* synthetic */ Unit g0(FissionInvitationCodeActivity fissionInvitationCodeActivity, BaseDto baseDto) {
        return FissionInvitationCodeActivity.o0(fissionInvitationCodeActivity, baseDto);
    }

    public static /* synthetic */ IFissionProvider h0() {
        return FissionInvitationCodeActivity.p0();
    }

    private final f i0() {
        return (f)this.b.getValue();
    }

    private final IFissionProvider j0() {
        return (IFissionProvider)this.a.getValue();
    }

    private static final void l0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View view) {
        fissionInvitationCodeActivity.onBackPressed();
    }

    private static final void m0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View object) {
        int n8;
        int n9;
        object = ((yk.a)fissionInvitationCodeActivity.getMViewBinding()).c.getText();
        object = object != null ? object.toString() : null;
        if (object != null && (n9 = ((String)object).length()) == (n8 = 8)) {
            fissionInvitationCodeActivity.q0((String)object);
        }
    }

    private final void n0() {
        LiveData liveData = this.i0().e();
        d d9 = new d(this);
        FissionInvitationCodeActivity$b fissionInvitationCodeActivity$b = new FissionInvitationCodeActivity$b(d9);
        liveData.j(this, fissionInvitationCodeActivity$b);
    }

    private static final Unit o0(FissionInvitationCodeActivity object, BaseDto object2) {
        String string2;
        if (object2 == null) {
            return Unit.a;
        }
        int n8 = Intrinsics.c(object2 = ((BaseDto)object2).getCode(), string2 = "0");
        if (n8 != 0) {
            object2 = h.a;
            int n9 = R$string.fission_invitation_success;
            ((h)object2).k(n9);
            n8 = -1;
            ((Activity)object).setResult(n8);
            ((BaseCommonActivity)object).finish();
        } else {
            object = h.a;
            n8 = R$string.fission_invitation_err;
            ((h)object).k(n8);
        }
        return Unit.a;
    }

    private static final IFissionProvider p0() {
        Object[] objectArray = new Object[]{};
        return (IFissionProvider)TheRouter.d(IFissionProvider.class, objectArray);
    }

    private final void q0(String object) {
        Object object2 = g.a;
        boolean n8 = ((g)object2).a(this);
        if (n8) {
            object2 = this.i0();
            ((f)object2).g((String)object);
        } else {
            object = h.a;
            int n9 = com.transsion.baseui.R$string.base_net_err;
            ((h)object).k(n9);
        }
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        object = ((yk.a)this.getMViewBinding()).d;
        int n8 = R$string.fission_invitation_code;
        Object object2 = this.getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object2, string2);
        ((TitleLayout)object).setTitleText((String)object2);
        object = ((yk.a)this.getMViewBinding()).d;
        object2 = new b(this);
        ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
        object = ((yk.a)this.getMViewBinding()).c;
        object2 = this.j0();
        if (object2 != null) {
            object2 = object2.h();
        } else {
            n8 = 0;
            object2 = null;
        }
        ((TextView)object).setText((CharSequence)object2);
        object = ((yk.a)this.getMViewBinding()).c;
        object2 = "etInvitationCode";
        Intrinsics.g(object, (String)object2);
        float f9 = i.e(4.0f);
        al.a.a((View)object, f9);
        object = ((yk.a)this.getMViewBinding()).c;
        Intrinsics.g(object, (String)object2);
        object2 = new FissionInvitationCodeActivity$a(this);
        ((TextView)object).addTextChangedListener((TextWatcher)object2);
        object = ((yk.a)this.getMViewBinding()).b;
        object2 = new c(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.n0();
    }

    public boolean isStatusDark() {
        boolean bl;
        Object object = com.transsion.baselib.report.launch.b.a.b();
        boolean bl2 = ((MMKV)object).getBoolean("dark_mode_follow_sys", bl = true);
        if (!bl2 || (bl2 = ((x)(object = x.a)).a())) {
            bl = false;
        }
        return bl;
    }

    public boolean isTranslucent() {
        return true;
    }

    public yk.a k0() {
        yk.a a9 = yk.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }
}

