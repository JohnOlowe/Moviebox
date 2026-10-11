/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.member.MemberActivity;
import com.transsion.member.MemberFragment;
import zm.k;

public final class MemberFragment$handlePurchaseSucceed$1$a
implements k {
    final /* synthetic */ MemberFragment a;

    MemberFragment$handlePurchaseSucceed$1$a(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public void b() {
        Object object = this.a.getActivity();
        boolean bl = object instanceof MemberActivity;
        if (!bl) {
            object = TheRouter.c("/main/tab").F("tabIndex", 0);
            Context context = this.a.requireContext();
            int n8 = 2;
            Navigator.x((Navigator)object, context, null, n8, null);
        } else {
            object = this.a.getActivity();
            if (object != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
                ((OnBackPressedDispatcher)object).l();
            }
        }
    }
}

