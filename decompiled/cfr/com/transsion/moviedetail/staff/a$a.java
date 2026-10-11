/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.transsion.moviedetail.staff.a;
import io.reactivex.rxjava3.core.j;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ j a(a object, String string2, String string3, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = vg.a.a.a();
            }
            return object.d(string2, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovieStaffInfo");
        throw object;
    }

    public static /* synthetic */ j b(a object, String string2, String string3, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = vg.a.a.a();
            }
            return object.c(string2, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovieStaffRelated");
        throw object;
    }

    public static /* synthetic */ j c(a object, String string2, int n8, int n9, int n10, String string3, int n11, Object object2) {
        if (object2 == null) {
            int n12 = n11 & 8;
            if (n12 != 0) {
                n10 = 1;
            }
            int n13 = n10;
            n10 = n11 & 0x10;
            if (n10 != 0) {
                vg.a$a a$a = vg.a.a;
                string3 = a$a.a();
            }
            return object.a(string2, n8, n9, n13, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovieStaffSubjectList");
        throw object;
    }

    public static /* synthetic */ j d(a object, RequestBody requestBody, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.b(requestBody, string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMovieStaffWantToSee");
        throw object;
    }
}

