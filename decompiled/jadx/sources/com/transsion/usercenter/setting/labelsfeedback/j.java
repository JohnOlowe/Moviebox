package com.transsion.usercenter.setting.labelsfeedback;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import fw.h0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j extends RecyclerView.Adapter {

    /* compiled from: source */
    public final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f69558a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j jVar, h0 h0Var) {
            super(h0Var.getRoot());
            Intrinsics.h(h0Var, "binding");
            this.f69558a = jVar;
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(a aVar, int i11) {
        Intrinsics.h(aVar, "holder");
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: h */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        h0 c11 = h0.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new a(this, c11);
    }
}
