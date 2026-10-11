/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.DialogFragment;
import com.tn.lib.widget.R$color;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.l;
import com.transsion.usercenter.m;
import com.transsion.usercenter.n;
import com.transsion.usercenter.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEditGenderDialog
extends DialogFragment {
    private Function1 a;
    private int b;

    public ProfileEditGenderDialog() {
        l l8 = new l();
        this.a = l8;
    }

    public static /* synthetic */ void X(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        ProfileEditGenderDialog.e0(profileEditGenderDialog, view);
    }

    public static /* synthetic */ Unit Y(int n8) {
        return ProfileEditGenderDialog.b0(n8);
    }

    public static /* synthetic */ void Z(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        ProfileEditGenderDialog.d0(profileEditGenderDialog, view);
    }

    public static /* synthetic */ void a0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        ProfileEditGenderDialog.f0(profileEditGenderDialog, view);
    }

    private static final Unit b0(int n8) {
        return Unit.a;
    }

    private final void c0(int n8) {
        Function1 function1 = this.a;
        Integer n9 = n8;
        function1.invoke(n9);
    }

    private static final void d0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(1);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    private static final void e0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(2);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    private static final void f0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(0);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.profile_edit_gender_dialog;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onStart() {
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            Object object2 = ((Window)object).getAttributes();
            Intrinsics.g(object2, "getAttributes(...)");
            ((WindowManager.LayoutParams)object2).gravity = 80;
            ((WindowManager.LayoutParams)object2).width = -1;
            ((Window)object).setAttributes((WindowManager.LayoutParams)object2);
            object2 = new ColorDrawable(0);
            ((Window)object).setBackgroundDrawable((Drawable)object2);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        int n8 = R$id.tvFemale;
        object2 = (TextView)((View)object).findViewById(n8);
        View.OnClickListener onClickListener = new m(this);
        ((View)object2).setOnClickListener(onClickListener);
        n8 = R$id.tvMale;
        object2 = (TextView)((View)object).findViewById(n8);
        onClickListener = new n(this);
        ((View)object2).setOnClickListener(onClickListener);
        n8 = R$id.tvNotToSay;
        object2 = (TextView)((View)object).findViewById(n8);
        onClickListener = new o(this);
        ((View)object2).setOnClickListener(onClickListener);
        n8 = this.b;
        if (n8 > 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    object = null;
                } else {
                    n8 = R$id.tvMale;
                    object = (TextView)((View)object).findViewById(n8);
                }
            } else {
                n8 = R$id.tvFemale;
                object = (TextView)((View)object).findViewById(n8);
            }
            if (object != null && (object = this.getContext()) != null) {
                n8 = R$color.cl32;
                androidx.core.content.b.getColor((Context)object, n8);
            }
        }
    }
}

