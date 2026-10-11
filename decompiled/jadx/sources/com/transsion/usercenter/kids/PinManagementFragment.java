package com.transsion.usercenter.kids;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLConstraintLayout;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.PinInputDialog;
import fw.l0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import pw.i0;
import pw.j0;
import pw.k0;
import pw.m0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/transsion/usercenter/kids/PinManagementFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/l0;", "<init>", "()V", "", "h0", "Landroidx/fragment/app/FragmentActivity;", "g0", "()Landroidx/fragment/app/FragmentActivity;", "Landroid/view/LayoutInflater;", "inflater", "f0", "(Landroid/view/LayoutInflater;)Lfw/l0;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onResume", "", "a", "Ljava/lang/String;", "kidsId", "b", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PinManagementFragment extends BaseFragment<l0> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f68922b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f68923a = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PinManagementFragment a(String str) {
            Intrinsics.h(str, "kidsId");
            PinManagementFragment pinManagementFragment = new PinManagementFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_kids_id", str);
            pinManagementFragment.setArguments(bundle);
            return pinManagementFragment;
        }

        private a() {
        }
    }

    private final FragmentActivity g0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final void h0() {
        BLConstraintLayout bLConstraintLayout;
        BLConstraintLayout bLConstraintLayout2;
        l0 l0Var = (l0) getMViewBinding();
        if (!(l0Var == null || (bLConstraintLayout2 = l0Var.f73380e) == null)) {
            bLConstraintLayout2.setOnClickListener(new i0(this));
        }
        l0 l0Var2 = (l0) getMViewBinding();
        if (l0Var2 != null && (bLConstraintLayout = l0Var2.f73381f) != null) {
            bLConstraintLayout.setOnClickListener(new j0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(PinManagementFragment pinManagementFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "PinManagementFragment", "click change.", false, 4, (Object) null);
        FragmentActivity g02 = pinManagementFragment.g0();
        if (g02 != null) {
            PinInputDialog.a.d(PinInputDialog.f68901o, pinManagementFragment.f68923a, false, new k0(g02), 2, (Object) null).X(g02, "PinInputDialog");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit j0(FragmentActivity fragmentActivity) {
        PinInputDialog.a.b(PinInputDialog.f68901o, true, new m0(), (Function0) null, 4, (Object) null).X(fragmentActivity, "PinInputDialog");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(String str) {
        Intrinsics.h(str, "pin");
        a.C0299a.f(lg.a.f27369a, "PinManagementFragment", "change success.", false, 4, (Object) null);
        KidsAccountManager.f52538a.p(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(PinManagementFragment pinManagementFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "PinManagementFragment", "click delete.", false, 4, (Object) null);
        FragmentActivity g02 = pinManagementFragment.g0();
        if (g02 != null) {
            PinInputDialog.a.d(PinInputDialog.f68901o, pinManagementFragment.f68923a, false, new pw.l0(pinManagementFragment, g02), 2, (Object) null).X(g02, "PinInputDialog");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m0(PinManagementFragment pinManagementFragment, FragmentActivity fragmentActivity) {
        a.C0299a.f(lg.a.f27369a, "PinManagementFragment", "delete success.", false, 4, (Object) null);
        KidsAccountManager.f52538a.p("");
        String string = pinManagementFragment.getString(R$string.kids_pin_delete_finish);
        Intrinsics.g(string, "getString(...)");
        m.b(string);
        fragmentActivity.finish();
        return Unit.f74408a;
    }

    /* renamed from: f0 */
    public l0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l0 c11 = l0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        String str;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("arg_kids_id")) == null) {
            str = "";
        }
        this.f68923a = str;
    }

    public void onResume() {
        super.onResume();
        h0();
    }

    public void lazyLoadData() {
    }
}
