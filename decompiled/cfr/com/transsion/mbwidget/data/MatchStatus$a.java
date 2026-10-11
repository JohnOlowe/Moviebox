/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.MatchStatus;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MatchStatus$a {
    private MatchStatus$a() {
    }

    public /* synthetic */ MatchStatus$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final MatchStatus a(String object) {
        void var1_6;
        if (object != null) {
            int n8;
            int n9 = ((String)object).hashCode();
            if (n9 != (n8 = -460443627)) {
                n8 = 361535485;
                if (n9 != n8) {
                    String string2;
                    boolean bl;
                    n8 = 884395540;
                    if (n9 == n8 && (bl = ((String)object).equals(string2 = "MatchNotStart"))) {
                        MatchStatus matchStatus = MatchStatus.NOT_START;
                        return var1_6;
                    }
                } else {
                    String string3 = "MatchIng";
                    boolean bl = ((String)object).equals(string3);
                    if (bl) {
                        MatchStatus matchStatus = MatchStatus.ING;
                        return var1_6;
                    }
                }
            } else {
                String string4 = "MatchEnded";
                boolean bl = ((String)object).equals(string4);
                if (bl) {
                    MatchStatus matchStatus = MatchStatus.ENDED;
                    return var1_6;
                }
            }
        }
        MatchStatus matchStatus = MatchStatus.UNKNOWN;
        return var1_6;
    }
}

