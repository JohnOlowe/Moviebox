/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$layout;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdNativeListActivity$d
extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.test_ad_native_list_content_item_layout;
    }

    public void y(BaseViewHolder baseViewHolder, TestAdNativeListActivity$b testAdNativeListActivity$b) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(testAdNativeListActivity$b, "item");
    }
}

