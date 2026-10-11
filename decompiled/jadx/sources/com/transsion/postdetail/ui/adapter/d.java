package com.transsion.postdetail.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import so.v;

/* compiled from: source */
public final class d extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final String f58276a;

    /* compiled from: source */
    public final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final v f58277a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f58278b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(d dVar, v vVar) {
            super(vVar.getRoot());
            Intrinsics.h(vVar, "binding");
            this.f58278b = dVar;
            this.f58277a = vVar;
        }

        public final v f() {
            return this.f58277a;
        }
    }

    public d(String str) {
        this.f58276a = str;
    }

    /* renamed from: g */
    public void onBindViewHolder(a aVar, int i11) {
        Intrinsics.h(aVar, "holder");
        aVar.f().f63569b.setText(this.f58276a);
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: h */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        v c11 = v.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new a(this, c11);
    }
}
