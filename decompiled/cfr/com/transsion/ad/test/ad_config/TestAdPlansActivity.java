/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_config.TestAdPlanDetailActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$AdPlansAdapter;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$1$1;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4;
import com.transsion.ad.test.ad_config.e;
import com.transsion.ad.test.ad_config.f;
import java.io.Serializable;
import ji.x;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import p6.d;

public final class TestAdPlansActivity
extends TestBaseActivity {
    private x a;

    public static /* synthetic */ void R(TestAdPlansActivity testAdPlansActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TestAdPlansActivity.W(testAdPlansActivity, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void T(TestAdPlansActivity testAdPlansActivity, View view) {
        TestAdPlansActivity.V(testAdPlansActivity, view);
    }

    public static final /* synthetic */ x U(TestAdPlansActivity testAdPlansActivity) {
        return testAdPlansActivity.a;
    }

    private static final void V(TestAdPlansActivity testAdPlansActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdPlansActivity);
        TestAdPlansActivity$onCreate$1$1 testAdPlansActivity$onCreate$1$1 = new TestAdPlansActivity$onCreate$1$1(null);
        i.d(lifecycleCoroutineScope, null, null, testAdPlansActivity$onCreate$1$1, 3, null);
    }

    private static final void W(TestAdPlansActivity testAdPlansActivity, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getData().get(n8);
        boolean bl = object instanceof MbAdDbPlans;
        object = bl ? (MbAdDbPlans)object : null;
        if (object != null) {
            object2 = new Intent(testAdPlansActivity, TestAdPlanDetailActivity.class);
            String string3 = "MbAdDbPlans";
            ((Intent)object2).putExtra(string3, (Serializable)object);
            ((Context)testAdPlansActivity).startActivity((Intent)object2);
        }
    }

    public String getLogTag() {
        return "ad_";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = x.c(this.getLayoutInflater());
        Object object2 = "binding";
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((x)object).b();
        this.setContentView((View)object);
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((x)object).b;
        Object object3 = new e(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = new TestAdPlansActivity$AdPlansAdapter();
        object3 = this.a;
        if (object3 == null) {
            Intrinsics.z((String)object2);
            object3 = null;
        }
        object2 = ((x)object3).c;
        object3 = new LinearLayoutManager(this);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        object2 = new f(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        object3 = v.a(this);
        TestAdPlansActivity$onCreate$4 testAdPlansActivity$onCreate$4 = new TestAdPlansActivity$onCreate$4((TestAdPlansActivity$AdPlansAdapter)object, this, null);
        i.d((n0)object3, null, null, testAdPlansActivity$onCreate$4, 3, null);
    }
}

