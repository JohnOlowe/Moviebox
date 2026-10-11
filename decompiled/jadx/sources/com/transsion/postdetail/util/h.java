package com.transsion.postdetail.util;

import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f59055a = new h();

    private h() {
    }

    public final boolean a(Subject subject) {
        boolean z10;
        boolean z11;
        if (subject != null) {
            z10 = subject.isMovieType();
        } else {
            z10 = false;
        }
        if (!z10) {
            if (subject != null) {
                z11 = subject.isTvType();
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
            return false;
        }
        return true;
    }
}
