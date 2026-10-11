package com.transsnet.login.country;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.country.widget.SideBar;
import com.transsnet.loginapi.bean.Country;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zy.i;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0019\u0010 \u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010%J\u0019\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/transsnet/login/country/LoginSelectCountryActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/i;", "Landroid/view/View$OnClickListener;", "Lcom/transsnet/login/country/widget/SideBar$a;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "k0", "(Landroid/os/Bundle;)V", "", "position", "q0", "(Ljava/lang/Integer;)V", "", "", "strings", "u0", "(Ljava/util/List;)V", "Lxy/a;", "Lcom/transsnet/loginapi/bean/Country;", "countryEvent", "r0", "(Lxy/a;)V", "country", "s0", "(Lcom/transsnet/loginapi/bean/Country;)V", "countries", "t0", "onCreate", "j0", "()Lzy/i;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Landroid/view/View;", "p0", "onClick", "(Landroid/view/View;)V", "index", "g", "(Ljava/lang/String;)V", "Lwy/a;", "a", "Lwy/a;", "adapter", "Lcom/transsnet/login/country/SelectCountryViewModel;", "b", "Lcom/transsnet/login/country/SelectCountryViewModel;", "viewModel", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginSelectCountryActivity extends BaseActivity<i> implements View.OnClickListener, SideBar.a {

    /* renamed from: a  reason: collision with root package name */
    private wy.a f72232a;

    /* renamed from: b  reason: collision with root package name */
    private SelectCountryViewModel f72233b;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72234a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72234a = function1;
        }

        public final Function a() {
            return this.f72234a;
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
            this.f72234a.invoke(obj);
        }
    }

    private final void initView() {
        ((i) getMViewBinding()).f77714e.setScrollerListener(this);
        ((i) getMViewBinding()).f77711b.setOnClickListener(this);
    }

    private final void k0(Bundle bundle) {
        SelectCountryViewModel selectCountryViewModel = (SelectCountryViewModel) new v0((y0) this).a(SelectCountryViewModel.class);
        this.f72233b = selectCountryViewModel;
        if (selectCountryViewModel != null) {
            selectCountryViewModel.f().j(this, new a(new b(this)));
            selectCountryViewModel.k().j(this, new a(new c(this)));
            selectCountryViewModel.j().j(this, new a(new d(this)));
            selectCountryViewModel.i().j(this, new a(new e(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l0(LoginSelectCountryActivity loginSelectCountryActivity, List list) {
        if (list != null) {
            loginSelectCountryActivity.t0(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(LoginSelectCountryActivity loginSelectCountryActivity, List list) {
        if (list != null) {
            loginSelectCountryActivity.u0(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n0(LoginSelectCountryActivity loginSelectCountryActivity, xy.a aVar) {
        loginSelectCountryActivity.r0(aVar);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o0(LoginSelectCountryActivity loginSelectCountryActivity, Integer num) {
        loginSelectCountryActivity.q0(num);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void p0(LoginSelectCountryActivity loginSelectCountryActivity) {
        KeyboardUtils.e(((i) loginSelectCountryActivity.getMViewBinding()).f77713d);
    }

    private final void q0(Integer num) {
        if (num != null) {
            ((i) getMViewBinding()).f77713d.scrollToPosition(num.intValue());
            RecyclerView.m layoutManager = ((i) getMViewBinding()).f77713d.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(num.intValue(), 0);
            }
        }
    }

    private final void r0(xy.a aVar) {
        if (aVar != null) {
            s0((Country) aVar.a());
        }
    }

    private final void s0(Country country) {
        if (country != null) {
            Intent intent = new Intent();
            intent.putExtra("countryCode", country);
            setResult(-1, intent);
            finish();
        }
    }

    private final void t0(List list) {
        wy.a aVar = this.f72232a;
        if (aVar == null) {
            this.f72232a = new wy.a(getApplicationContext(), this.f72233b, list);
            ((i) getMViewBinding()).f77713d.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
            ((i) getMViewBinding()).f77713d.setAdapter(this.f72232a);
        } else if (aVar != null) {
            aVar.i(list);
        }
    }

    private final void u0(List list) {
        ((i) getMViewBinding()).f77714e.setIndexs(list);
    }

    public void g(String str) {
        SelectCountryViewModel selectCountryViewModel;
        if (str != null && (selectCountryViewModel = this.f72233b) != null) {
            selectCountryViewModel.q(str);
        }
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: j0 */
    public i getViewBinding() {
        i c11 = i.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onClick(View view) {
        onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        k0(bundle);
        KeyboardUtils.d(this);
        ((i) getMViewBinding()).f77713d.postDelayed(new a(this), 200);
    }
}
