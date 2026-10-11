/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$RoomAdapter;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.helper.l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import lg.a$a;
import sj.a;

public final class RoomProvider$b
implements a {
    final /* synthetic */ RoomProvider$RoomAdapter a;
    final /* synthetic */ RoomProvider b;

    RoomProvider$b(RoomProvider$RoomAdapter roomProvider$RoomAdapter, RoomProvider roomProvider) {
        this.a = roomProvider$RoomAdapter;
        this.b = roomProvider;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        object = this.a;
        RoomProvider roomProvider = this.b;
        try {
            Object object2 = Result.Companion;
            Object object3 = lg.a.a;
            String string2 = RoomProvider.I();
            object2 = new StringBuilder();
            String[] stringArray = "1----------room report, position:";
            ((StringBuilder)object2).append((String)stringArray);
            ((StringBuilder)object2).append(n8);
            stringArray = ", duration:";
            ((StringBuilder)object2).append((String)stringArray);
            ((StringBuilder)object2).append(l8);
            object2 = ((StringBuilder)object2).toString();
            stringArray = new String[]{object2};
            int n9 = 4;
            Object object4 = null;
            a$a.r((a$a)object3, string2, stringArray, false, n9, null);
            object4 = object = ((BaseQuickAdapter)object).f0(n8);
            object4 = (RoomItem)object;
            if (object4 != null) {
                object2 = l.a;
                object3 = RoomProvider.G(roomProvider);
                string2 = RoomProvider.F();
                ((l)object2).i((String)object3, string2, n8, l8, (RoomItem)object4);
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        catch (Throwable throwable) {
            Object object5 = ResultKt.a(throwable);
            Result.constructor-impl(object5);
        }
    }
}

