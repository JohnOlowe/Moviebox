package com.transsion.ad.test;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.test.ad_config.TestAdMccActivity;
import com.transsion.ad.test.ad_config.TestAdOtherConfigActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdSceneActivity;
import com.transsion.ad.test.ad_example.TestAdAExampleActivity;
import com.transsion.core.utils.ToastUtil;
import hi.f;
import ji.p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import si.b;
import si.c;
import si.d;
import si.e;
import si.g;
import si.h;
import si.i;
import si.j;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/transsion/ad/test/TestAdActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "m0", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lji/p;", "a", "Lji/p;", "binding", "b", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdActivity extends TestBaseActivity {

    /* renamed from: b  reason: collision with root package name */
    public static final a f51608b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private p f51609a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(AppCompatActivity appCompatActivity) {
            Intrinsics.h(appCompatActivity, "activity");
            appCompatActivity.startActivity(new Intent(appCompatActivity, TestAdActivity.class));
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void c0(TestAdActivity testAdActivity, View view) {
        f fVar = f.f61639a;
        fVar.h(!fVar.c());
        testAdActivity.m0();
    }

    /* access modifiers changed from: private */
    public static final void d0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdPsOfferActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void e0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdOtherConfigActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void f0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdAExampleActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void g0(TestAdActivity testAdActivity, View view) {
        f fVar = f.f61639a;
        fVar.f(Boolean.valueOf(!fVar.a()));
        testAdActivity.m0();
    }

    /* access modifiers changed from: private */
    public static final void h0(View view) {
        com.transsion.ad.strategy.f fVar = com.transsion.ad.strategy.f.f51590a;
        fVar.c().putString("non_ad_scene_version", "");
        fVar.c().putString("non_ad_plan_version", "");
        ToastUtil.f("已重置版本号缓存，请重启应用测试效果。");
    }

    /* access modifiers changed from: private */
    public static final void i0(Button button, View view) {
        Boolean bool;
        f fVar = f.f61639a;
        Boolean d11 = fVar.d();
        if (d11 != null) {
            bool = Boolean.valueOf(!d11.booleanValue());
        } else {
            bool = null;
        }
        fVar.i(bool);
        Boolean d12 = fVar.d();
        button.setText("未命中的广告计划 输出日志 = " + d12);
    }

    /* access modifiers changed from: private */
    public static final void j0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdMccActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void k0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdSceneActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void l0(TestAdActivity testAdActivity, View view) {
        testAdActivity.startActivity(new Intent(testAdActivity, TestAdPlansActivity.class));
    }

    private final void m0() {
        String str;
        String str2;
        p pVar = this.f51609a;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.z("binding");
            pVar = null;
        }
        Button button = pVar.f62179e;
        f fVar = f.f61639a;
        if (fVar.c()) {
            str = "isGlobalAdOff = true";
        } else {
            str = "isGlobalAdOff = false";
        }
        button.setText(str);
        p pVar3 = this.f51609a;
        if (pVar3 == null) {
            Intrinsics.z("binding");
        } else {
            pVar2 = pVar3;
        }
        Button button2 = pVar2.f62176b;
        if (fVar.a()) {
            str2 = "AdConfigHost = test";
        } else {
            str2 = "AdConfigHost = release";
        }
        button2.setText(str2);
    }

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p c11 = p.c(getLayoutInflater());
        this.f51609a = c11;
        p pVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        p pVar2 = this.f51609a;
        if (pVar2 == null) {
            Intrinsics.z("binding");
            pVar2 = null;
        }
        Button button = pVar2.f62179e;
        m0();
        button.setOnClickListener(new si.a(this));
        p pVar3 = this.f51609a;
        if (pVar3 == null) {
            Intrinsics.z("binding");
            pVar3 = null;
        }
        Button button2 = pVar3.f62176b;
        m0();
        button2.setOnClickListener(new b(this));
        p pVar4 = this.f51609a;
        if (pVar4 == null) {
            Intrinsics.z("binding");
            pVar4 = null;
        }
        pVar4.f62184j.setOnClickListener(new c());
        p pVar5 = this.f51609a;
        if (pVar5 == null) {
            Intrinsics.z("binding");
            pVar5 = null;
        }
        Button button3 = pVar5.f62181g;
        button3.setOnClickListener(new d(button3));
        button3.setText("未命中的广告计划 输出日志 = " + f.f61639a.d());
        p pVar6 = this.f51609a;
        if (pVar6 == null) {
            Intrinsics.z("binding");
            pVar6 = null;
        }
        pVar6.f62180f.setOnClickListener(new e(this));
        p pVar7 = this.f51609a;
        if (pVar7 == null) {
            Intrinsics.z("binding");
            pVar7 = null;
        }
        pVar7.f62185k.setOnClickListener(new si.f(this));
        p pVar8 = this.f51609a;
        if (pVar8 == null) {
            Intrinsics.z("binding");
            pVar8 = null;
        }
        pVar8.f62178d.setOnClickListener(new g(this));
        p pVar9 = this.f51609a;
        if (pVar9 == null) {
            Intrinsics.z("binding");
            pVar9 = null;
        }
        pVar9.f62183i.setOnClickListener(new h(this));
        p pVar10 = this.f51609a;
        if (pVar10 == null) {
            Intrinsics.z("binding");
            pVar10 = null;
        }
        pVar10.f62182h.setOnClickListener(new i(this));
        p pVar11 = this.f51609a;
        if (pVar11 == null) {
            Intrinsics.z("binding");
        } else {
            pVar = pVar11;
        }
        pVar.f62177c.setOnClickListener(new j(this));
    }
}
