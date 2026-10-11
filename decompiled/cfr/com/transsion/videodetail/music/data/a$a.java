/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.videodetail.music.data.a;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, String string2, int n8, String string3, Continuation continuation, int n9, Object object2) {
        if (object2 == null) {
            int n10 = n9 & 2;
            if (n10 != 0) {
                n8 = 20;
            }
            if ((n9 &= 4) != 0) {
                string3 = vg.a.a.a();
            }
            return object.b(string2, n8, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMusicLikedList");
        throw object;
    }

    public static /* synthetic */ Object b(a object, RequestBody requestBody, String string2, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(requestBody, string2, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: likeMusic");
        throw object;
    }
}

