/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.test.ad_config.TestAdSceneActivity$b;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdSceneActivity$a
extends BaseQuickAdapter {
    public TestAdSceneActivity$a() {
        int n8 = R$layout.test_item_ad_plan_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, TestAdSceneActivity$b object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        Object object2 = new GsonBuilder();
        object2 = ((GsonBuilder)object2).setPrettyPrinting().create();
        object = ((TestAdSceneActivity$b)object).b();
        object = ((Gson)object2).toJson((JsonElement)object);
        if (object == null) {
            object = "";
        }
        int n8 = R$id.tvConfig;
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

