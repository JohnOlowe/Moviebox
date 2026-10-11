/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.member.view.CheckInView;
import com.transsion.member.view.CheckInView$b;
import com.transsion.member.view.CheckInView$d;
import com.transsion.member.view.b;
import kotlin.jvm.internal.Intrinsics;

final class CheckInView$a
extends RecyclerView$Adapter {
    final /* synthetic */ CheckInView a;

    public CheckInView$a(CheckInView checkInView) {
        this.a = checkInView;
    }

    public static /* synthetic */ void g(CheckInView checkInView, int n8, CheckInView$b checkInView$b, View view) {
        CheckInView$a.i(checkInView, n8, checkInView$b, view);
    }

    private static final void i(CheckInView object, int n8, CheckInView$b object2, View view) {
        if ((object = CheckInView.access$getClickListener$p((CheckInView)object)) != null) {
            Integer n9 = n8;
            int n10 = ((CheckInView$b)object2).f();
            object2 = n10;
            object.invoke(n9, object2);
        }
    }

    public int getItemCount() {
        return CheckInView.access$getMaxLength$p(this.a);
    }

    public int getItemViewType(int n8) {
        CheckInView$d checkInView$d = CheckInView.access$getViewBinder$p(this.a);
        n8 = checkInView$d != null ? checkInView$d.b(n8) : 3;
        return n8;
    }

    public void h(CheckInView$b checkInView$b, int n8) {
        Intrinsics.h(checkInView$b, "holder");
        Object object = CheckInView.access$getViewBinder$p(this.a);
        if (object != null) {
            object.a(checkInView$b, n8);
        }
        object = checkInView$b.itemView;
        CheckInView checkInView = this.a;
        b b9 = new b(checkInView, n8, checkInView$b);
        ((View)object).setOnClickListener(b9);
    }

    public CheckInView$b j(ViewGroup view, int n8) {
        int n9;
        Intrinsics.h(view, "parent");
        CheckInView checkInView = this.a;
        LayoutInflater layoutInflater = LayoutInflater.from(checkInView.getContext());
        switch (n8) {
            default: {
                CheckInView checkInView2 = this.a;
                n9 = CheckInView.access$getUnActiveItemLayoutId$p(checkInView2);
                break;
            }
            case 6: {
                CheckInView checkInView3 = this.a;
                n9 = CheckInView.access$getUnActiveEndLayoutId$p(checkInView3);
                break;
            }
            case 5: {
                CheckInView checkInView4 = this.a;
                n9 = CheckInView.access$getActiveEndLayoutId$p(checkInView4);
                break;
            }
            case 4: {
                CheckInView checkInView5 = this.a;
                n9 = CheckInView.access$getDoneEndLayoutId$p(checkInView5);
                break;
            }
            case 3: {
                CheckInView checkInView6 = this.a;
                n9 = CheckInView.access$getUnActiveItemLayoutId$p(checkInView6);
                break;
            }
            case 2: {
                CheckInView checkInView7 = this.a;
                n9 = CheckInView.access$getActiveItemLayoutId$p(checkInView7);
                break;
            }
            case 1: {
                CheckInView checkInView8 = this.a;
                n9 = CheckInView.access$getDoneItemLayoutId$p(checkInView8);
            }
        }
        view = layoutInflater.inflate(n9, (ViewGroup)view, false);
        Intrinsics.g(view, "inflate(...)");
        CheckInView$b checkInView$b = new CheckInView$b(checkInView, view, n8);
        return checkInView$b;
    }
}

