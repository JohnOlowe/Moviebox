/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.content.Context;
import androidx.activity.u;
import androidx.fragment.app.FragmentManager;
import com.therouter.TheRouter;
import com.transsion.member.MemberActivity;
import com.transsion.member.a;
import com.transsion.member.b;
import com.transsion.member.c;
import com.transsion.member.d;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class MemberActivity$b
extends u {
    final /* synthetic */ MemberActivity a;

    MemberActivity$b(MemberActivity memberActivity) {
        this.a = memberActivity;
        super(true);
    }

    public static /* synthetic */ Unit d(MemberActivity memberActivity) {
        return MemberActivity$b.h(memberActivity);
    }

    public static /* synthetic */ Unit e(SkuPromotionItem skuPromotionItem) {
        return MemberActivity$b.g(skuPromotionItem);
    }

    public static /* synthetic */ Unit f(MemberActivity memberActivity, Throwable throwable) {
        return MemberActivity$b.i(memberActivity, throwable);
    }

    private static final Unit g(SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(skuPromotionItem, "it");
        return Unit.a;
    }

    private static final Unit h(MemberActivity memberActivity) {
        MemberActivity.F0(memberActivity);
        return Unit.a;
    }

    private static final Unit i(MemberActivity memberActivity, Throwable object) {
        Intrinsics.h(object, "it");
        a$a a$a = lg.a.a;
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberActivity --> onBackPress --> onLoadFailed{} --> ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.l(a$a, "premium_discount", string2, false, 4, null);
        MemberActivity.F0(memberActivity);
        return Unit.a;
    }

    public void handleOnBackPressed() {
        boolean bl;
        com.transsion.member.a.a.a("MemberActivity --> onBackPress --> handleOnBackPressed()");
        Object object = null;
        Object object2 = new Object[]{};
        Object object3 = IPremiumApi.class;
        object2 = (IPremiumApi)TheRouter.d(object3, (Object[])object2);
        if (object2 != null) {
            bl = object2.c();
        } else {
            bl = false;
            object2 = null;
        }
        if (bl) {
            object = this.a;
            MemberActivity.F0((MemberActivity)object);
        } else {
            object2 = this.a.getSupportFragmentManager();
            Object object4 = "member_retention_dialog";
            if ((object2 = ((FragmentManager)object2).k0((String)object4)) == null) {
                object = new Object[]{};
                if ((object = (IPremiumApi)TheRouter.d(object3, (Object[])object)) != null) {
                    object2 = this.a;
                    object3 = new b();
                    object4 = this.a;
                    c c9 = new c((MemberActivity)object4);
                    object4 = this.a;
                    d d9 = new d((MemberActivity)object4);
                    object.l((Context)object2, (Function1)object3, c9, d9);
                }
            }
        }
    }
}

