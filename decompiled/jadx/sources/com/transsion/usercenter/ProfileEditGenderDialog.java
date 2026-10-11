package com.transsion.usercenter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.DialogFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R3\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsion/usercenter/ProfileEditGenderDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "", "code", "", "c0", "(I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "a", "Lkotlin/jvm/functions/Function1;", "callback", "b", "I", "selectorItem", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ProfileEditGenderDialog extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    private Function1 f68789a = new l();

    /* renamed from: b  reason: collision with root package name */
    private int f68790b;

    /* access modifiers changed from: private */
    public static final Unit b0(int i11) {
        return Unit.f74408a;
    }

    private final void c0(int i11) {
        this.f68789a.invoke(Integer.valueOf(i11));
    }

    /* access modifiers changed from: private */
    public static final void d0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(1);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void e0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(2);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void f0(ProfileEditGenderDialog profileEditGenderDialog, View view) {
        profileEditGenderDialog.c0(0);
        profileEditGenderDialog.dismissAllowingStateLoss();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        return layoutInflater.inflate(R$layout.profile_edit_gender_dialog, viewGroup, false);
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
        Context context;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R$id.tvFemale)).setOnClickListener(new m(this));
        ((TextView) view.findViewById(R$id.tvMale)).setOnClickListener(new n(this));
        ((TextView) view.findViewById(R$id.tvNotToSay)).setOnClickListener(new o(this));
        int i11 = this.f68790b;
        if (i11 > 0) {
            if (i11 == 1) {
                textView = (TextView) view.findViewById(R$id.tvFemale);
            } else if (i11 != 2) {
                textView = null;
            } else {
                textView = (TextView) view.findViewById(R$id.tvMale);
            }
            if (textView != null && (context = getContext()) != null) {
                b.getColor(context, R$color.cl32);
            }
        }
    }
}
