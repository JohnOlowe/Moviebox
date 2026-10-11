/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.SportType;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SportType$a {
    private SportType$a() {
    }

    public /* synthetic */ SportType$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SportType a(String string2) {
        boolean bl;
        Object object;
        SportType sportType = null;
        if (string2 != null) {
            object = Locale.ROOT;
            string2 = string2.toLowerCase((Locale)object);
            object = "toLowerCase(...)";
            Intrinsics.g(string2, (String)object);
        } else {
            bl = false;
            string2 = null;
        }
        if (string2 != null) {
            int n8;
            int n9 = string2.hashCode();
            if (n9 != (n8 = 394668909)) {
                n8 = 727149765;
                if (n9 != n8) {
                    n8 = 1032299505;
                    if (n9 == n8 && (bl = string2.equals(object = "cricket"))) {
                        sportType = SportType.CRICKET;
                    }
                } else {
                    object = "basketball";
                    bl = string2.equals(object);
                    if (bl) {
                        sportType = SportType.BASKETBALL;
                    }
                }
            } else {
                object = "football";
                bl = string2.equals(object);
                if (bl) {
                    sportType = SportType.FOOTBALL;
                }
            }
        }
        return sportType;
    }
}

