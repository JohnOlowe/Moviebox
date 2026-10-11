package com.transsnet.login.interest;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.R$array;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import zy.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/transsnet/login/interest/LoginInterestActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/d;", "<init>", "()V", "", "m0", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "i0", "()Lzy/d;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Lcom/transsnet/login/interest/LoginInterestViewModel;", "a", "Lcom/transsnet/login/interest/LoginInterestViewModel;", "mLoginInterestViewModel", "Lcom/transsnet/login/interest/f;", "b", "Lcom/transsnet/login/interest/f;", "mLoginInterestAdapter", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LoginInterestActivity extends BaseActivity<d> {

    /* renamed from: a  reason: collision with root package name */
    private LoginInterestViewModel f72318a;

    /* renamed from: b  reason: collision with root package name */
    private f f72319b;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72320a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72320a = function1;
        }

        public final Function a() {
            return this.f72320a;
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
            this.f72320a.invoke(obj);
        }
    }

    private final void initView() {
        vy.d.f2513a.b().putBoolean("login_interest_show", true);
        ((d) getMViewBinding()).f77668d.setOnClickListener(new a(this));
        String[] stringArray = getResources().getStringArray(R$array.interest);
        Intrinsics.g(stringArray, "getStringArray(...)");
        this.f72319b = new f(ArraysKt.K0(stringArray), new b(this));
        ((d) getMViewBinding()).f77667c.setOnClickListener(new c(this));
        RecyclerView recyclerView = ((d) getMViewBinding()).f77666b;
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        flexboxLayoutManager.c0(0);
        flexboxLayoutManager.d0(1);
        flexboxLayoutManager.e0(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.setAdapter(this.f72319b);
    }

    /* access modifiers changed from: private */
    public static final void j0(LoginInterestActivity loginInterestActivity, View view) {
        loginInterestActivity.setResult(0);
        loginInterestActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit k0(LoginInterestActivity loginInterestActivity, List list) {
        Intrinsics.h(list, "it");
        ((d) loginInterestActivity.getMViewBinding()).f77667c.setEnabled(!list.isEmpty());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(LoginInterestActivity loginInterestActivity, View view) {
        List list;
        LoginInterestViewModel loginInterestViewModel = loginInterestActivity.f72318a;
        if (loginInterestViewModel != null) {
            f fVar = loginInterestActivity.f72319b;
            if (fVar != null) {
                list = fVar.h();
            } else {
                list = null;
            }
            loginInterestViewModel.e(list);
        }
    }

    private final void m0() {
        LoginInterestViewModel loginInterestViewModel = (LoginInterestViewModel) new v0((y0) this).a(LoginInterestViewModel.class);
        this.f72318a = loginInterestViewModel;
        if (loginInterestViewModel != null) {
            loginInterestViewModel.d().j(this, new a(new d(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit n0(LoginInterestActivity loginInterestActivity, String str) {
        loginInterestActivity.setResult(-1);
        loginInterestActivity.finish();
        return Unit.f74408a;
    }

    /* renamed from: i0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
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

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m0();
        initView();
    }
}
