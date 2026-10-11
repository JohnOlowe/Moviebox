package com.transsion.shorttv.ui.fragment.download;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment$initView$behavior$1", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinatorLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "child", "Landroid/view/View;", "target", "", "dx", "dy", "", "consumed", "type", "", "m0", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;II[II)V", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVDownloadReFragment$initView$behavior$1 extends AppBarLayout.Behavior {

    /* compiled from: source */
    public static final class a extends AppBarLayout.Behavior.a {
        a() {
        }

        public boolean a(AppBarLayout appBarLayout) {
            Intrinsics.h(appBarLayout, "appBarLayout");
            return true;
        }
    }

    ShortTVDownloadReFragment$initView$behavior$1() {
        u0(new a());
    }

    /* renamed from: m0 */
    public void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr, int i13) {
        Intrinsics.h(coordinatorLayout, "coordinatorLayout");
        Intrinsics.h(appBarLayout, "child");
        Intrinsics.h(view, "target");
        Intrinsics.h(iArr, "consumed");
        if (view instanceof RecyclerView) {
            if (i12 > 0 && view.canScrollVertically(1)) {
                return;
            }
            if (i12 < 0 && view.canScrollVertically(-1)) {
                return;
            }
        }
        super.m0(coordinatorLayout, appBarLayout, view, i11, i12, iArr, i13);
    }
}
