package com.transsion.fission;

import ak.x;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.i;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.fissionapi.IFissionProvider;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.g;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/fission/FissionInvitationCodeActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lyk/a;", "<init>", "()V", "", "n0", "", "code", "q0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "k0", "()Lyk/a;", "", "isStatusDark", "()Z", "isTranslucent", "Lcom/transsion/fissionapi/IFissionProvider;", "a", "Lkotlin/Lazy;", "j0", "()Lcom/transsion/fissionapi/IFissionProvider;", "mFissionProvider", "Lcom/transsion/fission/f;", "b", "i0", "()Lcom/transsion/fission/f;", "mFissionInvitationViewModel", "Fission_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class FissionInvitationCodeActivity extends BaseActivity<yk.a> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f1739a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f1740b = new ViewModelLazy(Reflection.b(f.class), new FissionInvitationCodeActivity$special$$inlined$viewModels$default$2(this), new FissionInvitationCodeActivity$special$$inlined$viewModels$default$1(this), new FissionInvitationCodeActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f53290a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f53290a = function1;
        }

        public final Function a() {
            return this.f53290a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f53290a.invoke(obj);
        }
    }

    private final f i0() {
        return (f) this.f1740b.getValue();
    }

    private final IFissionProvider j0() {
        return (IFissionProvider) this.f1739a.getValue();
    }

    /* access modifiers changed from: private */
    public static final void l0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View view) {
        fissionInvitationCodeActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void m0(FissionInvitationCodeActivity fissionInvitationCodeActivity, View view) {
        String str;
        Editable text = ((yk.a) fissionInvitationCodeActivity.getMViewBinding()).f64362c.getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        if (str != null && str.length() == 8) {
            fissionInvitationCodeActivity.q0(str);
        }
    }

    private final void n0() {
        i0().e().j(this, new b(new d(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit o0(FissionInvitationCodeActivity fissionInvitationCodeActivity, BaseDto baseDto) {
        if (baseDto == null) {
            return Unit.f74408a;
        }
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            h.f33286a.k(R$string.fission_invitation_success);
            fissionInvitationCodeActivity.setResult(-1);
            fissionInvitationCodeActivity.finish();
        } else {
            h.f33286a.k(R$string.fission_invitation_err);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IFissionProvider p0() {
        return (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
    }

    private final void q0(String str) {
        if (g.f34728a.a(this)) {
            i0().g(str);
        } else {
            h.f33286a.k(R$string.base_net_err);
        }
    }

    public void initView(Bundle bundle) {
        String str;
        super.initView(bundle);
        TitleLayout titleLayout = ((yk.a) getMViewBinding()).f64363d;
        String string = getString(R$string.fission_invitation_code);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
        ((yk.a) getMViewBinding()).f64363d.setLeftOnclick(new b(this));
        AppCompatEditText appCompatEditText = ((yk.a) getMViewBinding()).f64362c;
        IFissionProvider j02 = j0();
        if (j02 != null) {
            str = j02.h();
        } else {
            str = null;
        }
        appCompatEditText.setText(str);
        AppCompatEditText appCompatEditText2 = ((yk.a) getMViewBinding()).f64362c;
        Intrinsics.g(appCompatEditText2, "etInvitationCode");
        al.a.a(appCompatEditText2, (float) i.e(4.0f));
        AppCompatEditText appCompatEditText3 = ((yk.a) getMViewBinding()).f64362c;
        Intrinsics.g(appCompatEditText3, "etInvitationCode");
        appCompatEditText3.addTextChangedListener(new a(this));
        ((yk.a) getMViewBinding()).f64361b.setOnClickListener(new c(this));
        n0();
    }

    public boolean isStatusDark() {
        if (!com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("dark_mode_follow_sys", true) || x.f50116a.a()) {
            return false;
        }
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: k0 */
    public yk.a getViewBinding() {
        yk.a c11 = yk.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FissionInvitationCodeActivity f53289a;

        public a(FissionInvitationCodeActivity fissionInvitationCodeActivity) {
            this.f53289a = fissionInvitationCodeActivity;
        }

        public void afterTextChanged(Editable editable) {
            AppCompatButton appCompatButton = ((yk.a) this.f53289a.getMViewBinding()).f64361b;
            boolean z10 = false;
            if (editable != null && editable.length() == 8) {
                z10 = true;
            }
            appCompatButton.setSelected(z10);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
