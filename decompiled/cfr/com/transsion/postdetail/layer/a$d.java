/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import vo.d;

public final class a$d
implements vo.a {
    final /* synthetic */ a a;
    final /* synthetic */ LayerFlag b;
    final /* synthetic */ Object[] c;

    a$d(a a9, LayerFlag layerFlag, Object[] objectArray) {
        this.a = a9;
        this.b = layerFlag;
        this.c = objectArray;
    }

    public boolean a(Object object) {
        Intrinsics.h(object, "data");
        return object instanceof d;
    }

    public void c(d d9) {
        Intrinsics.h(d9, "listener");
        a a9 = this.a;
        LayerFlag layerFlag = this.b;
        Object[] objectArray = this.c;
        int n8 = objectArray.length;
        objectArray = Arrays.copyOf(objectArray, n8);
        com.transsion.postdetail.layer.a.b(a9, d9, layerFlag, objectArray);
    }
}

