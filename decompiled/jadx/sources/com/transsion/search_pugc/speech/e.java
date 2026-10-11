package com.transsion.search_pugc.speech;

import com.blankj.utilcode.util.Utils;
import com.transsion.search.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f64731a = new e();

    private e() {
    }

    public final String a(int i11) {
        if (i11 == 1 || i11 == 2) {
            String string = Utils.a().getResources().getString(R$string.search_sr_try_again);
            Intrinsics.e(string);
            return string;
        } else if (i11 == 6 || i11 == 7) {
            String string2 = Utils.a().getResources().getString(R$string.search_sr_try_speaking_again);
            Intrinsics.e(string2);
            return string2;
        } else if (i11 != 16) {
            String string3 = Utils.a().getResources().getString(R$string.search_sr_wrong_try_again);
            Intrinsics.e(string3);
            return string3;
        } else {
            String string4 = Utils.a().getResources().getString(R$string.search_sr_cancelled);
            Intrinsics.e(string4);
            return string4;
        }
    }
}
