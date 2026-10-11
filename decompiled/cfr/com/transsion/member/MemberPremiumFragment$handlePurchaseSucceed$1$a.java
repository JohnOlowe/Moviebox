/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.member.MemberActivity;
import zm.k;

public final class MemberPremiumFragment$handlePurchaseSucceed$1$a
implements k {
    final /* synthetic */ FragmentActivity a;

    MemberPremiumFragment$handlePurchaseSucceed$1$a(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public void b() {
        Object object = this.a;
        boolean bl = ((Activity)object).isFinishing();
        if (!bl && !(bl = ((Activity)(object = this.a)).isDestroyed())) {
            object = this.a;
            boolean bl2 = object instanceof MemberActivity;
            if (!bl2) {
                object = TheRouter.c("/main/tab").F("tabIndex", 0);
                FragmentActivity fragmentActivity = this.a;
                int n8 = 2;
                Navigator.x((Navigator)object, fragmentActivity, null, n8, null);
            } else {
                object = ((ComponentActivity)object).getOnBackPressedDispatcher();
                ((OnBackPressedDispatcher)object).l();
            }
        }
    }
}

