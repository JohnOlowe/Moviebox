/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.os.Bundle;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PhoneBottomSheetFragment$a {
    private PhoneBottomSheetFragment$a() {
    }

    public /* synthetic */ PhoneBottomSheetFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PhoneBottomSheetFragment a(TopUpType topUpType, SkuPoint skuPoint) {
        Intrinsics.h((Object)topUpType, "topUpType");
        PhoneBottomSheetFragment phoneBottomSheetFragment = new PhoneBottomSheetFragment();
        Bundle bundle = new Bundle();
        int n8 = topUpType.getValue();
        bundle.putInt("source", n8);
        bundle.putSerializable("sku_point", skuPoint);
        phoneBottomSheetFragment.setArguments(bundle);
        return phoneBottomSheetFragment;
    }
}

