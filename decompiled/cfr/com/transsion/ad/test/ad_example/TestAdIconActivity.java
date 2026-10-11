/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdIconActivity$a;
import com.transsion.ad.test.ad_example.TestAdIconActivity$b;
import com.transsion.ad.test.ad_example.TestAdIconActivity$c;
import com.transsion.ad.test.ad_example.TestAdIconActivity$onCreate$2;
import di.a;
import java.util.ArrayList;
import java.util.List;
import ji.m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class TestAdIconActivity
extends TestBaseActivity {
    private TestAdIconActivity$a a;
    private m b;
    private BiddingIconAdManager c;
    private final List d;
    private final a e;

    public TestAdIconActivity() {
        Object object = new BiddingIconAdManager();
        this.c = object;
        object = new ArrayList();
        this.d = object;
        this.e = object = new TestAdIconActivity$b(this);
    }

    public static final /* synthetic */ BiddingIconAdManager R(TestAdIconActivity testAdIconActivity) {
        return testAdIconActivity.c;
    }

    public static final /* synthetic */ TestAdIconActivity$a T(TestAdIconActivity testAdIconActivity) {
        return testAdIconActivity.a;
    }

    public static final /* synthetic */ a U(TestAdIconActivity testAdIconActivity) {
        return testAdIconActivity.e;
    }

    public String getLogTag() {
        return "ad_ic";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = m.c(this.getLayoutInflater());
        Object object2 = "binding";
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((m)object).b();
        this.setContentView((View)object);
        object = this.b;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((m)object).b;
        Object object3 = this.c;
        this.a = object2 = new TestAdIconActivity$a((BiddingIconAdManager)object3);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        object2 = new LinearLayoutManager(this, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object2 = new TestAdIconActivity$c();
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        object3 = v.a(this);
        TestAdIconActivity$onCreate$2 testAdIconActivity$onCreate$2 = new TestAdIconActivity$onCreate$2(this, null);
        i.d((n0)object3, null, null, testAdIconActivity$onCreate$2, 3, null);
    }
}

