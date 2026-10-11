/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import wm.j;

public final class MemberPromoCodeDialog$b
implements TextWatcher {
    final /* synthetic */ MemberPromoCodeDialog a;

    MemberPromoCodeDialog$b(MemberPromoCodeDialog memberPromoCodeDialog) {
        this.a = memberPromoCodeDialog;
    }

    public void afterTextChanged(Editable object) {
        Intrinsics.h(object, "s");
        String string2 = object.toString();
        object = object.toString();
        boolean bl = Intrinsics.c(object, string2);
        if (!bl) {
            object = MemberPromoCodeDialog.s0(this.a);
            if (object != null && (object = ((j)object).f) != null) {
                ((TextView)object).setText(string2);
            }
            if ((object = MemberPromoCodeDialog.s0(this.a)) != null && (object = ((j)object).f) != null) {
                int n8 = string2.length();
                ((EditText)object).setSelection(n8);
            }
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        Intrinsics.h(charSequence, "s");
    }

    public void onTextChanged(CharSequence object, int n8, int n9, int n10) {
        int n11;
        Intrinsics.h(object, "s");
        object = this.a;
        String string2 = "";
        ((MemberPromoCodeDialog)object).A0(string2);
        object = MemberPromoCodeDialog.s0(this.a);
        if (object != null && (object = ((j)object).f) != null && (object = ((AppCompatEditText)object).getText()) != null && (n11 = object.length()) != 0) {
            object = MemberPromoCodeDialog.s0(this.a);
            if (object != null && (object = ((j)object).c) != null) {
                c.k((View)object);
            }
        } else {
            object = MemberPromoCodeDialog.s0(this.a);
            if (object != null && (object = ((j)object).c) != null) {
                c.g((View)object);
            }
        }
    }
}

