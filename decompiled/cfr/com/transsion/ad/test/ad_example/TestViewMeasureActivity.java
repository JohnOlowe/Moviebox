/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.ad.strategy.r$a$a;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.h0;
import com.transsion.ad.test.ad_example.i0;
import ji.c0;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class TestViewMeasureActivity
extends TestBaseActivity
implements r$a {
    private c0 a;

    public static /* synthetic */ void R(TestViewMeasureActivity testViewMeasureActivity, View view) {
        TestViewMeasureActivity.U(testViewMeasureActivity, view);
    }

    public static /* synthetic */ void T(TestViewMeasureActivity testViewMeasureActivity, View view) {
        TestViewMeasureActivity.V(testViewMeasureActivity, view);
    }

    private static final void U(TestViewMeasureActivity object, View view) {
        object = ((TestViewMeasureActivity)object).a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        ((c0)object).c.setVisibility(8);
    }

    private static final void V(TestViewMeasureActivity object, View view) {
        object = ((TestViewMeasureActivity)object).a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        ((c0)object).c.setVisibility(0);
    }

    public String getLogTag() {
        return "view_measure";
    }

    public double getVisibilityThreshold() {
        return r$a$a.a(this);
    }

    public View getVisibilityView() {
        Object object = this.a;
        if (object == null) {
            Intrinsics.z("binding");
            object = null;
        }
        object = ((c0)object).b;
        Intrinsics.g(object, "viewBottom");
        return object;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = c0.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((c0)object).b();
        this.setContentView((View)object);
        r.a.g(this);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((c0)object).c;
        h0 h02 = new h0(this);
        ((View)object).setOnClickListener(h02);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((c0)object2).b;
        object2 = new i0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        r.a.n(this);
    }

    public void onVisibilityChanged(boolean bl) {
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onVisibilityChanged() --> isVisible = ");
        stringBuilder.append(bl);
        String string3 = stringBuilder.toString();
        b$a.c(this, 0, string3, null, false, 13, null);
    }
}

