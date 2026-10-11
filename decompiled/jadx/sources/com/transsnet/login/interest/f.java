package com.transsnet.login.interest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsnet.login.R$id;
import com.transsnet.login.R$layout;
import com.transsnet.login.R$mipmap;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f72328a;

    /* renamed from: b  reason: collision with root package name */
    private final Function1 f72329b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList f72330c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList f72331d = CollectionsKt.h(Integer.valueOf(R$mipmap.login_interest_animal_plant), Integer.valueOf(R$mipmap.login_interest_sport), Integer.valueOf(R$mipmap.login_interest_food), Integer.valueOf(R$mipmap.login_interest_game), Integer.valueOf(R$mipmap.login_interest_transportation), Integer.valueOf(R$mipmap.login_interest_fitness), Integer.valueOf(R$mipmap.login_interest_music), Integer.valueOf(R$mipmap.login_interest_animation), Integer.valueOf(R$mipmap.login_interest_art), Integer.valueOf(R$mipmap.login_interest_travel), Integer.valueOf(R$mipmap.login_interest_comedy), Integer.valueOf(R$mipmap.login_interest_fashion));

    /* compiled from: source */
    public static final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final AppCompatTextView f72332a;

        /* renamed from: b  reason: collision with root package name */
        private final AppCompatImageView f72333b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            View findViewById = view.findViewById(R$id.tv_interest);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f72332a = (AppCompatTextView) findViewById;
            View findViewById2 = view.findViewById(R$id.iv_interest);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f72333b = (AppCompatImageView) findViewById2;
        }

        public final AppCompatImageView f() {
            return this.f72333b;
        }

        public final AppCompatTextView g() {
            return this.f72332a;
        }
    }

    public f(List list, Function1 function1) {
        Intrinsics.h(list, "dataList");
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f72328a = list;
        this.f72329b = function1;
    }

    /* access modifiers changed from: private */
    public static final void j(f fVar, int i11, View view) {
        boolean isSelected = view.isSelected();
        boolean z10 = !isSelected;
        if (!isSelected) {
            fVar.f72330c.add(Integer.valueOf(i11));
        } else {
            fVar.f72330c.remove(Integer.valueOf(i11));
        }
        view.setSelected(z10);
        fVar.f72329b.invoke(fVar.f72330c);
    }

    public int getItemCount() {
        return this.f72328a.size();
    }

    public final List h() {
        return this.f72330c;
    }

    /* renamed from: i */
    public void onBindViewHolder(a aVar, int i11) {
        Intrinsics.h(aVar, "holder");
        aVar.g().setText((String) this.f72328a.get(i11));
        AppCompatImageView f11 = aVar.f();
        Object obj = this.f72331d.get(i11);
        Intrinsics.g(obj, "get(...)");
        f11.setImageResource(((Number) obj).intValue());
        aVar.itemView.setSelected(this.f72330c.contains(Integer.valueOf(i11)));
        aVar.itemView.setOnClickListener(new e(this, i11));
    }

    /* renamed from: k */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.login_item_interest, viewGroup, false);
        Intrinsics.g(inflate, "inflate(...)");
        return new a(inflate);
    }
}
