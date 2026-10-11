package com.transsion.ad.test.ad_example;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import ji.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdAExampleActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "e0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lji/j;", "a", "Lji/j;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdAExampleActivity extends AppCompatActivity {

    /* renamed from: a  reason: collision with root package name */
    private j f51633a;

    private final void e0() {
        j jVar = this.f51633a;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.z("binding");
            jVar = null;
        }
        jVar.f62155m.setOnClickListener(new a(this));
        j jVar3 = this.f51633a;
        if (jVar3 == null) {
            Intrinsics.z("binding");
            jVar3 = null;
        }
        jVar3.f62153k.setOnClickListener(new f(this));
        j jVar4 = this.f51633a;
        if (jVar4 == null) {
            Intrinsics.z("binding");
            jVar4 = null;
        }
        jVar4.f62154l.setOnClickListener(new g(this));
        j jVar5 = this.f51633a;
        if (jVar5 == null) {
            Intrinsics.z("binding");
            jVar5 = null;
        }
        jVar5.f62148f.setOnClickListener(new h(this));
        j jVar6 = this.f51633a;
        if (jVar6 == null) {
            Intrinsics.z("binding");
            jVar6 = null;
        }
        jVar6.f62146d.setOnClickListener(new i(this));
        j jVar7 = this.f51633a;
        if (jVar7 == null) {
            Intrinsics.z("binding");
            jVar7 = null;
        }
        jVar7.f62149g.setOnClickListener(new j(this));
        j jVar8 = this.f51633a;
        if (jVar8 == null) {
            Intrinsics.z("binding");
            jVar8 = null;
        }
        jVar8.f62150h.setOnClickListener(new k(this));
        j jVar9 = this.f51633a;
        if (jVar9 == null) {
            Intrinsics.z("binding");
            jVar9 = null;
        }
        jVar9.f62151i.setOnClickListener(new l(this));
        j jVar10 = this.f51633a;
        if (jVar10 == null) {
            Intrinsics.z("binding");
            jVar10 = null;
        }
        jVar10.f62152j.setOnClickListener(new b(this));
        j jVar11 = this.f51633a;
        if (jVar11 == null) {
            Intrinsics.z("binding");
            jVar11 = null;
        }
        jVar11.f62144b.setOnClickListener(new c(this));
        j jVar12 = this.f51633a;
        if (jVar12 == null) {
            Intrinsics.z("binding");
            jVar12 = null;
        }
        jVar12.f62145c.setOnClickListener(new d(this));
        j jVar13 = this.f51633a;
        if (jVar13 == null) {
            Intrinsics.z("binding");
        } else {
            jVar2 = jVar13;
        }
        jVar2.f62147e.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void f0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestViewMeasureActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void g0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdSplashActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void h0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdIrregularViewActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void i0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdH5Activity.class));
    }

    /* access modifiers changed from: private */
    public static final void j0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdVideoActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void k0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdInterstitialActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void l0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdBannerActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void m0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdNativeActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void n0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdNativeMultipleActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void o0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdNativeListActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void p0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdNativeSspActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void q0(TestAdAExampleActivity testAdAExampleActivity, View view) {
        testAdAExampleActivity.startActivity(new Intent(testAdAExampleActivity, TestAdIconActivity.class));
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j c11 = j.c(getLayoutInflater());
        this.f51633a = c11;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        e0();
    }
}
