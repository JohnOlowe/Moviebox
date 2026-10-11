/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.bottom;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.d;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.fragment.RoomHomeFragment;
import com.transsion.room.fragment.RoomHomeFragment$a;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class BottomRoomFragment
extends BaseFragment {
    private RoomHomeFragment a;

    public gl.w a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.w.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b0() {
        Throwable throwable2;
        block5: {
            Object object;
            block4: {
                boolean bl;
                block3: {
                    bl = this.isAdded();
                    if (!bl) return;
                    bl = this.isDetached();
                    if (bl) return;
                    bl = this.isRemoving();
                    if (bl) {
                        return;
                    }
                    try {
                        object = Result.Companion;
                        object = this.a;
                        if (object == null) break block3;
                        boolean bl2 = true;
                        ((RoomHomeFragment)object).e(bl2);
                        object = Unit.a;
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                bl = false;
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (gl.w)this.getMViewBinding();
        if (object != null && (object = ((gl.w)object).c) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n8;
            ((ViewGroup.LayoutParams)object).height = n8 = d.c();
        }
        if ((object = (gl.w)this.getMViewBinding()) != null && (object = ((gl.w)object).d) != null) {
            c.k((View)object);
        }
    }

    public void lazyLoadData() {
        Object object = this.a;
        if (object != null) {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.fl_container;
            object = w8.s(n8, (Fragment)object);
            ((w)object).i();
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        RoomHomeFragment$a roomHomeFragment$a = RoomHomeFragment.r;
        RoomHomeParentType roomHomeParentType = RoomHomeParentType.BOTTOM_TAB;
        this.a = object = RoomHomeFragment$a.b(roomHomeFragment$a, roomHomeParentType, null, null, 6, null);
    }
}

