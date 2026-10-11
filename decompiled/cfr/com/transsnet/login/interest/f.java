/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsnet.login.R$layout;
import com.transsnet.login.R$mipmap;
import com.transsnet.login.interest.e;
import com.transsnet.login.interest.f$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends RecyclerView$Adapter {
    private final List a;
    private final Function1 b;
    private final ArrayList c;
    private final ArrayList d;

    public f(List object, Function1 object2) {
        Intrinsics.h(object, "dataList");
        Intrinsics.h(object2, "listener");
        this.a = object;
        this.b = object2;
        this.c = object;
        object = R$mipmap.login_interest_animal_plant;
        object2 = R$mipmap.login_interest_sport;
        Integer n8 = R$mipmap.login_interest_food;
        Integer n9 = R$mipmap.login_interest_game;
        Integer n10 = R$mipmap.login_interest_transportation;
        Integer n11 = R$mipmap.login_interest_fitness;
        Integer n12 = R$mipmap.login_interest_music;
        Integer n13 = R$mipmap.login_interest_animation;
        Integer n14 = R$mipmap.login_interest_art;
        Integer n15 = R$mipmap.login_interest_travel;
        Integer n16 = R$mipmap.login_interest_comedy;
        Integer n17 = R$mipmap.login_interest_fashion;
        Object[] objectArray = new Integer[]{object, object2, n8, n9, n10, n11, n12, n13, n14, n15, n16, n17};
        this.d = object = CollectionsKt.h(objectArray);
    }

    public static /* synthetic */ void g(f f9, int n8, View view) {
        f.j(f9, n8, view);
    }

    private static final void j(f object, int n8, View view) {
        Object object2;
        boolean bl = view.isSelected();
        boolean bl2 = bl ^ true;
        if (!bl) {
            ArrayList arrayList = ((f)object).c;
            object2 = n8;
            arrayList.add(object2);
        } else {
            ArrayList arrayList = ((f)object).c;
            object2 = n8;
            arrayList.remove(object2);
        }
        view.setSelected(bl2);
        object2 = ((f)object).b;
        object = ((f)object).c;
        object2.invoke(object);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final List h() {
        return this.c;
    }

    public void i(f$a object, int n8) {
        Intrinsics.h(object, "holder");
        Object object2 = (String)this.a.get(n8);
        ((f$a)object).g().setText((CharSequence)object2);
        object2 = ((f$a)object).f();
        Object object3 = this.d.get(n8);
        Intrinsics.g(object3, "get(...)");
        int bl = ((Number)object3).intValue();
        ((AppCompatImageView)object2).setImageResource(bl);
        object2 = ((RecyclerView$b0)object).itemView;
        object3 = this.c;
        Integer n9 = n8;
        boolean bl2 = ((ArrayList)object3).contains(n9);
        ((View)object2).setSelected(bl2);
        object = ((RecyclerView$b0)object).itemView;
        object2 = new e(this, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public f$a k(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n9 = R$layout.login_item_interest;
        view = layoutInflater.inflate(n9, (ViewGroup)view, false);
        Intrinsics.g(view, "inflate(...)");
        f$a f$a = new f$a(view);
        return f$a;
    }
}

