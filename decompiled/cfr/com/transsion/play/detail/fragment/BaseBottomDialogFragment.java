/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.play.detail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.tn.lib.widget.R$anim;
import com.transsion.baseui.fragment.PageStatusFragment;
import kotlin.jvm.internal.Intrinsics;
import vn.a;

public abstract class BaseBottomDialogFragment
extends PageStatusFragment {
    private boolean a = true;

    public static /* synthetic */ boolean j0(BaseBottomDialogFragment baseBottomDialogFragment) {
        return BaseBottomDialogFragment.k0(baseBottomDialogFragment);
    }

    private static final boolean k0(BaseBottomDialogFragment baseBottomDialogFragment) {
        boolean bl = baseBottomDialogFragment.a;
        int n8 = 0;
        if (!bl) {
            bl = false;
            int n9 = 1;
            BaseBottomDialogFragment.m0(baseBottomDialogFragment, false, n9, null);
            n8 = n9;
        }
        return n8 != 0;
    }

    public static /* synthetic */ void m0(BaseBottomDialogFragment object, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                bl = false;
            }
            ((BaseBottomDialogFragment)object).l0(bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFragment");
        throw object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void l0(boolean bl) {
        FragmentManager fragmentManager;
        boolean bl2 = this.a;
        if (bl2 && !bl) {
            return;
        }
        this.a = bl = true;
        try {
            fragmentManager = this.getParentFragmentManager();
        }
        catch (Throwable throwable) {
            return;
        }
        fragmentManager.g1();
        w w8 = fragmentManager.p();
        String string2 = "beginTransaction(...)";
        Intrinsics.g(w8, string2);
        w8.r(this);
        w8.j();
        Intrinsics.e(fragmentManager);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void n0(Fragment object, int n8) {
        Object object2 = "fragment";
        Intrinsics.h(object, (String)object2);
        boolean bl = this.a;
        if (!bl) {
            return;
        }
        bl = false;
        object2 = null;
        this.a = false;
        try {
            object = ((Fragment)object).getChildFragmentManager();
            object2 = "getChildFragmentManager(...)";
        }
        catch (Throwable throwable) {
            return;
        }
        Intrinsics.g(object, (String)object2);
        object = ((FragmentManager)object).p();
        object2 = "beginTransaction()";
        Intrinsics.g(object, (String)object2);
        object2 = this.getClass();
        object2 = ((Class)object2).getSimpleName();
        ((w)object).t(n8, this, (String)object2);
        ((w)object).j();
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getParentFragment();
        boolean bl = object instanceof yn.a;
        if (bl) {
            object = this.getParentFragment();
            Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.play.detail.view.IDialogFragmentView");
            object = (yn.a)object;
            a a9 = new a(this);
            object.R(a9);
        }
    }

    public Animation onCreateAnimation(int n8, boolean bl, int n9) {
        Object object;
        if (bl) {
            object = this.getActivity();
            int n10 = R$anim.libui_base_dialog_in_vertical;
            object = AnimationUtils.loadAnimation((Context)object, n10);
        } else {
            object = this.getActivity();
            int n11 = R$anim.libui_base_dialog_out_vertical;
            object = AnimationUtils.loadAnimation((Context)object, n11);
        }
        return object;
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.getParentFragment();
        boolean bl = object instanceof yn.a;
        if (bl) {
            object = this.getParentFragment();
            Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.play.detail.view.IDialogFragmentView");
            object = (yn.a)object;
            object.R(null);
        }
    }
}

