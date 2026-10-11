/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$claim$1;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$submitAndClaim$1;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class ClaimRewardViewModel
extends b {
    private final b0 b;
    private final b0 c;
    private final b0 d;

    public ClaimRewardViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        Boolean bl = Boolean.FALSE;
        this.b = object = new b0(bl);
        this.c = object = new b0();
        this.d = object = new b0();
    }

    public static final /* synthetic */ void c(ClaimRewardViewModel claimRewardViewModel, String string2) {
        claimRewardViewModel.d(string2);
    }

    private final void d(String object) {
        int n8 = object.length();
        if (n8 == 0) {
            object = this.b;
            Serializable serializable = Boolean.FALSE;
            ((b0)object).n(serializable);
            object = this.c;
            serializable = new Pair(null, null);
            ((b0)object).n(serializable);
            return;
        }
        n0 n02 = u0.a(this);
        ClaimRewardViewModel$claim$1 claimRewardViewModel$claim$1 = new ClaimRewardViewModel$claim$1((String)object, this, null);
        i.d(n02, null, null, claimRewardViewModel$claim$1, 3, null);
    }

    public final b0 e() {
        return this.d;
    }

    public final b0 f() {
        return this.c;
    }

    public final b0 g() {
        return this.b;
    }

    public final void h(ClaimReceiverRequest claimReceiverRequest) {
        Intrinsics.h(claimReceiverRequest, "requestBody");
        n0 n02 = u0.a(this);
        ClaimRewardViewModel$submitAndClaim$1 claimRewardViewModel$submitAndClaim$1 = new ClaimRewardViewModel$submitAndClaim$1(this, claimReceiverRequest, null);
        i.d(n02, null, null, claimRewardViewModel$submitAndClaim$1, 3, null);
    }
}

