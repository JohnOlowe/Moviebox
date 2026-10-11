package com.transsion.usercenter.profile.fragment;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.usercenter.R$id;
import fw.q0;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1", "Ljava/lang/Runnable;", "run", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserProfileFragment$updateTopMaskHeight$tryUpdate$1 implements Runnable {
    final /* synthetic */ q0 $vb;
    final /* synthetic */ UserProfileFragment this$0;

    UserProfileFragment$updateTopMaskHeight$tryUpdate$1(q0 q0Var, UserProfileFragment userProfileFragment) {
        this.$vb = q0Var;
        this.this$0 = userProfileFragment;
    }

    public void run() {
        int height = this.$vb.f73486k.getHeight();
        int height2 = this.$vb.f73496u.getHeight();
        int height3 = this.$vb.f73478c.getHeight();
        int i11 = height + height2 + height3;
        if (i11 > 0) {
            this.this$0.f69254g = height;
            this.this$0.f69255h = height2;
            this.this$0.f69256i = height3;
            View findViewById = this.$vb.getRoot().findViewById(R$id.v_top_bg_color);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.height = i11 + 300;
            findViewById.setLayoutParams(bVar);
            ViewGroup.LayoutParams layoutParams2 = this.$vb.f73487l.getLayoutParams();
            Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
            bVar2.height = i11;
            this.$vb.f73487l.setLayoutParams(bVar2);
            View view = this.$vb.f73486k;
            Intrinsics.g(view, "ivTopBg");
            c.e(view);
            return;
        }
        this.$vb.getRoot().post(this);
    }
}
