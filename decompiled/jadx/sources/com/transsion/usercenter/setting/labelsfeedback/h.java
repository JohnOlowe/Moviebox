package com.transsion.usercenter.setting.labelsfeedback;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsnet.loginapi.bean.Country;
import fw.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class h extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final FbDataModel f69545a;

    /* renamed from: b  reason: collision with root package name */
    private final i f69546b;

    /* renamed from: c  reason: collision with root package name */
    private a f69547c;

    /* compiled from: source */
    public final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final LinearLayout f69548a;

        /* renamed from: b  reason: collision with root package name */
        private final UCEditText f69549b;

        /* renamed from: c  reason: collision with root package name */
        private final AppCompatTextView f69550c;

        /* renamed from: d  reason: collision with root package name */
        private final ShapeableImageView f69551d;

        /* renamed from: e  reason: collision with root package name */
        private final AppCompatEditText f69552e;

        /* renamed from: f  reason: collision with root package name */
        private final AppCompatEditText f69553f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ h f69554g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(h hVar, g0 g0Var) {
            super(g0Var.getRoot());
            Intrinsics.h(g0Var, "binding");
            this.f69554g = hVar;
            LinearLayout b11 = g0Var.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            this.f69548a = b11;
            UCEditText uCEditText = g0Var.f73283d;
            Intrinsics.g(uCEditText, "editText");
            this.f69549b = uCEditText;
            AppCompatTextView appCompatTextView = g0Var.f73281b;
            Intrinsics.g(appCompatTextView, "countTextView");
            this.f69550c = appCompatTextView;
            ShapeableImageView shapeableImageView = g0Var.f73284e;
            Intrinsics.g(shapeableImageView, "imageView");
            this.f69551d = shapeableImageView;
            AppCompatEditText appCompatEditText = g0Var.f73282c;
            Intrinsics.g(appCompatEditText, "countryEditText");
            this.f69552e = appCompatEditText;
            AppCompatEditText appCompatEditText2 = g0Var.f73285f;
            Intrinsics.g(appCompatEditText2, "phoneEditText");
            this.f69553f = appCompatEditText2;
        }

        public final AppCompatTextView f() {
            return this.f69550c;
        }

        public final AppCompatEditText g() {
            return this.f69552e;
        }

        public final UCEditText h() {
            return this.f69549b;
        }

        public final ShapeableImageView i() {
            return this.f69551d;
        }

        public final AppCompatEditText j() {
            return this.f69553f;
        }

        public final LinearLayout k() {
            return this.f69548a;
        }
    }

    public h(FbDataModel fbDataModel, i iVar) {
        Intrinsics.h(fbDataModel, "model");
        this.f69545a = fbDataModel;
        this.f69546b = iVar;
    }

    /* access modifiers changed from: private */
    public static final void o(h hVar, View view) {
        i iVar = hVar.f69546b;
        if (iVar != null) {
            iVar.e(hVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void p(h hVar, View view) {
        i iVar = hVar.f69546b;
        if (iVar != null) {
            iVar.a(hVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void q(h hVar, View view) {
        i iVar = hVar.f69546b;
        if (iVar != null) {
            iVar.k(hVar);
        }
    }

    public int getItemCount() {
        return 1;
    }

    public final void j(Country country) {
        AppCompatEditText g11;
        if (country != null) {
            this.f69545a.getContact().setCountry(country);
            String str = country.getCountry_s() + " +" + country.getCode();
            a aVar = this.f69547c;
            if (aVar != null && (g11 = aVar.g()) != null) {
                g11.setText(str);
            }
        }
    }

    public final void k(String str) {
        ShapeableImageView i11;
        i iVar;
        this.f69545a.setImagePath(str);
        a aVar = this.f69547c;
        if (aVar != null && (i11 = aVar.i()) != null && (iVar = this.f69546b) != null) {
            iVar.c(this, i11);
        }
    }

    public final i l() {
        return this.f69546b;
    }

    public final FbDataModel m() {
        return this.f69545a;
    }

    /* renamed from: n */
    public void onBindViewHolder(a aVar, int i11) {
        Intrinsics.h(aVar, "holder");
        aVar.k().setOnClickListener(new e(this));
        aVar.i().setOnClickListener(new f(this));
        aVar.f().setText("0/500");
        aVar.h().addTextChangedListener(new b(aVar, this));
        aVar.g().setOnClickListener(new g(this));
        aVar.j().addTextChangedListener(new c(this));
        String content = this.f69545a.getContent();
        if (content != null) {
            aVar.h().setText(new SpannableStringBuilder(content));
        }
        k(this.f69545a.getImagePath());
        j(this.f69545a.getContact().getCountry());
        aVar.j().setText(new SpannableStringBuilder(this.f69545a.getContact().getPhone()));
    }

    /* renamed from: r */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        g0 c11 = g0.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        a aVar = new a(this, c11);
        this.f69547c = aVar;
        return aVar;
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f69555a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f69556b;

        public b(a aVar, h hVar) {
            this.f69555a = aVar;
            this.f69556b = hVar;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            String str;
            String obj;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            AppCompatTextView f11 = this.f69555a.f();
            f11.setText(i11 + "/" + 500);
            FbDataModel m11 = this.f69556b.m();
            if (editable == null || (obj = editable.toString()) == null) {
                str = null;
            } else {
                str = StringsKt.n1(obj).toString();
            }
            m11.setContent(str);
            i l11 = this.f69556b.l();
            if (l11 != null) {
                l11.b(this.f69556b);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f69557a;

        public c(h hVar) {
            this.f69557a = hVar;
        }

        public void afterTextChanged(Editable editable) {
            String str;
            FBContact contact = this.f69557a.m().getContact();
            if (editable == null || (str = editable.toString()) == null) {
                str = "";
            }
            contact.setPhone(str);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
