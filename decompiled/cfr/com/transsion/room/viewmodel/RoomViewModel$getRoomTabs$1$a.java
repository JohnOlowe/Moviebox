/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import com.transsion.room.viewmodel.RoomViewModel;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class RoomViewModel$getRoomTabs$1$a
implements c {
    final /* synthetic */ RoomViewModel a;
    final /* synthetic */ String b;

    RoomViewModel$getRoomTabs$1$a(RoomViewModel roomViewModel, String string2) {
        this.a = roomViewModel;
        this.b = string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object a(RoomTabBean object, Continuation object2) {
        Object object3;
        int n8;
        Object object4;
        boolean bl;
        if (object != null && (object2 = (Collection)((RoomTabBean)object).getItems()) != null && !(bl = object2.isEmpty())) {
            object2 = this.a;
            RoomViewModel.q((RoomViewModel)object2, (RoomTabBean)object);
        }
        bl = false;
        object2 = null;
        if (object != null) {
            object4 = ((RoomTabBean)object).getVersion();
        } else {
            n8 = 0;
            object4 = null;
        }
        if (object4 != null && (n8 = object4.length()) != 0) {
            if (object == null || (object4 = ((RoomTabBean)object).getVersion()) == null) {
                object4 = "1";
            }
            if ((n8 = (int)(Intrinsics.c(object4, object3 = this.b) ? 1 : 0)) == 0) {
                object3 = lg.a.a;
                object4 = this.b;
                if (object != null) {
                    object2 = ((RoomTabBean)object).getVersion();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getRoomTabs update tab\uff0c savedVersion:");
                stringBuilder.append((String)object4);
                object4 = ", newVersion:";
                stringBuilder.append((String)object4);
                stringBuilder.append((String)object2);
                stringBuilder.append(" ");
                String string2 = stringBuilder.toString();
                int n9 = 4;
                String string3 = "RoomViewModel";
                a$a.f((a$a)object3, string3, string2, false, n9, null);
                object2 = RoomViewModel.l(this.a);
                ((b0)object2).n(object);
                return Unit.a;
            }
        }
        object4 = lg.a.a;
        if (object != null) {
            object2 = ((RoomTabBean)object).getVersion();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("getRoomTabs version same, version:");
        ((StringBuilder)object).append((String)object2);
        object = ((StringBuilder)object).toString();
        bl = true;
        object3 = "RoomViewModel";
        ((a$a)object4).c((String)object3, (String)object, bl);
        return Unit.a;
    }
}

