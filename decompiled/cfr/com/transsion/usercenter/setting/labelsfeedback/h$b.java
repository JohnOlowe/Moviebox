/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.usercenter.setting.labelsfeedback.h;
import com.transsion.usercenter.setting.labelsfeedback.h$a;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import kotlin.text.StringsKt;

public final class h$b
implements TextWatcher {
    final /* synthetic */ h$a a;
    final /* synthetic */ h b;

    public h$b(h$a h$a, h h9) {
        this.a = h$a;
        this.b = h9;
    }

    public void afterTextChanged(Editable object) {
        Object object2;
        int n8;
        if (object != null) {
            n8 = object.length();
        } else {
            n8 = 0;
            object2 = null;
        }
        AppCompatTextView appCompatTextView = this.a.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n8);
        stringBuilder.append("/");
        n8 = 500;
        stringBuilder.append(n8);
        object2 = stringBuilder.toString();
        appCompatTextView.setText((CharSequence)object2);
        object2 = this.b.m();
        object = object != null && (object = object.toString()) != null ? ((Object)StringsKt.n1((CharSequence)object)).toString() : null;
        ((FbDataModel)object2).setContent((String)object);
        object = this.b.l();
        if (object != null) {
            object2 = this.b;
            object.b((h)object2);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

