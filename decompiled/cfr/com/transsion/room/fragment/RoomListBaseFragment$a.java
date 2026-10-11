/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.fragment.RoomListBaseFragment;
import com.transsion.room.helper.l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import sj.a;

public final class RoomListBaseFragment$a
implements a {
    final /* synthetic */ RoomListBaseFragment a;

    RoomListBaseFragment$a(RoomListBaseFragment roomListBaseFragment) {
        this.a = roomListBaseFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block3: {
            block2: {
                object = this.a;
                try {
                    Object object2 = Result.Companion;
                    object2 = ((RoomListBaseFragment)object).u0();
                    if (object2 == null) break block2;
                    Object object3 = object2 = ((BaseQuickAdapter)object2).getItem(n8);
                    object3 = (RoomItem)object2;
                    if (object3 == null) break block2;
                    l l9 = l.a;
                    String string2 = RoomListBaseFragment.r0((RoomListBaseFragment)object);
                    String string3 = ((RoomListBaseFragment)object).pageName();
                    l9.i(string2, string3, n8, l8, (RoomItem)object3);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }
}

