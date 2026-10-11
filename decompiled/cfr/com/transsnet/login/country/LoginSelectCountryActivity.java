/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.country.LoginSelectCountryActivity$a;
import com.transsnet.login.country.SelectCountryViewModel;
import com.transsnet.login.country.a;
import com.transsnet.login.country.b;
import com.transsnet.login.country.c;
import com.transsnet.login.country.d;
import com.transsnet.login.country.e;
import com.transsnet.login.country.widget.SideBar$a;
import com.transsnet.loginapi.bean.Country;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zy.i;

public final class LoginSelectCountryActivity
extends BaseActivity
implements View.OnClickListener,
SideBar$a {
    private wy.a a;
    private SelectCountryViewModel b;

    public static /* synthetic */ void e0(LoginSelectCountryActivity loginSelectCountryActivity) {
        LoginSelectCountryActivity.p0(loginSelectCountryActivity);
    }

    public static /* synthetic */ Unit f0(LoginSelectCountryActivity loginSelectCountryActivity, Integer n8) {
        return LoginSelectCountryActivity.o0(loginSelectCountryActivity, n8);
    }

    public static /* synthetic */ Unit g0(LoginSelectCountryActivity loginSelectCountryActivity, xy.a a9) {
        return LoginSelectCountryActivity.n0(loginSelectCountryActivity, a9);
    }

    public static /* synthetic */ Unit h0(LoginSelectCountryActivity loginSelectCountryActivity, List list2) {
        return LoginSelectCountryActivity.l0(loginSelectCountryActivity, list2);
    }

    public static /* synthetic */ Unit i0(LoginSelectCountryActivity loginSelectCountryActivity, List list2) {
        return LoginSelectCountryActivity.m0(loginSelectCountryActivity, list2);
    }

    private final void initView() {
        ((i)this.getMViewBinding()).e.setScrollerListener(this);
        ((i)this.getMViewBinding()).b.setOnClickListener(this);
    }

    private final void k0(Bundle object) {
        object = new v0(this);
        Object object2 = SelectCountryViewModel.class;
        this.b = object = (SelectCountryViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object2 = ((SelectCountryViewModel)object).f();
            Object object3 = new b(this);
            LoginSelectCountryActivity$a loginSelectCountryActivity$a = new LoginSelectCountryActivity$a((Function1)object3);
            ((LiveData)object2).j(this, loginSelectCountryActivity$a);
            object2 = ((SelectCountryViewModel)object).k();
            object3 = new c(this);
            loginSelectCountryActivity$a = new LoginSelectCountryActivity$a((Function1)object3);
            ((LiveData)object2).j(this, loginSelectCountryActivity$a);
            object2 = ((SelectCountryViewModel)object).j();
            object3 = new d(this);
            loginSelectCountryActivity$a = new LoginSelectCountryActivity$a((Function1)object3);
            ((LiveData)object2).j(this, loginSelectCountryActivity$a);
            object = ((SelectCountryViewModel)object).i();
            object2 = new e(this);
            object3 = new LoginSelectCountryActivity$a((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    private static final Unit l0(LoginSelectCountryActivity loginSelectCountryActivity, List list2) {
        if (list2 != null) {
            loginSelectCountryActivity.t0(list2);
        }
        return Unit.a;
    }

    private static final Unit m0(LoginSelectCountryActivity loginSelectCountryActivity, List list2) {
        if (list2 != null) {
            loginSelectCountryActivity.u0(list2);
        }
        return Unit.a;
    }

    private static final Unit n0(LoginSelectCountryActivity loginSelectCountryActivity, xy.a a9) {
        loginSelectCountryActivity.r0(a9);
        return Unit.a;
    }

    private static final Unit o0(LoginSelectCountryActivity loginSelectCountryActivity, Integer n8) {
        loginSelectCountryActivity.q0(n8);
        return Unit.a;
    }

    private static final void p0(LoginSelectCountryActivity loginSelectCountryActivity) {
        KeyboardUtils.e(((i)loginSelectCountryActivity.getMViewBinding()).d);
    }

    private final void q0(Integer n8) {
        if (n8 != null) {
            Object object = ((i)this.getMViewBinding()).d;
            int n9 = n8;
            ((RecyclerView)object).scrollToPosition(n9);
            object = ((i)this.getMViewBinding()).d.getLayoutManager();
            n9 = object instanceof LinearLayoutManager;
            if (n9 != 0) {
                object = (LinearLayoutManager)object;
                int n10 = n8;
                n9 = 0;
                ((LinearLayoutManager)object).scrollToPositionWithOffset(n10, 0);
            }
        }
    }

    private final void r0(xy.a object) {
        if (object != null) {
            object = (Country)((xy.a)object).a();
            this.s0((Country)object);
        }
    }

    private final void s0(Country country) {
        if (country != null) {
            Intent intent = new Intent();
            String string2 = "countryCode";
            intent.putExtra(string2, country);
            int n8 = -1;
            this.setResult(n8, intent);
            this.finish();
        }
    }

    private final void t0(List object) {
        Object object2 = this.a;
        if (object2 == null) {
            Context context = ((Context)this).getApplicationContext();
            SelectCountryViewModel selectCountryViewModel = this.b;
            object2 = new wy.a(context, selectCountryViewModel, (List)object);
            this.a = object2;
            object = ((i)this.getMViewBinding()).d;
            context = ((Context)this).getApplicationContext();
            object2 = new LinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object = ((i)this.getMViewBinding()).d;
            object2 = this.a;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        } else if (object2 != null) {
            ((wy.a)object2).i((List)object);
        }
    }

    private final void u0(List list2) {
        ((i)this.getMViewBinding()).e.setIndexs(list2);
    }

    public void g(String string2) {
        SelectCountryViewModel selectCountryViewModel;
        if (string2 != null && (selectCountryViewModel = this.b) != null) {
            selectCountryViewModel.q(string2);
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

    public i j0() {
        i i8 = i.c(this.getLayoutInflater());
        Intrinsics.g(i8, "inflate(...)");
        return i8;
    }

    public void onClick(View view) {
        this.onBackPressed();
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.initView();
        this.k0((Bundle)object);
        KeyboardUtils.d(this);
        object = ((i)this.getMViewBinding()).d;
        a a9 = new a(this);
        ((View)object).postDelayed(a9, 200L);
    }
}

