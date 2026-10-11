/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

public final class a$b
implements vo.a {
    final /* synthetic */ a a;
    final /* synthetic */ LayerFlag b;
    final /* synthetic */ Object[] c;

    a$b(a a9, LayerFlag layerFlag, Object[] objectArray) {
        this.a = a9;
        this.b = layerFlag;
        this.c = objectArray;
    }

    public boolean a(Object object) {
        Intrinsics.h(object, "data");
        return object instanceof BaseLayer;
    }

    public void c(BaseLayer baseLayer) {
        Intrinsics.h(baseLayer, "listener");
        a a9 = this.a;
        LayerFlag layerFlag = this.b;
        Object[] objectArray = this.c;
        int n8 = objectArray.length;
        objectArray = Arrays.copyOf(objectArray, n8);
        com.transsion.postdetail.layer.a.a(a9, baseLayer, layerFlag, objectArray);
    }
}

