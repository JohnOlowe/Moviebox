package com.transsion.member;

import com.transsion.memberapi.MemberRemindData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a1 {

    /* renamed from: a  reason: collision with root package name */
    public static final a1 f55327a = new a1();

    private a1() {
    }

    public final boolean a(MemberRemindData memberRemindData, int i11) {
        String type;
        String remindUnit;
        String remindUnit2;
        if (memberRemindData == null || (type = memberRemindData.getType()) == null || type.length() == 0 || memberRemindData.getRemindValue() == null || (remindUnit = memberRemindData.getRemindUnit()) == null || remindUnit.length() == 0 || Intrinsics.c(memberRemindData.getType(), "REMIND_TYPE_UNSPECIFIED") || Intrinsics.c(memberRemindData.getRemindUnit(), "REMIND_UNIT_UNSPECIFIED") || (remindUnit2 = memberRemindData.getRemindUnit()) == null) {
            return false;
        }
        switch (remindUnit2.hashCode()) {
            case -2084621051:
                if (!remindUnit2.equals("REMIND_UNIT_HOUR")) {
                    return false;
                }
                int i12 = i11 * 24;
                Integer remindValue = memberRemindData.getRemindValue();
                Intrinsics.e(remindValue);
                if (i12 <= remindValue.intValue()) {
                    return true;
                }
                return false;
            case -1728668427:
                if (!remindUnit2.equals("REMIND_UNIT_MINUTE")) {
                    return false;
                }
                int i13 = i11 * 1440;
                Integer remindValue2 = memberRemindData.getRemindValue();
                Intrinsics.e(remindValue2);
                if (i13 <= remindValue2.intValue()) {
                    return true;
                }
                return false;
            case -194132129:
                if (!remindUnit2.equals("REMIND_UNIT_MONTH")) {
                    return false;
                }
                Integer remindValue3 = memberRemindData.getRemindValue();
                Intrinsics.e(remindValue3);
                if (i11 <= remindValue3.intValue() * 30) {
                    return true;
                }
                return false;
            case -67250117:
                if (!remindUnit2.equals("REMIND_UNIT_DAY")) {
                    return false;
                }
                Integer remindValue4 = memberRemindData.getRemindValue();
                Intrinsics.e(remindValue4);
                if (i11 <= remindValue4.intValue()) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
