package com.transsion.shorttv._channel.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R0\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0012j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/ShortTvOffsetGridLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "Landroid/content/Context;", "context", "", "spanCount", "orientation", "", "reverseLayout", "<init>", "(Landroid/content/Context;IIZ)V", "Landroidx/recyclerview/widget/RecyclerView$y;", "state", "", "onLayoutCompleted", "(Landroidx/recyclerview/widget/RecyclerView$y;)V", "computeVerticalScrollOffset", "(Landroidx/recyclerview/widget/RecyclerView$y;)I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "j", "Ljava/util/HashMap;", "heightMap", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvOffsetGridLayoutManager extends GridLayoutManager {

    /* renamed from: j  reason: collision with root package name */
    private final HashMap f64791j = new HashMap();

    public ShortTvOffsetGridLayoutManager(Context context, int i11, int i12, boolean z10) {
        super(context, i11, i12, z10);
    }

    public int computeVerticalScrollOffset(RecyclerView.y yVar) {
        int i11;
        Intrinsics.h(yVar, "state");
        int i12 = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        try {
            int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
            View findViewByPosition = findViewByPosition(findFirstVisibleItemPosition);
            int i13 = 0;
            for (int i14 = 0; i14 < findFirstVisibleItemPosition; i14++) {
                Integer num = (Integer) this.f64791j.get(Integer.valueOf(i14));
                if (num != null) {
                    i11 = num.intValue();
                } else {
                    i11 = 0;
                }
                i13 += i11;
            }
            if (findViewByPosition != null) {
                i12 = findViewByPosition.getTop();
            }
            return i13 - i12;
        } catch (Exception e11) {
            e11.printStackTrace();
            return super.computeVerticalScrollOffset(yVar);
        }
    }

    public void onLayoutCompleted(RecyclerView.y yVar) {
        super.onLayoutCompleted(yVar);
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition >= 0 && findLastVisibleItemPosition >= 0 && findLastVisibleItemPosition >= findFirstVisibleItemPosition) {
            while (findFirstVisibleItemPosition < findLastVisibleItemPosition) {
                View childAt = getChildAt(findFirstVisibleItemPosition);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                    if (((GridLayoutManager.b) layoutParams).a() == 0) {
                        this.f64791j.put(Integer.valueOf(findFirstVisibleItemPosition), Integer.valueOf(childAt.getHeight()));
                    } else {
                        this.f64791j.put(Integer.valueOf(findFirstVisibleItemPosition), 0);
                    }
                }
                findFirstVisibleItemPosition++;
            }
        }
    }
}
