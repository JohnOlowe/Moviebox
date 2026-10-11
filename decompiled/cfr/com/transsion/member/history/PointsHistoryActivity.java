/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.b0;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.member.R$id;
import com.transsion.member.R$string;
import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.history.PointsHistoryActivity$a;
import com.transsion.member.history.PointsHistoryActivity$special$$inlined$viewModels$default$1;
import com.transsion.member.history.PointsHistoryActivity$special$$inlined$viewModels$default$2;
import com.transsion.member.history.PointsHistoryActivity$special$$inlined$viewModels$default$3;
import com.transsion.member.history.PointsHistoryFragment;
import com.transsion.member.history.PointsHistoryViewModel;
import com.transsion.member.history.a;
import com.transsion.member.history.b;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public final class PointsHistoryActivity
extends BaseNewActivity {
    private final Lazy i;

    public PointsHistoryActivity() {
        PointsHistoryActivity$special$$inlined$viewModels$default$1 pointsHistoryActivity$special$$inlined$viewModels$default$1 = new PointsHistoryActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PointsHistoryViewModel.class);
        PointsHistoryActivity$special$$inlined$viewModels$default$2 pointsHistoryActivity$special$$inlined$viewModels$default$2 = new PointsHistoryActivity$special$$inlined$viewModels$default$2(this);
        PointsHistoryActivity$special$$inlined$viewModels$default$3 pointsHistoryActivity$special$$inlined$viewModels$default$3 = new PointsHistoryActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, pointsHistoryActivity$special$$inlined$viewModels$default$2, pointsHistoryActivity$special$$inlined$viewModels$default$1, pointsHistoryActivity$special$$inlined$viewModels$default$3);
        this.i = viewModelLazy;
    }

    public static /* synthetic */ Unit F0(PointsHistoryActivity pointsHistoryActivity, PointsHistoryData pointsHistoryData) {
        return PointsHistoryActivity.K0(pointsHistoryActivity, pointsHistoryData);
    }

    public static /* synthetic */ void G0(PointsHistoryActivity pointsHistoryActivity, View view) {
        PointsHistoryActivity.J0(pointsHistoryActivity, view);
    }

    private final PointsHistoryViewModel H0() {
        return (PointsHistoryViewModel)this.i.getValue();
    }

    private static final void J0(PointsHistoryActivity pointsHistoryActivity, View view) {
        pointsHistoryActivity.finish();
    }

    private static final Unit K0(PointsHistoryActivity callback, PointsHistoryData object) {
        callback = ((wm.b)((BaseCommonActivity)callback).getMViewBinding()).d;
        if (object == null || (object = ((PointsHistoryData)object).getCoinBalance()) == null) {
            object = "0";
        }
        ((TextView)callback).setText((CharSequence)object);
        return Unit.a;
    }

    public wm.b I0() {
        wm.b b9 = wm.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        View view = ((wm.b)this.getMViewBinding()).c.c;
        int n8 = R$string.points_history_title;
        Object object = this.getString(n8);
        ((TextView)view).setText((CharSequence)object);
        view = ((wm.b)this.getMViewBinding()).c.b;
        object = new a(this);
        view.setOnClickListener((View.OnClickListener)object);
        view = ((wm.b)this.getMViewBinding()).b();
        Intrinsics.g(view, "getRoot(...)");
        c.e(view);
        this.v0();
        ImmersionBar.with(this).statusBarDarkFont(false).init();
    }

    public void p0() {
        b0 b02 = this.H0().e();
        b b9 = new b(this);
        PointsHistoryActivity$a pointsHistoryActivity$a = new PointsHistoryActivity$a(b9);
        b02.j(this, pointsHistoryActivity$a);
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    public void t0() {
        super.t0();
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        PointsHistoryFragment pointsHistoryFragment = PointsHistoryFragment.e.a();
        int n8 = R$id.container;
        ((w)object).s(n8, pointsHistoryFragment);
        ((w)object).j();
    }
}

