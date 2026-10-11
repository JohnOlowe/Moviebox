package com.transsion.home.fragment.bottom;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.d;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.fragment.RoomHomeFragment;
import gl.w;
import jg.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/home/fragment/bottom/BottomRoomFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/w;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "a0", "(Landroid/view/LayoutInflater;)Lgl/w;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "b0", "Lcom/transsion/room/fragment/RoomHomeFragment;", "a", "Lcom/transsion/room/fragment/RoomHomeFragment;", "roomHomeFragment", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BottomRoomFragment extends BaseFragment<w> {

    /* renamed from: a  reason: collision with root package name */
    private RoomHomeFragment f54002a;

    /* renamed from: a0 */
    public w getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        w c11 = w.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void b0() {
        Unit unit;
        if (isAdded() && !isDetached() && !isRemoving()) {
            try {
                Result.Companion companion = Result.Companion;
                RoomHomeFragment roomHomeFragment = this.f54002a;
                if (roomHomeFragment != null) {
                    roomHomeFragment.e(true);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        ConstraintLayout constraintLayout;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        w wVar = (w) getMViewBinding();
        if (!(wVar == null || (view2 = wVar.f61558c) == null || (layoutParams = view2.getLayoutParams()) == null)) {
            layoutParams.height = d.c();
        }
        w wVar2 = (w) getMViewBinding();
        if (wVar2 != null && (constraintLayout = wVar2.f61559d) != null) {
            c.k(constraintLayout);
        }
    }

    public void lazyLoadData() {
        RoomHomeFragment roomHomeFragment = this.f54002a;
        if (roomHomeFragment != null) {
            getChildFragmentManager().p().s(R$id.fl_container, roomHomeFragment).i();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f54002a = RoomHomeFragment.a.b(RoomHomeFragment.f60327r, RoomHomeParentType.BOTTOM_TAB, (String) null, (String) null, 6, (Object) null);
    }
}
