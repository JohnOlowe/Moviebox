/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$a;
import fw.n;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class TvDownloadWebLinkActivity
extends BaseActivity {
    public int a;

    public n e0() {
        n n8 = n.c(this.getLayoutInflater());
        Intrinsics.g(n8, "inflate(...)");
        return n8;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        int n8;
        Object object = this.getSupportFragmentManager();
        int n9 = R$id.fragmentContainer;
        if ((n9 = (object = ((FragmentManager)object).j0(n9)) instanceof TvDownloadWebLinkFragment) != 0) {
            object = (TvDownloadWebLinkFragment)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null || (n8 = ((TvDownloadWebLinkFragment)object).m0()) != (n9 = 1)) {
            super.onBackPressed();
        }
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        FragmentContainerView fragmentContainerView = ((n)this.getMViewBinding()).b;
        Object object2 = "fragmentContainer";
        Intrinsics.g(fragmentContainerView, (String)object2);
        c.e(fragmentContainerView);
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.fragmentContainer;
            object2 = TvDownloadWebLinkFragment.f;
            int n9 = this.a;
            object2 = ((TvDownloadWebLinkFragment$a)object2).a(n9);
            object = ((w)object).s(n8, (Fragment)object2);
            ((w)object).i();
        }
    }
}

