/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.b;
import kotlin.coroutines.Continuation;
import vg.a;

public abstract class b$a {
    public static /* synthetic */ Object a(b object, String string2, int n8, int n9, String string3, Continuation continuation, int n10, Object object2) {
        if (object2 == null) {
            if ((n10 &= 8) != 0) {
                string3 = a.a.a();
            }
            return object.b(string2, n8, n9, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoPlayInfo");
        throw object;
    }

    public static /* synthetic */ Object b(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.a(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoSeasonInfo");
        throw object;
    }
}

