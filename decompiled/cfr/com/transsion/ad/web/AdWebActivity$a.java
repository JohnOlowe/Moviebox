/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a;
import com.transsion.ad.R$anim;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.ad.web.AdWebActivity;
import com.transsion.ad.web.AdWebActivity$a$a;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class AdWebActivity$a {
    private AdWebActivity$a() {
    }

    public /* synthetic */ AdWebActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(String object, AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum, String string2) {
        int n8;
        Activity activity = a.b();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, AdWebActivity.class);
        String string3 = "url";
        intent.putExtra(string3, (String)object);
        intent.putExtra("web_activity_extra_log_tag_key", string2);
        Object object2 = 0x10000000;
        intent.addFlags((int)object2);
        object = Utils.a();
        ((Context)object).startActivity(intent);
        if (adOverridePendingTransitionManager$AdOverridePendingTransitionEnum == null) {
            object2 = -1;
        } else {
            object = AdWebActivity$a$a.a;
            n8 = adOverridePendingTransitionManager$AdOverridePendingTransitionEnum.ordinal();
            object2 = object[n8];
        }
        n8 = 1;
        if (object2 == n8) {
            object2 = R$anim.slide_in_from_top;
            n8 = R$anim.no_anim;
            activity.overridePendingTransition((int)object2, n8);
        }
    }
}

