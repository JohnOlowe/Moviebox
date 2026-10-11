package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import com.transsion.ad.strategy.r;
import com.transsion.ad.test.TestBaseActivity;
import ji.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi.b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestViewMeasureActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "Lcom/transsion/ad/strategy/r$a;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "isVisible", "onVisibilityChanged", "(Z)V", "Landroid/view/View;", "getVisibilityView", "()Landroid/view/View;", "Lji/c0;", "a", "Lji/c0;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestViewMeasureActivity extends TestBaseActivity implements r.a {

    /* renamed from: a  reason: collision with root package name */
    private c0 f51684a;

    /* access modifiers changed from: private */
    public static final void U(TestViewMeasureActivity testViewMeasureActivity, View view) {
        c0 c0Var = testViewMeasureActivity.f51684a;
        if (c0Var == null) {
            Intrinsics.z("binding");
            c0Var = null;
        }
        c0Var.f62061c.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void V(TestViewMeasureActivity testViewMeasureActivity, View view) {
        c0 c0Var = testViewMeasureActivity.f51684a;
        if (c0Var == null) {
            Intrinsics.z("binding");
            c0Var = null;
        }
        c0Var.f62061c.setVisibility(0);
    }

    public String getLogTag() {
        return "view_measure";
    }

    public double getVisibilityThreshold() {
        return r.a.C0659a.a(this);
    }

    public View getVisibilityView() {
        c0 c0Var = this.f51684a;
        if (c0Var == null) {
            Intrinsics.z("binding");
            c0Var = null;
        }
        View view = c0Var.f62060b;
        Intrinsics.g(view, "viewBottom");
        return view;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c0 c11 = c0.c(getLayoutInflater());
        this.f51684a = c11;
        c0 c0Var = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        r.f51598a.g(this);
        c0 c0Var2 = this.f51684a;
        if (c0Var2 == null) {
            Intrinsics.z("binding");
            c0Var2 = null;
        }
        c0Var2.f62061c.setOnClickListener(new h0(this));
        c0 c0Var3 = this.f51684a;
        if (c0Var3 == null) {
            Intrinsics.z("binding");
        } else {
            c0Var = c0Var3;
        }
        c0Var.f62060b.setOnClickListener(new i0(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        r.f51598a.n(this);
    }

    public void onVisibilityChanged(boolean z10) {
        String classTag = getClassTag();
        b.a.c(this, 0, classTag + " --> onVisibilityChanged() --> isVisible = " + z10, (String) null, false, 13, (Object) null);
    }
}
