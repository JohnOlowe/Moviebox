/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.q;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import vp.d;

public final class RewardsCenterFragment$c
implements RequestListener {
    final /* synthetic */ RewardsCenterFragment a;

    RewardsCenterFragment$c(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public boolean a(Drawable object, Object object2, Target object3, DataSource dataSource, boolean bl) {
        object3 = "resource";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "model");
        Intrinsics.h((Object)dataSource, "dataSource");
        object = (d)this.a.getMViewBinding();
        object2 = null;
        if (object != null && (object = ((d)object).h) != null) {
            int n8;
            object3 = ((View)object).getLayoutParams();
            dataSource = null;
            if (object3 != null) {
                int n9;
                ((ViewGroup.LayoutParams)object3).height = n9 = -2;
            } else {
                n8 = 0;
                object3 = null;
            }
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
            object = "banner";
            n8 = 2;
            q.c((String)object, null, n8, null);
        }
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        object = (d)this.a.getMViewBinding();
        if (object != null && (object = ((d)object).h) != null) {
            c.g((View)object);
        }
        a$a.f(lg.a.a, "RewardsCenter", "--> banner image load failed", false, 4, null);
        return false;
    }
}

