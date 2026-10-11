package com.transsion.home.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends n {

    /* renamed from: a  reason: collision with root package name */
    private final int f54806a;

    public d(int i11) {
        this.f54806a = i11;
    }

    private final int k(RecyclerView.m mVar, View view) {
        return (view.getLeft() - mVar.getPaddingLeft()) - this.f54806a;
    }

    private final int l(RecyclerView.m mVar, View view) {
        return view.getTop() - mVar.getPaddingTop();
    }

    public int[] calculateDistanceToFinalSnap(RecyclerView.m mVar, View view) {
        Intrinsics.h(mVar, "layoutManager");
        Intrinsics.h(view, "targetView");
        if (mVar.canScrollHorizontally()) {
            return new int[]{k(mVar, view), 0};
        } else if (mVar.canScrollVertically()) {
            return new int[]{0, l(mVar, view)};
        } else {
            return new int[]{0, 0};
        }
    }
}
