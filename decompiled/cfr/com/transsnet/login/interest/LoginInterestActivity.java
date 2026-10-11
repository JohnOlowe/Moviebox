/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsnet.login.R$array;
import com.transsnet.login.interest.LoginInterestActivity$a;
import com.transsnet.login.interest.LoginInterestViewModel;
import com.transsnet.login.interest.a;
import com.transsnet.login.interest.b;
import com.transsnet.login.interest.c;
import com.transsnet.login.interest.d;
import com.transsnet.login.interest.f;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class LoginInterestActivity
extends BaseActivity {
    private LoginInterestViewModel a;
    private f b;

    public static /* synthetic */ void e0(LoginInterestActivity loginInterestActivity, View view) {
        LoginInterestActivity.j0(loginInterestActivity, view);
    }

    public static /* synthetic */ Unit f0(LoginInterestActivity loginInterestActivity, String string2) {
        return LoginInterestActivity.n0(loginInterestActivity, string2);
    }

    public static /* synthetic */ Unit g0(LoginInterestActivity loginInterestActivity, List list2) {
        return LoginInterestActivity.k0(loginInterestActivity, list2);
    }

    public static /* synthetic */ void h0(LoginInterestActivity loginInterestActivity, View view) {
        LoginInterestActivity.l0(loginInterestActivity, view);
    }

    private final void initView() {
        Object object = vy.d.a.b();
        int n8 = 1;
        ((MMKV)object).putBoolean("login_interest_show", n8 != 0);
        object = ((zy.d)this.getMViewBinding()).d;
        Object object2 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.getResources();
        int n9 = R$array.interest;
        object = ((Resources)object).getStringArray(n9);
        Intrinsics.g(object, "getStringArray(...)");
        object = ArraysKt.K0((Object[])object);
        b b9 = new b(this);
        this.b = object2 = new f((List)object, b9);
        object = ((zy.d)this.getMViewBinding()).c;
        object2 = new c(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((zy.d)this.getMViewBinding()).b;
        object2 = new FlexboxLayoutManager(this);
        ((FlexboxLayoutManager)object2).c0(0);
        ((FlexboxLayoutManager)object2).d0(n8);
        ((FlexboxLayoutManager)object2).e0(0);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object2 = this.b;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
    }

    private static final void j0(LoginInterestActivity loginInterestActivity, View view) {
        loginInterestActivity.setResult(0);
        loginInterestActivity.finish();
    }

    private static final Unit k0(LoginInterestActivity callback, List list2) {
        Intrinsics.h(list2, "it");
        callback = ((zy.d)((BaseCommonActivity)callback).getMViewBinding()).c;
        boolean bl = ((Collection)list2).isEmpty() ^ true;
        ((View)callback).setEnabled(bl);
        return Unit.a;
    }

    private static final void l0(LoginInterestActivity object, View object2) {
        object2 = ((LoginInterestActivity)object).a;
        if (object2 != null) {
            object = ((LoginInterestActivity)object).b;
            object = object != null ? ((f)object).h() : null;
            ((LoginInterestViewModel)object2).e((List)object);
        }
    }

    private final void m0() {
        Object object = new v0(this);
        Object object2 = LoginInterestViewModel.class;
        this.a = object = (LoginInterestViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object = ((LoginInterestViewModel)object).d();
            object2 = new d(this);
            LoginInterestActivity$a loginInterestActivity$a = new LoginInterestActivity$a((Function1)object2);
            ((LiveData)object).j(this, loginInterestActivity$a);
        }
    }

    private static final Unit n0(LoginInterestActivity loginInterestActivity, String string2) {
        loginInterestActivity.setResult(-1);
        loginInterestActivity.finish();
        return Unit.a;
    }

    public zy.d i0() {
        zy.d d9 = zy.d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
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

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.m0();
        this.initView();
    }
}

