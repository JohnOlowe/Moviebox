/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.b;
import io.reactivex.rxjava3.core.j;
import kotlin.coroutines.Continuation;
import vg.a;
import vg.a$a;

public abstract class b$a {
    public static /* synthetic */ j a(b object, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.h(string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkNewMessage");
        throw object;
    }

    public static /* synthetic */ j b(b object, String string2, String string3, int n8, String string4, int n9, Object object2) {
        if (object2 == null) {
            if ((n9 &= 8) != 0) {
                string4 = a.a.a();
            }
            return object.c(string2, string3, n8, string4);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLikeSubject");
        throw object;
    }

    public static /* synthetic */ Object c(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                string2 = null;
            }
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.e(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMineInfo");
        throw object;
    }

    public static /* synthetic */ j d(b object, String string2, String string3, int n8, String object2, String string4, int n9, Object object3) {
        if (object3 == null) {
            int n10 = n9 & 8;
            if (n10 != 0) {
                object2 = "PostRankTypeNew";
            }
            String string5 = object2;
            int n11 = n9 & 0x10;
            if (n11 != 0) {
                object2 = a.a;
                string4 = ((a$a)object2).a();
            }
            return object.i(string2, string3, n8, string5, string4);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyPostSubject");
        throw object;
    }

    public static /* synthetic */ Object e(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.a(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPostDetail");
        throw object;
    }

    public static /* synthetic */ j f(b object, String string2, String string3, int n8, String object2, String string4, int n9, Object object3) {
        if (object3 == null) {
            int n10 = n9 & 8;
            if (n10 != 0) {
                object2 = "PostRankTypeNew";
            }
            String string5 = object2;
            int n11 = n9 & 0x10;
            if (n11 != 0) {
                object2 = a.a;
                string4 = ((a$a)object2).a();
            }
            return object.d(string2, string3, n8, string5, string4);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPostSubject");
        throw object;
    }

    public static /* synthetic */ j g(b object, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.f(string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileEntrance");
        throw object;
    }

    public static /* synthetic */ j h(b object, String string2, String string3, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.b(string2, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileInfo");
        throw object;
    }

    public static /* synthetic */ j i(b object, String string2, int n8, int n9, int n10, String string3, int n11, Object object2) {
        if (object2 == null) {
            int n12 = n11 & 8;
            if (n12 != 0) {
                n10 = 1;
            }
            int n13 = n10;
            n10 = n11 & 0x10;
            if (n10 != 0) {
                a$a a$a = a.a;
                string3 = a$a.a();
            }
            return object.g(string2, n8, n9, n13, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeeList");
        throw object;
    }

    public static /* synthetic */ Object j(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                string2 = null;
            }
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.k(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUGCMineInfo");
        throw object;
    }

    public static /* synthetic */ Object k(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                string2 = null;
            }
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.j(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserProfileV3");
        throw object;
    }
}

