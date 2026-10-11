package com.transsion.shorttv_pugc.utils;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final a f66649c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Lazy f66650d = LazyKt.b(new c());

    /* renamed from: a  reason: collision with root package name */
    private List f66651a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f66652b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a() {
            return (e) e.f66650d.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void f(FragmentActivity fragmentActivity, e eVar) {
        Insets insets;
        View decorView;
        WindowInsets rootWindowInsets;
        if (!fragmentActivity.isFinishing()) {
            Window window = fragmentActivity.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null) {
                insets = null;
            } else {
                insets = rootWindowInsets.getMandatorySystemGestureInsets();
            }
            if (insets == null || insets.bottom > a0.a(40.0f)) {
                a.C0299a.f(lg.a.f27369a, "ImmVideoHelper", "is open navigation bar 2", false, 4, (Object) null);
                return;
            }
            int a11 = insets.bottom;
            eVar.f66652b = a11;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "ImmVideoHelper", "on get navigation gesture height = " + a11, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final e g() {
        return new e();
    }

    public final List d() {
        return this.f66651a;
    }

    public final void e(FragmentActivity fragmentActivity) {
        View view;
        Intrinsics.h(fragmentActivity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            this.f66652b = 0;
        } else if (d.a() > 50) {
            a.C0299a.f(lg.a.f27369a, "ImmVideoHelper", "is open navigation bar", false, 4, (Object) null);
            this.f66652b = 0;
        } else {
            Window window = fragmentActivity.getWindow();
            if (window != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                view.post(new d(fragmentActivity, this));
            }
        }
    }
}
