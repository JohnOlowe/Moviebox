/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.usercenter.setting.labelsfeedback.e;
import com.transsion.usercenter.setting.labelsfeedback.f;
import com.transsion.usercenter.setting.labelsfeedback.g;
import com.transsion.usercenter.setting.labelsfeedback.h$a;
import com.transsion.usercenter.setting.labelsfeedback.h$b;
import com.transsion.usercenter.setting.labelsfeedback.h$c;
import com.transsion.usercenter.setting.labelsfeedback.i;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsnet.loginapi.bean.Country;
import fw.g0;
import kotlin.jvm.internal.Intrinsics;

public final class h
extends RecyclerView$Adapter {
    private final FbDataModel a;
    private final i b;
    private h$a c;

    public h(FbDataModel fbDataModel, i i8) {
        Intrinsics.h(fbDataModel, "model");
        this.a = fbDataModel;
        this.b = i8;
    }

    public static /* synthetic */ void g(h h9, View view) {
        h.o(h9, view);
    }

    public static /* synthetic */ void h(h h9, View view) {
        h.p(h9, view);
    }

    public static /* synthetic */ void i(h h9, View view) {
        h.q(h9, view);
    }

    private static final void o(h h9, View object) {
        object = h9.b;
        if (object != null) {
            object.e(h9);
        }
    }

    private static final void p(h h9, View object) {
        object = h9.b;
        if (object != null) {
            object.a(h9);
        }
    }

    private static final void q(h h9, View object) {
        object = h9.b;
        if (object != null) {
            object.k(h9);
        }
    }

    public int getItemCount() {
        return 1;
    }

    public final void j(Country object) {
        if (object != null) {
            this.a.getContact().setCountry((Country)object);
            Object object2 = ((Country)object).getCountry_s();
            object = ((Country)object).getCode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" +");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            object2 = this.c;
            if (object2 != null && (object2 = ((h$a)object2).g()) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
        }
    }

    public final void k(String object) {
        Object object2 = this.a;
        ((FbDataModel)object2).setImagePath((String)object);
        object = this.c;
        if (object != null && (object = ((h$a)object).i()) != null && (object2 = this.b) != null) {
            object2.c(this, (AppCompatImageView)object);
        }
    }

    public final i l() {
        return this.b;
    }

    public final FbDataModel m() {
        return this.a;
    }

    public void n(h$a object, int n8) {
        Intrinsics.h(object, "holder");
        Object object2 = ((h$a)object).k();
        Object object3 = new e(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((h$a)object).i();
        object3 = new f(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        ((h$a)object).f().setText("0/500");
        object2 = ((h$a)object).h();
        object3 = new h$b((h$a)object, this);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
        object2 = ((h$a)object).g();
        object3 = new g(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((h$a)object).j();
        object3 = new h$c(this);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
        object2 = this.a.getContent();
        if (object2 != null) {
            object3 = ((h$a)object).h();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)object2);
            ((TextView)object3).setText(spannableStringBuilder);
        }
        object2 = this.a.getImagePath();
        this.k((String)object2);
        object2 = this.a.getContact().getCountry();
        this.j((Country)object2);
        object = ((h$a)object).j();
        object3 = this.a.getContact().getPhone();
        object2 = new SpannableStringBuilder((CharSequence)object3);
        ((TextView)object).setText((CharSequence)object2);
    }

    public h$a r(ViewGroup object, int n8) {
        h$a h$a;
        Intrinsics.h(object, "parent");
        object = g0.c(LayoutInflater.from(((View)object).getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        this.c = h$a = new h$a(this, (g0)object);
        return h$a;
    }
}

