/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tencent.mmkv.MMKV;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class ShortTvViewModel$getOperatingList$1$a
implements c {
    final /* synthetic */ ShortTvViewModel a;

    ShortTvViewModel$getOperatingList$1$a(ShortTvViewModel shortTvViewModel) {
        this.a = shortTvViewModel;
    }

    public final Object a(OperatingResp operatingResp, Continuation continuation) {
        int n8;
        Object object;
        Iterator iterator = lg.a.a;
        if (operatingResp != null && (object = operatingResp.getItems()) != null) {
            int bl = object.size();
            object = Boxing.d(bl);
        } else {
            boolean bl = false;
            object = null;
        }
        String string2 = operatingResp != null ? operatingResp.getVersion() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "1---Operating \u63a5\u53e3\u8fd4\u56de opsSize:";
        stringBuilder.append(string3);
        stringBuilder.append(object);
        stringBuilder.append("\uff0cversion\uff1a");
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        string2 = stringBuilder.toString();
        int n9 = 4;
        object = "ShortTvViewModel";
        stringBuilder = null;
        a$a.f((a$a)((Object)iterator), (String)object, string2, false, n9, null);
        if (operatingResp != null && (iterator = (Collection)operatingResp.getBanners()) != null && (n8 = iterator.isEmpty()) == 0) {
            iterator = ShortTvViewModel.r(this.a);
            boolean bl = true;
            ((AtomicBoolean)((Object)iterator)).set(bl);
        }
        if (operatingResp != null) {
            iterator = operatingResp.getVersion();
        } else {
            n8 = 0;
            iterator = null;
        }
        if (iterator != null && (n8 = iterator.length()) != 0) {
            iterator = h.a.d();
            if (operatingResp != null) {
                object = operatingResp.getVersion();
            } else {
                boolean bl = false;
                object = null;
            }
            string2 = "key_short_tv_operation_version";
            ((MMKV)((Object)iterator)).putString(string2, (String)object);
        }
        ShortTvViewModel.F(this.a, operatingResp);
        iterator = this.a.c0().f();
        if (iterator != null && (iterator = (ShortTVRespData)this.a.c0().f()) != null && (iterator = ((ShortTVRespData)((Object)iterator)).getItems()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                object = (Subject)iterator.next();
                string2 = operatingResp != null ? operatingResp.getOps() : null;
                ((Subject)object).setOps(string2);
            }
        }
        this.a.i0().n(operatingResp);
        return Unit.a;
    }
}

