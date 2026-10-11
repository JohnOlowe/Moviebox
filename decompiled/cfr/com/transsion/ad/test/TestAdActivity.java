/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.test.TestAdActivity$a;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_config.TestAdMccActivity;
import com.transsion.ad.test.ad_config.TestAdOtherConfigActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdSceneActivity;
import com.transsion.ad.test.ad_example.TestAdAExampleActivity;
import com.transsion.core.utils.ToastUtil;
import ji.p;
import kotlin.jvm.internal.Intrinsics;
import si.a;
import si.b;
import si.c;
import si.d;
import si.e;
import si.f;
import si.g;
import si.h;
import si.i;
import si.j;

public final class TestAdActivity
extends TestBaseActivity {
    public static final TestAdActivity$a b;
    private p a;

    static {
        TestAdActivity$a testAdActivity$a;
        b = testAdActivity$a = new TestAdActivity$a(null);
    }

    public static /* synthetic */ void R(TestAdActivity testAdActivity, View view) {
        TestAdActivity.k0(testAdActivity, view);
    }

    public static /* synthetic */ void T(View view) {
        TestAdActivity.h0(view);
    }

    public static /* synthetic */ void U(TestAdActivity testAdActivity, View view) {
        TestAdActivity.j0(testAdActivity, view);
    }

    public static /* synthetic */ void V(TestAdActivity testAdActivity, View view) {
        TestAdActivity.g0(testAdActivity, view);
    }

    public static /* synthetic */ void W(TestAdActivity testAdActivity, View view) {
        TestAdActivity.f0(testAdActivity, view);
    }

    public static /* synthetic */ void X(Button button, View view) {
        TestAdActivity.i0(button, view);
    }

    public static /* synthetic */ void Y(TestAdActivity testAdActivity, View view) {
        TestAdActivity.c0(testAdActivity, view);
    }

    public static /* synthetic */ void Z(TestAdActivity testAdActivity, View view) {
        TestAdActivity.d0(testAdActivity, view);
    }

    public static /* synthetic */ void a0(TestAdActivity testAdActivity, View view) {
        TestAdActivity.l0(testAdActivity, view);
    }

    public static /* synthetic */ void b0(TestAdActivity testAdActivity, View view) {
        TestAdActivity.e0(testAdActivity, view);
    }

    private static final void c0(TestAdActivity testAdActivity, View object) {
        object = hi.f.a;
        boolean bl = ((hi.f)object).c() ^ true;
        ((hi.f)object).h(bl);
        testAdActivity.m0();
    }

    private static final void d0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdPsOfferActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private static final void e0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdOtherConfigActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private static final void f0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdAExampleActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private static final void g0(TestAdActivity testAdActivity, View object) {
        object = hi.f.a;
        Boolean bl = ((hi.f)object).a() ^ true;
        ((hi.f)object).f(bl);
        testAdActivity.m0();
    }

    private static final void h0(View object) {
        object = com.transsion.ad.strategy.f.a;
        MMKV mMKV = ((com.transsion.ad.strategy.f)object).c();
        String string2 = "";
        mMKV.putString("non_ad_scene_version", string2);
        ((com.transsion.ad.strategy.f)object).c().putString("non_ad_plan_version", string2);
        ToastUtil.f("\u5df2\u91cd\u7f6e\u7248\u672c\u53f7\u7f13\u5b58\uff0c\u8bf7\u91cd\u542f\u5e94\u7528\u6d4b\u8bd5\u6548\u679c\u3002");
    }

    private static final void i0(Button button, View object) {
        object = hi.f.a;
        Comparable<Boolean> comparable = ((hi.f)object).d();
        if (comparable != null) {
            boolean bl = (Boolean)comparable ^ true;
            comparable = bl;
        } else {
            boolean bl = false;
            comparable = null;
        }
        ((hi.f)object).i((Boolean)comparable);
        object = ((hi.f)object).d();
        comparable = new Comparable<Boolean>();
        ((StringBuilder)comparable).append("\u672a\u547d\u4e2d\u7684\u5e7f\u544a\u8ba1\u5212 \u8f93\u51fa\u65e5\u5fd7 = ");
        ((StringBuilder)comparable).append(object);
        object = ((StringBuilder)comparable).toString();
        button.setText((CharSequence)object);
    }

    private static final void j0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdMccActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private static final void k0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdSceneActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private static final void l0(TestAdActivity testAdActivity, View object) {
        object = new Intent(testAdActivity, TestAdPlansActivity.class);
        ((Context)testAdActivity).startActivity((Intent)object);
    }

    private final void m0() {
        Object object = this.a;
        boolean bl = false;
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).e;
        hi.f f9 = hi.f.a;
        boolean bl2 = f9.c();
        String string3 = bl2 ? "isGlobalAdOff = true" : "isGlobalAdOff = false";
        ((TextView)object).setText(string3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((p)object2).b;
        bl = f9.a();
        object2 = bl ? "AdConfigHost = test" : "AdConfigHost = release";
        ((TextView)object).setText((CharSequence)object2);
    }

    public String getLogTag() {
        return "ad_";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = p.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).b();
        this.setContentView((View)object);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).e;
        this.m0();
        Object object3 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).b;
        this.m0();
        object3 = new b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).j;
        object3 = new c();
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).g;
        object3 = new d((Button)object);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object3 = hi.f.a.d();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "\u672a\u547d\u4e2d\u7684\u5e7f\u544a\u8ba1\u5212 \u8f93\u51fa\u65e5\u5fd7 = ";
        stringBuilder.append(string3);
        stringBuilder.append(object3);
        object3 = stringBuilder.toString();
        ((TextView)object).setText((CharSequence)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).f;
        object3 = new e(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).k;
        object3 = new f(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).d;
        object3 = new g(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).i;
        object3 = new h(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((p)object).h;
        object3 = new i(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((p)object2).c;
        object2 = new j(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

