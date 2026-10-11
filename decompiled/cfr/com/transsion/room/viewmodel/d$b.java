/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.room.bean.CheckNameBean;
import com.transsion.room.viewmodel.d;
import lg.a$a;
import sg.a;

public final class d$b
extends a {
    final /* synthetic */ d d;

    d$b(d d9) {
        this.d = d9;
    }

    public void a(String charSequence, String string2) {
        this.d.h().q(null);
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("onFailure message..");
        ((StringBuilder)charSequence).append(string2);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }

    public void e(CheckNameBean object) {
        Object object2 = this.d.h();
        ((b0)object2).q(object);
        a$a a$a = lg.a.a;
        object = object != null ? ((CheckNameBean)object).getGroupId() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onSuccess groupId..");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "RoomModel", string2, false, 4, null);
    }
}

