/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.fragment.a;
import com.transsion.room.fragment.b;
import kotlin.jvm.internal.Intrinsics;

public final class AdultRestrictedDialogFragment
extends DialogFragment {
    private TextView a;
    private TextView b;

    public AdultRestrictedDialogFragment() {
        int n8 = R$layout.dialog_adult_restricted;
        super(n8);
    }

    public static /* synthetic */ void X(AdultRestrictedDialogFragment adultRestrictedDialogFragment, View view) {
        AdultRestrictedDialogFragment.a0(adultRestrictedDialogFragment, view);
    }

    public static /* synthetic */ void Y(AdultRestrictedDialogFragment adultRestrictedDialogFragment, View view) {
        AdultRestrictedDialogFragment.Z(adultRestrictedDialogFragment, view);
    }

    private static final void Z(AdultRestrictedDialogFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private static final void a0(AdultRestrictedDialogFragment adultRestrictedDialogFragment, View view) {
        com.transsion.baselib.report.launch.b.a.b().putBoolean("adult_restricted", false);
        adultRestrictedDialogFragment.dismiss();
    }

    public void onActivityCreated(Bundle object) {
        super.onActivityCreated((Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            ColorDrawable colorDrawable = new ColorDrawable(0);
            ((Window)object).setBackgroundDrawable(colorDrawable);
            int n8 = -2;
            ((Window)object).setLayout(-1, n8);
            int n9 = 17;
            ((Window)object).setGravity(n9);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setCancelable(false);
    }

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        int n8 = R$id.btn_negative;
        this.a = object = (TextView)view.findViewById(n8);
        n8 = R$id.btn_positive;
        view = (TextView)view.findViewById(n8);
        this.b = view;
        view = this.a;
        if (view != null) {
            object = new a(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.b) != null) {
            object = new b(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

