/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public abstract class SubtitleBaseFragment
extends BaseFragment {
    private SubtitleDownloadViewModel a;
    private final String b;
    private final boolean c;
    private final int d;
    private final int e;
    private String f;

    public SubtitleBaseFragment() {
        int n8;
        String string2;
        this.b = string2 = this.getClass().getSimpleName();
        this.c = n8 = h.a.f();
        this.d = n8 = y.e();
        this.e = n8 = y.c();
    }

    public void a0() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof SubtitleMainDialog2;
        fragment = bl ? (SubtitleMainDialog2)fragment : null;
        if (fragment != null) {
            ((DialogFragment)fragment).dismissAllowingStateLoss();
        }
    }

    protected final SubtitleDownloadViewModel b0() {
        return this.a;
    }

    public final boolean c0() {
        int n8 = this.c;
        boolean bl = true;
        if (n8 == 0) {
            n8 = this.d * 9 / 16;
            int n9 = a0.a(40.0f);
            float f9 = n8 + n9;
            n9 = this.e;
            float f10 = n9;
            double d9 = f9 /= f10;
            double d10 = 0.35;
            double d11 = d9 - d10;
            n8 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
            if (n8 <= 0) {
                bl = false;
            }
        }
        return bl;
    }

    public void d0() {
    }

    public final void e0(String string2) {
        Intrinsics.h(string2, "dialogName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = "dialog_name";
        hashMap.put((String)object, string2);
        string2 = this.f;
        if (string2 != null) {
            object = i.a;
            ((i)object).r(string2, hashMap);
        }
    }

    protected final String getPageName() {
        return this.f;
    }

    protected final String getTAG() {
        return this.b;
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        Object object3 = this.getParentFragment();
        boolean bl = object3 instanceof SubtitleMainDialog2;
        object3 = bl ? (SubtitleMainDialog2)object3 : null;
        if (object3 != null) {
            v0 v02 = new v0((y0)object3);
            this.a = object3 = (SubtitleDownloadViewModel)v02.a(SubtitleDownloadViewModel.class);
        }
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object != null) {
            object2 = "KEY_PAGE_NAME";
            object3 = "";
            this.f = object = ((BaseBundle)object).getString((String)object2, (String)object3);
        }
    }
}

