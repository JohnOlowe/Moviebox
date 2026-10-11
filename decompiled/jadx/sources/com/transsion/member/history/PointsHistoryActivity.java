package com.transsion.member.history;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.member.R$id;
import com.transsion.member.R$string;
import com.transsion.member.bean.PointsHistoryData;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import wm.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/transsion/member/history/PointsHistoryActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lwm/b;", "<init>", "()V", "", "i0", "()Ljava/lang/String;", "", "isTranslucent", "()Z", "r0", "", "o0", "p0", "n0", "s0", "retryLoadData", "I0", "()Lwm/b;", "t0", "Lcom/transsion/member/history/PointsHistoryViewModel;", "i", "Lkotlin/Lazy;", "H0", "()Lcom/transsion/member/history/PointsHistoryViewModel;", "mViewModel", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PointsHistoryActivity extends BaseNewActivity<b> {

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f55480i = new ViewModelLazy(Reflection.b(PointsHistoryViewModel.class), new PointsHistoryActivity$special$$inlined$viewModels$default$2(this), new PointsHistoryActivity$special$$inlined$viewModels$default$1(this), new PointsHistoryActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55481a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55481a = function1;
        }

        public final Function a() {
            return this.f55481a;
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
            this.f55481a.invoke(obj);
        }
    }

    private final PointsHistoryViewModel H0() {
        return (PointsHistoryViewModel) this.f55480i.getValue();
    }

    /* access modifiers changed from: private */
    public static final void J0(PointsHistoryActivity pointsHistoryActivity, View view) {
        pointsHistoryActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit K0(PointsHistoryActivity pointsHistoryActivity, PointsHistoryData pointsHistoryData) {
        String str;
        AppCompatTextView appCompatTextView = ((b) pointsHistoryActivity.getMViewBinding()).f64024d;
        if (pointsHistoryData == null || (str = pointsHistoryData.getCoinBalance()) == null) {
            str = "0";
        }
        appCompatTextView.setText(str);
        return Unit.f74408a;
    }

    /* renamed from: I0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        ((b) getMViewBinding()).f64023c.f64163c.setText(getString(R$string.points_history_title));
        ((b) getMViewBinding()).f64023c.f64162b.setOnClickListener(new a(this));
        LinearLayoutCompat b11 = ((b) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.e(b11);
        v0();
        ImmersionBar.with((Activity) this).statusBarDarkFont(false).init();
    }

    public void p0() {
        H0().e().j(this, new a(new b(this)));
    }

    public boolean r0() {
        return false;
    }

    public void t0() {
        super.t0();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        p11.s(R$id.container, PointsHistoryFragment.f55482e.a());
        p11.j();
    }

    public void n0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
