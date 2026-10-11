/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdIrregularViewActivity$a;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import java.util.ArrayList;
import java.util.List;
import ji.o;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdIrregularViewActivity
extends TestBaseActivity {
    private o a;

    public String getLogTag() {
        return "ad_fb";
    }

    protected void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        this.a = object = o.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((o)object).b();
        this.setContentView((View)object);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((o)object).b;
        Object object3 = "MBNativeTestId";
        ((AbsBiddingBuyOutView)object).setSceneId((String)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((o)object).b.loadAd();
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((o)object).c;
        object3 = new ArrayList();
        TestAdIrregularViewActivity$a testAdIrregularViewActivity$a = null;
        for (int i8 = 0; i8 < (n8 = 200); ++i8) {
            CharSequence charSequence = new StringBuilder();
            String string3 = "\u6211\u662f\u8c01 \u6211\u5728\u54ea\u91cc \u6211\u8981\u5e72\u4ec0\u4e48 ";
            charSequence.append(string3);
            charSequence.append(i8);
            charSequence = charSequence.toString();
            object3.add(charSequence);
        }
        testAdIrregularViewActivity$a = new TestAdIrregularViewActivity$a((List)object3);
        ((RecyclerView)object).setAdapter(testAdIrregularViewActivity$a);
        object3 = new LinearLayoutManager(this);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((o)object).b;
        object3 = this.a;
        if (object3 == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object3;
        }
        object2 = ((o)object2).c;
        ((BiddingFloatingIrregularAnimationView)object).setRecyclerView((RecyclerView)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        o o8 = this.a;
        if (o8 == null) {
            Intrinsics.z("binding");
            o8 = null;
        }
        o8.b.onAdViewDestroy();
    }
}

