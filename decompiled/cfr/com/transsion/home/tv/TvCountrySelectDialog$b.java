/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.tv.TvCountrySelectDialog;
import gl.i;
import java.util.Collection;
import kotlin.text.StringsKt;

public final class TvCountrySelectDialog$b
implements TextWatcher {
    final /* synthetic */ i a;
    final /* synthetic */ TvCountrySelectDialog b;

    TvCountrySelectDialog$b(i i8, TvCountrySelectDialog tvCountrySelectDialog) {
        this.a = i8;
        this.b = tvCountrySelectDialog;
    }

    public void afterTextChanged(Editable object) {
        if ((object = object != null ? object.toString() : null) == null) {
            object = "";
        }
        object = ((Object)StringsKt.n1((CharSequence)object)).toString();
        Object object2 = this.a.d;
        int n8 = object.length();
        n8 = n8 == 0 ? 8 : 0;
        ((ImageView)object2).setVisibility(n8);
        object2 = TvCountrySelectDialog.u0(this.b);
        object = TvCountrySelectDialog.t0(this.b, (String)object);
        ((BaseQuickAdapter)object2).n1((Collection)object);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

