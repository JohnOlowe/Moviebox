/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import com.transsion.usercenter.kids.PinManagementFragment$a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import pw.i0;
import pw.j0;
import pw.k0;
import pw.l0;
import pw.m0;

public final class PinManagementFragment
extends BaseFragment {
    public static final PinManagementFragment$a b;
    private String a = "";

    static {
        PinManagementFragment$a pinManagementFragment$a;
        b = pinManagementFragment$a = new PinManagementFragment$a(null);
    }

    public static /* synthetic */ Unit a0(FragmentActivity fragmentActivity) {
        return PinManagementFragment.j0(fragmentActivity);
    }

    public static /* synthetic */ void b0(PinManagementFragment pinManagementFragment, View view) {
        PinManagementFragment.i0(pinManagementFragment, view);
    }

    public static /* synthetic */ void c0(PinManagementFragment pinManagementFragment, View view) {
        PinManagementFragment.l0(pinManagementFragment, view);
    }

    public static /* synthetic */ Unit d0(PinManagementFragment pinManagementFragment, FragmentActivity fragmentActivity) {
        return PinManagementFragment.m0(pinManagementFragment, fragmentActivity);
    }

    public static /* synthetic */ Unit e0(String string2) {
        return PinManagementFragment.k0(string2);
    }

    private final FragmentActivity g0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final void h0() {
        View.OnClickListener onClickListener;
        Object object = (fw.l0)this.getMViewBinding();
        if (object != null && (object = ((fw.l0)object).e) != null) {
            onClickListener = new i0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (fw.l0)this.getMViewBinding()) != null && (object = ((fw.l0)object).f) != null) {
            onClickListener = new j0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void i0(PinManagementFragment pinManagementFragment, View callback) {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "PinManagementFragment";
        String string3 = "click change.";
        k0 k02 = null;
        a$a.f((a$a)object, string2, string3, false, n8, null);
        callback = pinManagementFragment.g0();
        if (callback == null) {
            return;
        }
        object = PinInputDialog.o;
        string2 = pinManagementFragment.a;
        k02 = new k0((FragmentActivity)callback);
        PinInputDialog$a.d((PinInputDialog$a)object, string2, false, k02, 2, null).X((Context)((Object)callback), "PinInputDialog");
    }

    private static final Unit j0(FragmentActivity fragmentActivity) {
        PinInputDialog$a pinInputDialog$a = PinInputDialog.o;
        m0 m02 = new m0();
        PinInputDialog$a.b(pinInputDialog$a, true, m02, null, 4, null).X(fragmentActivity, "PinInputDialog");
        return Unit.a;
    }

    private static final Unit k0(String string2) {
        Intrinsics.h(string2, "pin");
        a$a.f(lg.a.a, "PinManagementFragment", "change success.", false, 4, null);
        KidsAccountManager.a.p(string2);
        return Unit.a;
    }

    private static final void l0(PinManagementFragment pinManagementFragment, View callback) {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "PinManagementFragment";
        String string3 = "click delete.";
        l0 l02 = null;
        a$a.f((a$a)object, string2, string3, false, n8, null);
        callback = pinManagementFragment.g0();
        if (callback == null) {
            return;
        }
        object = PinInputDialog.o;
        string2 = pinManagementFragment.a;
        l02 = new l0(pinManagementFragment, (FragmentActivity)callback);
        PinInputDialog$a.d((PinInputDialog$a)object, string2, false, l02, 2, null).X((Context)((Object)callback), "PinInputDialog");
    }

    private static final Unit m0(PinManagementFragment object, FragmentActivity fragmentActivity) {
        a$a.f(lg.a.a, "PinManagementFragment", "delete success.", false, 4, null);
        KidsAccountManager.a.p("");
        int n8 = R$string.kids_pin_delete_finish;
        object = ((Fragment)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        m.b((String)object);
        fragmentActivity.finish();
        return Unit.a;
    }

    public fw.l0 f0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = fw.l0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "arg_kids_id"))) == null) {
            object = "";
        }
        this.a = object;
    }

    public void lazyLoadData() {
    }

    public void onResume() {
        super.onResume();
        this.h0();
    }
}

