/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.memberapi.MemberRemindData;
import kotlin.jvm.internal.Intrinsics;

public final class a1 {
    public static final a1 a;

    static {
        a1 a12;
        a = a12 = new a1();
    }

    private a1() {
    }

    public final boolean a(MemberRemindData serializable, int n8) {
        String string2;
        int n9;
        Object object;
        boolean bl = false;
        if (serializable != null && (object = ((MemberRemindData)serializable).getType()) != null && (n9 = object.length()) != 0 && (object = ((MemberRemindData)serializable).getRemindValue()) != null && (object = ((MemberRemindData)serializable).getRemindUnit()) != null && (n9 = object.length()) != 0 && (n9 = (int)(Intrinsics.c(object = ((MemberRemindData)serializable).getType(), string2 = "REMIND_TYPE_UNSPECIFIED") ? 1 : 0)) == 0 && (n9 = (int)(Intrinsics.c(object = ((MemberRemindData)serializable).getRemindUnit(), string2 = "REMIND_UNIT_UNSPECIFIED") ? 1 : 0)) == 0 && (object = ((MemberRemindData)serializable).getRemindUnit()) != null) {
            int n10 = ((String)object).hashCode();
            boolean bl2 = true;
            switch (n10) {
                default: {
                    break;
                }
                case -67250117: {
                    string2 = "REMIND_UNIT_DAY";
                    n9 = ((String)object).equals(string2) ? 1 : 0;
                    if (n9 == 0) break;
                    serializable = ((MemberRemindData)serializable).getRemindValue();
                    Intrinsics.e(serializable);
                    int n11 = (Integer)serializable;
                    if (n8 <= n11) {
                        bl = bl2;
                    }
                    return bl;
                }
                case -194132129: {
                    string2 = "REMIND_UNIT_MONTH";
                    n9 = ((String)object).equals(string2) ? 1 : 0;
                    if (n9 == 0) break;
                    serializable = ((MemberRemindData)serializable).getRemindValue();
                    Intrinsics.e(serializable);
                    int n12 = (Integer)serializable * 30;
                    if (n8 <= n12) {
                        bl = bl2;
                    }
                    return bl;
                }
                case -1728668427: {
                    string2 = "REMIND_UNIT_MINUTE";
                    n9 = ((String)object).equals(string2) ? 1 : 0;
                    if (n9 == 0) break;
                    serializable = ((MemberRemindData)serializable).getRemindValue();
                    Intrinsics.e(serializable);
                    int n13 = (Integer)serializable;
                    if ((n8 *= 1440) <= n13) {
                        bl = bl2;
                    }
                    return bl;
                }
                case -2084621051: {
                    string2 = "REMIND_UNIT_HOUR";
                    n9 = ((String)object).equals(string2) ? 1 : 0;
                    if (n9 == 0) break;
                    serializable = ((MemberRemindData)serializable).getRemindValue();
                    Intrinsics.e(serializable);
                    int n14 = (Integer)serializable;
                    if ((n8 *= 24) > n14) break;
                    bl = bl2;
                }
            }
        }
        return bl;
    }
}

