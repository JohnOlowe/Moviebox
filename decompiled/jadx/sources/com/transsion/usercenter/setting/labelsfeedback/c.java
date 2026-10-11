package com.transsion.usercenter.setting.labelsfeedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import fw.f0;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final FbDataModel f69533a;

    /* renamed from: b  reason: collision with root package name */
    private d f69534b;

    /* renamed from: c  reason: collision with root package name */
    private zw.a f69535c;

    /* compiled from: source */
    public final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final ConstraintLayout f69536a;

        /* renamed from: b  reason: collision with root package name */
        private final AppCompatTextView f69537b;

        /* renamed from: c  reason: collision with root package name */
        private final AppCompatCheckBox f69538c;

        /* renamed from: d  reason: collision with root package name */
        private final View f69539d;

        /* renamed from: e  reason: collision with root package name */
        private final View f69540e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f69541f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c cVar, f0 f0Var) {
            super(f0Var.getRoot());
            Intrinsics.h(f0Var, "binding");
            this.f69541f = cVar;
            ConstraintLayout b11 = f0Var.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            this.f69536a = b11;
            AppCompatTextView appCompatTextView = f0Var.f73272e;
            Intrinsics.g(appCompatTextView, "textView");
            this.f69537b = appCompatTextView;
            AppCompatCheckBox appCompatCheckBox = f0Var.f73271d;
            Intrinsics.g(appCompatCheckBox, "radioButton");
            this.f69538c = appCompatCheckBox;
            View view = f0Var.f73269b;
            Intrinsics.g(view, "bgView");
            this.f69539d = view;
            View view2 = f0Var.f73270c;
            Intrinsics.g(view2, "divider");
            this.f69540e = view2;
        }

        public final View f() {
            return this.f69539d;
        }

        public final View g() {
            return this.f69540e;
        }

        public final AppCompatCheckBox h() {
            return this.f69538c;
        }

        public final AppCompatTextView i() {
            return this.f69537b;
        }
    }

    public c(FbDataModel fbDataModel) {
        Intrinsics.h(fbDataModel, "model");
        this.f69533a = fbDataModel;
    }

    /* access modifiers changed from: private */
    public static final void i(int i11, c cVar, View view) {
        Integer num;
        Set<Number> h11 = SetsKt.h(Integer.valueOf(i11));
        Integer selectedIndex = cVar.f69533a.getSelectedIndex();
        if (selectedIndex != null) {
            h11.add(Integer.valueOf(selectedIndex.intValue()));
        }
        FbDataModel fbDataModel = cVar.f69533a;
        Integer selectedIndex2 = fbDataModel.getSelectedIndex();
        if (selectedIndex2 != null && selectedIndex2.intValue() == i11) {
            num = null;
        } else {
            num = Integer.valueOf(i11);
        }
        fbDataModel.setSelectedIndex(num);
        for (Number intValue : h11) {
            cVar.notifyItemChanged(intValue.intValue());
        }
        cVar.f69533a.setSelectedId((Integer) null);
        Integer selectedIndex3 = cVar.f69533a.getSelectedIndex();
        if (selectedIndex3 != null) {
            int intValue2 = selectedIndex3.intValue();
            FbDataModel fbDataModel2 = cVar.f69533a;
            fbDataModel2.setSelectedId(Integer.valueOf(fbDataModel2.getOptions().get(intValue2).getId()));
        }
        d dVar = cVar.f69534b;
        if (dVar != null) {
            dVar.m(cVar);
        }
    }

    public int getItemCount() {
        return this.f69533a.getOptions().size();
    }

    public int getItemViewType(int i11) {
        return super.getItemViewType(i11);
    }

    /* renamed from: h */
    public void onBindViewHolder(a aVar, int i11) {
        boolean z10;
        int i12;
        Intrinsics.h(aVar, "holder");
        FbOption fbOption = this.f69533a.getOptions().get(i11);
        Integer selectedIndex = this.f69533a.getSelectedIndex();
        if (selectedIndex != null && selectedIndex.intValue() == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        aVar.i().setText(fbOption.getName());
        aVar.h().setChecked(z10);
        View f11 = aVar.f();
        if (i11 == 0) {
            jg.c.g(aVar.g());
            i12 = R$drawable.bg_radius_top_6_color_white_6p;
        } else if (i11 == this.f69533a.getOptions().size() - 1) {
            i12 = R$drawable.bg_radius_bottom_6_color_white_6p;
        } else {
            i12 = R$color.white_6;
        }
        f11.setBackgroundResource(i12);
        aVar.i().setOnClickListener(new b(i11, this));
    }

    /* renamed from: j */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        f0 c11 = f0.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new a(this, c11);
    }

    public final void k(zw.a aVar) {
        this.f69535c = aVar;
    }

    public final void l(d dVar) {
        this.f69534b = dVar;
    }
}
