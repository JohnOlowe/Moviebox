/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.usercenter.ProfileEditNicknameDialog$a;
import com.transsion.usercenter.ProfileEditNicknameDialog$b;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.p;
import com.transsion.usercenter.q;
import com.transsion.usercenter.r;
import com.transsion.usercenter.s;
import com.transsion.usercenter.t;
import com.transsion.usercenter.t$a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ProfileEditNicknameDialog
extends DialogFragment {
    private TextView a;
    private EditText b;
    private Function1 c;
    private String d;

    public ProfileEditNicknameDialog() {
        r r8 = new r();
        this.c = r8;
        this.d = "";
    }

    public static /* synthetic */ void X(ProfileEditNicknameDialog profileEditNicknameDialog, View view) {
        ProfileEditNicknameDialog.h0(profileEditNicknameDialog, view);
    }

    public static /* synthetic */ Unit Y(String string2) {
        return ProfileEditNicknameDialog.c0(string2);
    }

    public static /* synthetic */ boolean Z(ProfileEditNicknameDialog profileEditNicknameDialog, TextView textView, int n8, KeyEvent keyEvent) {
        return ProfileEditNicknameDialog.f0(profileEditNicknameDialog, textView, n8, keyEvent);
    }

    public static /* synthetic */ void a0(ProfileEditNicknameDialog profileEditNicknameDialog) {
        ProfileEditNicknameDialog.g0(profileEditNicknameDialog);
    }

    public static final /* synthetic */ TextView b0(ProfileEditNicknameDialog profileEditNicknameDialog) {
        return profileEditNicknameDialog.a;
    }

    private static final Unit c0(String string2) {
        Intrinsics.h(string2, "it");
        return Unit.a;
    }

    private final void d0(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            Function1 function1 = this.c;
            string2 = ((Object)StringsKt.n1(string2)).toString();
            function1.invoke(string2);
        }
    }

    private final void e0(View view) {
        int n8 = R$id.etNickname;
        view = (EditText)view.findViewById(n8);
        Object object = this.d;
        ((TextView)view).setText((CharSequence)object);
        object = new t(30);
        InputFilter[] inputFilterArray = new ProfileEditNicknameDialog$a(this);
        ((t)object).a((t$a)inputFilterArray);
        inputFilterArray = new t[]{object};
        inputFilterArray = inputFilterArray;
        ((TextView)view).setFilters(inputFilterArray);
        object = new ProfileEditNicknameDialog$b(this, (EditText)view);
        ((TextView)view).addTextChangedListener((TextWatcher)object);
        object = new s(this);
        ((TextView)view).setOnEditorActionListener((TextView.OnEditorActionListener)object);
        n8 = ((EditText)view).getText().length();
        ((EditText)view).setSelection(n8);
        this.b = view;
    }

    private static final boolean f0(ProfileEditNicknameDialog profileEditNicknameDialog, TextView object, int n8, KeyEvent keyEvent) {
        boolean bl;
        int n9 = 6;
        if (n8 == n9) {
            profileEditNicknameDialog.dismissAllowingStateLoss();
            object = profileEditNicknameDialog.b;
            if (object != null) {
                object = ((EditText)object).getText();
            } else {
                n9 = 0;
                object = null;
            }
            object = String.valueOf(object);
            profileEditNicknameDialog.d0((String)object);
            bl = true;
        } else {
            bl = false;
            profileEditNicknameDialog = null;
        }
        return bl;
    }

    private static final void g0(ProfileEditNicknameDialog object) {
        Object object2;
        Object object3 = ((Fragment)object).getActivity();
        if (object3 != null) {
            object2 = "input_method";
            object3 = ((Context)object3).getSystemService((String)object2);
        } else {
            object3 = null;
        }
        object3 = (InputMethodManager)object3;
        object2 = ((ProfileEditNicknameDialog)object).b;
        if (object2 != null) {
            ((View)object2).requestFocus();
        }
        if (object3 != null) {
            object = ((ProfileEditNicknameDialog)object).b;
            object2 = null;
            ((InputMethodManager)object3).showSoftInput((View)object, 0);
        }
    }

    private static final void h0(ProfileEditNicknameDialog object, View object2) {
        object = ((ProfileEditNicknameDialog)object).b;
        if (object != null) {
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.profile_edit_nickname_dialog;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onResume() {
        super.onResume();
        Object object = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object);
        object = new p(this);
        handler.postDelayed((Runnable)object, 100);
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

    public void onViewCreated(View view, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.tvCount;
        this.a = object = (TextView)view.findViewById(n8);
        object = this.d;
        n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
        if (n8 == 0 && (object = this.a) != null) {
            int n9 = this.d.length();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n9);
            stringBuilder.append("/30");
            object2 = stringBuilder.toString();
            ((TextView)object).setText((CharSequence)object2);
        }
        n8 = R$id.ivClear;
        object = (ImageView)view.findViewById(n8);
        object2 = new q(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.e0(view);
    }
}

