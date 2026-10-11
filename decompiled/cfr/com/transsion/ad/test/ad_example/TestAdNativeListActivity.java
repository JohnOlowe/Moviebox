/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$a;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$loadMore$1;
import com.transsion.ad.test.ad_example.y;
import com.transsion.ad.test.ad_example.z;
import java.util.LinkedHashMap;
import java.util.Map;
import ji.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import r6.f;

public final class TestAdNativeListActivity
extends TestBaseActivity {
    private t a;
    private TestAdNativeListActivity$a b;
    private BiddingListManager c;

    public static /* synthetic */ void R(TestAdNativeListActivity testAdNativeListActivity) {
        TestAdNativeListActivity.Y(testAdNativeListActivity);
    }

    public static /* synthetic */ Unit T(TestAdNativeListActivity testAdNativeListActivity, int n8, BiddingNativeManager biddingNativeManager) {
        return TestAdNativeListActivity.W(testAdNativeListActivity, n8, biddingNativeManager);
    }

    public static final /* synthetic */ TestAdNativeListActivity$a U(TestAdNativeListActivity testAdNativeListActivity) {
        return testAdNativeListActivity.b;
    }

    private final void V() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((t)object).b;
        biddingListManager.F((RecyclerView)object);
        object = v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("MBNativeTestId");
        object = new LinkedHashMap();
        biddingListManager.B((Map)object);
        object = new y(this);
        biddingListManager.z((Function2)object);
        this.c = biddingListManager;
    }

    private static final Unit W(TestAdNativeListActivity object, int n8, BiddingNativeManager biddingNativeManager) {
        int n9;
        Intrinsics.h(biddingNativeManager, "current");
        Object object2 = ((TestAdNativeListActivity)object).b;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n9 = object2.size();
        } else {
            n9 = 0;
            object2 = null;
        }
        String string2 = "";
        TestAdNativeListActivity$b testAdNativeListActivity$b = new TestAdNativeListActivity$b(string2, biddingNativeManager);
        if (n8 < n9) {
            object = ((TestAdNativeListActivity)object).b;
            if (object != null) {
                ((BaseQuickAdapter)object).n(n8, testAdNativeListActivity$b);
            }
        } else {
            object = ((TestAdNativeListActivity)object).b;
            if (object != null) {
                ((BaseQuickAdapter)object).p(testAdNativeListActivity$b);
            }
        }
        return Unit.a;
    }

    private final void X() {
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((t)object).b;
        Object object2 = new LinearLayoutManager(this);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object2 = new TestAdNativeListActivity$a();
        f f9 = ((BaseQuickAdapter)object2).h0();
        boolean bl = true;
        f9.z(bl);
        ((BaseQuickAdapter)object2).h0().B(bl);
        f9 = ((BaseQuickAdapter)object2).h0();
        z z8 = new z(this);
        f9.D(z8);
        this.b = object2;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        this.Z();
    }

    private static final void Y(TestAdNativeListActivity testAdNativeListActivity) {
        testAdNativeListActivity.Z();
    }

    private final void Z() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        TestAdNativeListActivity$loadMore$1 testAdNativeListActivity$loadMore$1 = new TestAdNativeListActivity$loadMore$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, testAdNativeListActivity$loadMore$1, 3, null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = t.c(this.getLayoutInflater());
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((t)object).b();
        this.setContentView((View)object);
        this.V();
        this.X();
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.c;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }
}

