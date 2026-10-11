/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.transsion.subtitle.helper.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class j$b
implements TextWatcher {
    final /* synthetic */ j a;

    j$b(j j8) {
        this.a = j8;
    }

    public void afterTextChanged(Editable object) {
        Object object2 = "s";
        Intrinsics.h(object, (String)object2);
        object = j.f(this.a);
        Object object3 = j.g(this.a);
        ((Handler)object).removeCallbacks((Runnable)object3);
        object = j.e(this.a);
        if (object != null && (object = ((EditText)object).getText()) != null) {
            int n8;
            object3 = this.a;
            int n9 = 2;
            StringBuilder stringBuilder = null;
            float f9 = j.m((j)object3, (CharSequence)object, 0.0f, n9, null);
            float f10 = j.d((j)object3);
            float f11 = f10 - f9;
            float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
            if (f12 != false) {
                j.i((j)object3, f9);
            }
            f10 = j.c((j)object3);
            f12 = f10 == f9 ? 0 : (f10 < f9 ? -1 : 1);
            if (f12 == false) {
                return;
            }
            String string2 = object.toString();
            n9 = StringsKt.G(string2, (String)object2, false, n9, null) ? 1 : 0;
            if (n9 == 0) {
                EditText editText = j.e((j)object3);
                if (editText != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(object);
                    stringBuilder.append((String)object2);
                    object2 = stringBuilder.toString();
                    editText.setText((CharSequence)object2);
                }
                if ((object2 = j.e((j)object3)) != null) {
                    n8 = object.length();
                    ((EditText)object2).setSelection(n8);
                }
            }
            j.h((j)object3, f9);
            n8 = 1000;
            float f13 = n8;
            long l8 = (long)(f9 *= f13);
            j.k((j)object3, l8);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        Intrinsics.h(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        Intrinsics.h(charSequence, "s");
    }
}

