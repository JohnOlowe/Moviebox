package com.transsion.usercenter;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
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
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.toast.core.h;
import com.transsion.usercenter.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR3\u0010&\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/transsion/usercenter/ProfileEditNicknameDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "e0", "(Landroid/view/View;)V", "", "nickName", "d0", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "onResume", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "tvCount", "Landroid/widget/EditText;", "b", "Landroid/widget/EditText;", "etNickname", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "c", "Lkotlin/jvm/functions/Function1;", "callback", "d", "Ljava/lang/String;", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEditNicknameDialog extends DialogFragment {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public TextView f68791a;

    /* renamed from: b  reason: collision with root package name */
    private EditText f68792b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f68793c = new r();

    /* renamed from: d  reason: collision with root package name */
    private String f68794d = "";

    /* compiled from: source */
    public static final class a implements t.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileEditNicknameDialog f68795a;

        a(ProfileEditNicknameDialog profileEditNicknameDialog) {
            this.f68795a = profileEditNicknameDialog;
        }

        public void a() {
            h.f33286a.a(this.f68795a.getString(R$string.profile_edit_nickname_tip));
        }
    }

    /* compiled from: source */
    public static final class b extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileEditNicknameDialog f68796a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EditText f68797b;

        b(ProfileEditNicknameDialog profileEditNicknameDialog, EditText editText) {
            this.f68796a = profileEditNicknameDialog;
            this.f68797b = editText;
        }

        public void afterTextChanged(Editable editable) {
            TextView b02 = this.f68796a.f68791a;
            if (b02 != null) {
                int length = this.f68797b.getText().length();
                b02.setText(length + "/30");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c0(String str) {
        Intrinsics.h(str, "it");
        return Unit.f74408a;
    }

    private final void d0(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f68793c.invoke(StringsKt.n1(str).toString());
        }
    }

    private final void e0(View view) {
        EditText editText = (EditText) view.findViewById(R$id.etNickname);
        editText.setText(this.f68794d);
        t tVar = new t(30);
        tVar.a(new a(this));
        editText.setFilters((InputFilter[]) new t[]{tVar});
        editText.addTextChangedListener(new b(this, editText));
        editText.setOnEditorActionListener(new s(this));
        editText.setSelection(editText.getText().length());
        this.f68792b = editText;
    }

    /* access modifiers changed from: private */
    public static final boolean f0(ProfileEditNicknameDialog profileEditNicknameDialog, TextView textView, int i11, KeyEvent keyEvent) {
        Editable editable;
        if (i11 != 6) {
            return false;
        }
        profileEditNicknameDialog.dismissAllowingStateLoss();
        EditText editText = profileEditNicknameDialog.f68792b;
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        profileEditNicknameDialog.d0(String.valueOf(editable));
        return true;
    }

    /* access modifiers changed from: private */
    public static final void g0(ProfileEditNicknameDialog profileEditNicknameDialog) {
        Object obj;
        FragmentActivity activity = profileEditNicknameDialog.getActivity();
        if (activity != null) {
            obj = activity.getSystemService("input_method");
        } else {
            obj = null;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) obj;
        EditText editText = profileEditNicknameDialog.f68792b;
        if (editText != null) {
            editText.requestFocus();
        }
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(profileEditNicknameDialog.f68792b, 0);
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(ProfileEditNicknameDialog profileEditNicknameDialog, View view) {
        EditText editText = profileEditNicknameDialog.f68792b;
        if (editText != null) {
            editText.setText("");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        return layoutInflater.inflate(R$layout.profile_edit_nickname_dialog, viewGroup, false);
    }

    public void onResume() {
        super.onResume();
        new Handler(Looper.getMainLooper()).postDelayed(new p(this), 100);
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.g(attributes, "getAttributes(...)");
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68791a = (TextView) view.findViewById(R$id.tvCount);
        if (!TextUtils.isEmpty(this.f68794d) && (textView = this.f68791a) != null) {
            int length = this.f68794d.length();
            textView.setText(length + "/30");
        }
        ((ImageView) view.findViewById(R$id.ivClear)).setOnClickListener(new q(this));
        e0(view);
    }
}
