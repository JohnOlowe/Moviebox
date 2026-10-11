/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.payment.lib.f;
import com.transsion.rewardscenter.model.RewardsCenterModel$claim$1;
import com.transsion.rewardscenter.model.RewardsCenterModel$claimVip$1;
import com.transsion.rewardscenter.model.RewardsCenterModel$drawTask$1;
import com.transsion.rewardscenter.model.RewardsCenterModel$fetchRewardsCenterData$1;
import com.transsion.rewardscenter.model.RewardsCenterModel$payment$1;
import com.transsion.rewardscenter.model.RewardsCenterModel$submitAndClaim$1;
import com.transsion.rewardscenter.model.e;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.Banner;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.User;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import up.a;
import zg.c;

public final class RewardsCenterModel
extends b {
    private final Lazy b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private String j;
    private final b0 k;

    public RewardsCenterModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new e();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        Boolean bl = Boolean.FALSE;
        this.h = object = new b0(bl);
        this.i = object = new b0();
        this.k = object = new b0();
    }

    public static /* synthetic */ a c() {
        return RewardsCenterModel.z();
    }

    public static final /* synthetic */ a d(RewardsCenterModel rewardsCenterModel) {
        return rewardsCenterModel.s();
    }

    public static /* synthetic */ void h(RewardsCenterModel rewardsCenterModel, String string2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        rewardsCenterModel.g(string2, bl);
    }

    public static /* synthetic */ void j(RewardsCenterModel rewardsCenterModel, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        rewardsCenterModel.i(function0);
    }

    private final a s() {
        return (a)this.b.getValue();
    }

    private static final a z() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void A(String string2) {
        this.j = string2;
    }

    public final void B(String string2, String string3, String string4) {
        int n8;
        Intrinsics.h(string2, "cc");
        Intrinsics.h(string3, "number");
        Object object = "iso";
        Intrinsics.h(string4, (String)object);
        String string5 = this.j;
        if (string5 != null && (n8 = string5.length()) != 0) {
            object = u0.a(this);
            RewardsCenterModel$submitAndClaim$1 rewardsCenterModel$submitAndClaim$1 = new RewardsCenterModel$submitAndClaim$1(this, string5, string2, string3, string4, null);
            int n9 = 3;
            kotlinx.coroutines.i.d((n0)object, null, null, rewardsCenterModel$submitAndClaim$1, n9, null);
        }
    }

    public final void C(int n8) {
        Object object;
        Object object2 = object = this.d.f();
        object2 = (User)object;
        if (object2 == null) {
            return;
        }
        object = this.d;
        User user = User.copy$default((User)object2, n8, null, null, false, 14, null);
        ((b0)object).q(user);
    }

    public final void e(String string2) {
        Intrinsics.h(string2, "drawResultId");
        n0 n02 = u0.a(this);
        RewardsCenterModel$claim$1 rewardsCenterModel$claim$1 = new RewardsCenterModel$claim$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, rewardsCenterModel$claim$1, 3, null);
    }

    public final void f(String string2) {
        Intrinsics.h(string2, "drawResultId");
        n0 n02 = u0.a(this);
        RewardsCenterModel$claimVip$1 rewardsCenterModel$claimVip$1 = new RewardsCenterModel$claimVip$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, rewardsCenterModel$claimVip$1, 3, null);
    }

    public final void g(String string2, boolean bl) {
        n0 n02 = u0.a(this);
        RewardsCenterModel$drawTask$1 rewardsCenterModel$drawTask$1 = new RewardsCenterModel$drawTask$1(this, string2, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, rewardsCenterModel$drawTask$1, 3, null);
    }

    public final void i(Function0 function0) {
        n0 n02 = u0.a(this);
        RewardsCenterModel$fetchRewardsCenterData$1 rewardsCenterModel$fetchRewardsCenterData$1 = new RewardsCenterModel$fetchRewardsCenterData$1(function0, this, null);
        kotlinx.coroutines.i.d(n02, null, null, rewardsCenterModel$fetchRewardsCenterData$1, 3, null);
    }

    public final String k() {
        Object object = (Lottery)this.c.f();
        object = object != null ? ((Lottery)object).getActivityId() : null;
        return object;
    }

    public final SkuPoint l() {
        Serializable serializable = (Lottery)this.c.f();
        serializable = serializable != null && (serializable = ((Lottery)serializable).getBanner()) != null ? ((Banner)serializable).getSku() : null;
        return serializable;
    }

    public final b0 m() {
        return this.i;
    }

    public final b0 n() {
        return this.k;
    }

    public final b0 o() {
        return this.h;
    }

    public final b0 p() {
        return this.c;
    }

    public final String q() {
        return this.j;
    }

    public final b0 r() {
        return this.e;
    }

    public final b0 t() {
        return this.g;
    }

    public final String u() {
        Object object = (Lottery)this.c.f();
        object = object != null && (object = ((Lottery)object).getBanner()) != null ? ((Banner)object).getSkuId() : null;
        return object;
    }

    public final b0 v() {
        return this.f;
    }

    public final User w() {
        return (User)this.d.f();
    }

    public final b0 x() {
        return this.d;
    }

    public final void y(AppCompatActivity appCompatActivity, String string2, int n8) {
        Object object = string2;
        String string3 = "activity";
        Intrinsics.h(appCompatActivity, string3);
        Object object2 = "phone";
        Intrinsics.h(string2, (String)object2);
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put((String)object2, string2);
        linkedHashMap.put(string3, "lottery");
        string3 = String.valueOf(n8);
        linkedHashMap.put("source", string3);
        q.a("payment", linkedHashMap);
        object2 = com.transsion.payment.lib.f.b.a();
        object = this.u();
        if (object == null) {
            object = "";
        }
        String string4 = object;
        object = this;
        RewardsCenterModel$payment$1 rewardsCenterModel$payment$1 = new RewardsCenterModel$payment$1(this);
        com.transsion.payment.lib.f.f((f)object2, appCompatActivity, string4, null, null, false, linkedHashMap, rewardsCenterModel$payment$1, null, 148, null);
    }
}

