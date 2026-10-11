/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.member.MemberActivity$a;
import com.transsion.member.MemberActivity$b;
import com.transsion.member.MemberPremiumFragment;
import com.transsion.member.MemberPremiumFragment$a;
import com.transsion.member.R$id;
import com.transsion.memberapi.IMemberApi;
import kotlin.jvm.internal.Intrinsics;
import wm.a;

public final class MemberActivity
extends BaseNewActivity {
    private static final MemberActivity$a j;
    public static final int k;
    private final MemberActivity$b i;

    static {
        MemberActivity$a memberActivity$a;
        j = memberActivity$a = new MemberActivity$a(null);
        k = 8;
    }

    public MemberActivity() {
        MemberActivity$b memberActivity$b;
        this.i = memberActivity$b = new MemberActivity$b(this);
    }

    public static final /* synthetic */ void F0(MemberActivity memberActivity) {
        memberActivity.G0();
    }

    private final void G0() {
        boolean bl;
        int n8 = 0;
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.c();
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            n8 = -1;
            this.setResult(n8);
        } else {
            this.setResult(0);
        }
        this.finish();
    }

    public a H0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        String string2 = this.getIntent().getStringExtra("source");
        String string3 = this.getIntent().getStringExtra("scene_id");
        String string4 = this.getIntent().getStringExtra("trace_id");
        MemberPremiumFragment memberPremiumFragment = MemberPremiumFragment$a.b(MemberPremiumFragment.q, string2, string3, string4, null, 8, null);
        int n8 = R$id.flContent;
        ((w)object).t(n8, memberPremiumFragment, "MemberFragment");
        ((w)object).j();
    }

    public void p0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        MemberActivity$b memberActivity$b = this.i;
        onBackPressedDispatcher.i(this, memberActivity$b);
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

