/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.transsion.lib_web.download_render.g;
import kotlin.coroutines.Continuation;
import vg.a;

public abstract class g$a {
    public static /* synthetic */ Object a(g object, String string2, String string3, String string4, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 4) != 0) {
                string4 = a.a.a();
            }
            return object.a(string2, string3, string4, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPageListData");
        throw object;
    }
}

