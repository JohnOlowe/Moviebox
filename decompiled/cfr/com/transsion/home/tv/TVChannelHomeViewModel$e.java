/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import com.transsion.home.bean.SubOperateData;
import com.transsion.home.tv.TVChannelHomeViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import lg.a$a;
import sg.a;

public final class TVChannelHomeViewModel$e
extends a {
    final /* synthetic */ TVChannelHomeViewModel d;
    final /* synthetic */ long e;

    TVChannelHomeViewModel$e(TVChannelHomeViewModel tVChannelHomeViewModel, long l8) {
        this.d = tVChannelHomeViewModel;
        this.e = l8;
    }

    public void a(String object, String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("requestOperateData failed code=");
        stringBuilder.append((String)object);
        stringBuilder.append(" msg=");
        stringBuilder.append(string2);
        object = stringBuilder.toString();
        a$a.i("TVChannelHomeViewModel", (String)object, true);
        object = this.d;
        long l8 = this.e;
        TVChannelHomeViewModel.g((TVChannelHomeViewModel)object, l8, null);
    }

    public void e(SubOperateData object) {
        Object object2 = null;
        if (object != null) {
            Object object3 = ((SubOperateData)object).getItems();
            if (object3 != null) {
                object3 = (Collection)object3;
                object2 = CollectionsKt.U0((Collection)object3);
            }
            int n8 = 14;
            object3 = object;
            object2 = SubOperateData.copy$default((SubOperateData)object, (List)object2, null, null, null, n8, null);
        }
        object = this.d;
        long l8 = this.e;
        TVChannelHomeViewModel.g((TVChannelHomeViewModel)object, l8, object2);
    }
}

