/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$a;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$4$1;
import com.transsion.ad.test.ad_config.g;
import com.transsion.ad.test.ad_config.h;
import com.transsion.ad.test.ad_config.i;
import hi.f;
import ji.y;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdPsOfferActivity
extends TestBaseActivity {
    private y a;

    public static /* synthetic */ void R(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        TestAdPsOfferActivity.Y(testAdPsOfferActivity, view);
    }

    public static /* synthetic */ void T(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        TestAdPsOfferActivity.W(testAdPsOfferActivity, view);
    }

    public static /* synthetic */ void U(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        TestAdPsOfferActivity.X(testAdPsOfferActivity, view);
    }

    public static final /* synthetic */ y V(TestAdPsOfferActivity testAdPsOfferActivity) {
        return testAdPsOfferActivity.a;
    }

    private static final void W(TestAdPsOfferActivity testAdPsOfferActivity, View object) {
        object = f.a;
        boolean bl = ((f)object).e() ^ true;
        ((f)object).j(bl);
        testAdPsOfferActivity.Z();
    }

    private static final void X(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdPsOfferActivity);
        TestAdPsOfferActivity$onCreate$4$1 testAdPsOfferActivity$onCreate$4$1 = new TestAdPsOfferActivity$onCreate$4$1(testAdPsOfferActivity, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, testAdPsOfferActivity$onCreate$4$1, 3, null);
    }

    private static final void Y(TestAdPsOfferActivity testAdPsOfferActivity, View object) {
        object = f.a;
        boolean bl = ((f)object).b() ^ true;
        ((f)object).g(bl);
        testAdPsOfferActivity.Z();
    }

    private final void Z() {
        Object object = this.a;
        boolean bl = false;
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((y)object).b;
        f f9 = f.a;
        boolean bl2 = f9.e();
        String string3 = bl2 ? "releasePsApi = true" : "releasePsApi = false";
        ((TextView)object).setText(string3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((y)object2).d;
        bl = f9.b();
        object2 = bl ? "detailRequestLog = true" : "detailRequestLog = false";
        ((TextView)object).setText((CharSequence)object2);
    }

    public String getLogTag() {
        return "ad_ps_d";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = y.c(this.getLayoutInflater());
        Object object2 = "binding";
        Object object3 = null;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((y)object).b();
        this.setContentView((View)object);
        object = new TestAdPsOfferActivity$a();
        Object object4 = this.a;
        if (object4 == null) {
            Intrinsics.z((String)object2);
            object4 = null;
        }
        object4 = ((y)object4).e;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ((RecyclerView)object4).setLayoutManager(linearLayoutManager);
        ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        TestAdPsOfferActivity$onCreate$2 testAdPsOfferActivity$onCreate$2 = new TestAdPsOfferActivity$onCreate$2(this, (TestAdPsOfferActivity$a)object, null);
        int n8 = 3;
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, testAdPsOfferActivity$onCreate$2, n8, null);
        this.Z();
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((y)object).b;
        object4 = new g(this);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((y)object).c;
        object4 = new h(this);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object2);
        } else {
            object3 = object;
        }
        object = ((y)object3).d;
        object2 = new i(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

