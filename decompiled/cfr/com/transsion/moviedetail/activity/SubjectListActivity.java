/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetail.activity.SubjectListActivity$a;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetail.fragment.SubjectListFragment$a;
import com.transsion.usercenter.R$id;
import java.io.Serializable;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import th.a;

public final class SubjectListActivity
extends BaseNewActivity {
    public static final SubjectListActivity$a m;
    private Bundle i;
    private Class j;
    private String k;
    private Fragment l;

    static {
        SubjectListActivity$a subjectListActivity$a;
        m = subjectListActivity$a = new SubjectListActivity$a(null);
    }

    private final void F0() {
        Object object = this.j;
        if (object == null) {
            this.finish();
            return;
        }
        Object object2 = this.getSupportFragmentManager();
        String string2 = "subject_fragment_tag";
        int n8 = (object2 = ((FragmentManager)object2).k0(string2)) instanceof SubjectListFragment;
        if (n8 != 0) {
            object2 = (SubjectListFragment)object2;
        } else {
            object2 = SubjectListFragment.Companion;
            Bundle bundle = this.i;
            if (bundle == null) {
                bundle = new Bundle();
            }
            object2 = ((SubjectListFragment$a)object2).a(bundle, (Class)object);
        }
        this.l = object2;
        object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        object2 = this.l;
        if (object2 != null) {
            n8 = R$id.container;
            ((w)object).t(n8, (Fragment)object2, string2);
        }
        ((w)object).j();
    }

    public a G0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "post_list";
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
        Serializable serializable;
        Object object = this.j;
        if (object == null) {
            object = this.getIntent();
            serializable = ((Intent)object).getSerializableExtra("view_model_type");
            boolean bl = serializable instanceof Class;
            serializable = bl ? (Class)serializable : null;
            this.j = serializable;
            this.i = serializable = ((Intent)object).getBundleExtra("subject_params_key");
            serializable = "subject_params_title";
            this.k = object = ((Intent)object).getStringExtra((String)((Object)serializable));
        }
        object = ((a)this.getMViewBinding()).b();
        Intrinsics.g(object, "getRoot(...)");
        c.e((View)object);
        object = ((a)this.getMViewBinding()).c;
        serializable = this.k;
        if (serializable == null) {
            serializable = "";
        }
        ((TitleLayout)object).setTitleText((String)((Object)serializable));
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        this.setIntent(intent);
        this.F0();
    }

    public void p0() {
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        this.z0();
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.s0();
        } else {
            this.B0();
        }
    }

    public void s0() {
        this.F0();
    }
}

