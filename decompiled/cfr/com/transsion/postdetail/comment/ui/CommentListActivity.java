/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.postdetail.comment.ui.CommentListFragment;
import com.transsion.postdetail.comment.ui.CommentListFragment$a;
import com.transsion.usercenter.R$id;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import so.d;

public final class CommentListActivity
extends BaseNewActivity {
    private CommentListFragment i;

    public d F0() {
        d d9 = d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String getPageName() {
        return "comments";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void p0() {
    }

    public void retryLoadData() {
        this.z0();
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            this.x0();
            object = this.i;
            if (object == null) {
                this.s0();
            }
        } else {
            this.B0();
        }
    }

    public void s0() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        CommentListFragment commentListFragment = CommentListFragment$a.b(CommentListFragment.c, false, 1, null);
        int n8 = R$id.container;
        ((w)object).s(n8, commentListFragment);
        this.i = commentListFragment;
        ((w)object).j();
    }
}

