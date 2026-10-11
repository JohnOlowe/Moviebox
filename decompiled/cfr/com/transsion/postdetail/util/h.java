/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.moviedetailapi.bean.Subject;

public final class h {
    public static final h a;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    public final boolean a(Subject subject) {
        boolean bl;
        block6: {
            block5: {
                boolean bl2;
                bl = false;
                boolean bl3 = subject != null ? subject.isMovieType() : false;
                if (bl3) break block5;
                if (subject != null) {
                    bl2 = subject.isTvType();
                } else {
                    bl2 = false;
                    subject = null;
                }
                if (!bl2) break block6;
            }
            bl = true;
        }
        return bl;
    }
}

