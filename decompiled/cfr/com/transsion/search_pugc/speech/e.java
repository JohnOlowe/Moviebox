/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.content.Context;
import android.content.res.Resources;
import com.blankj.utilcode.util.Utils;
import com.transsion.search.R$string;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public final String a(int n8) {
        Object object;
        int n9 = 1;
        if (n8 != n9 && n8 != (n9 = 2)) {
            n9 = 6;
            if (n8 != n9 && n8 != (n9 = 7)) {
                n9 = 16;
                if (n8 != n9) {
                    object = ((Context)Utils.a()).getResources();
                    n9 = R$string.search_sr_wrong_try_again;
                    object = ((Resources)object).getString(n9);
                    Intrinsics.e(object);
                } else {
                    object = ((Context)Utils.a()).getResources();
                    n9 = R$string.search_sr_cancelled;
                    object = ((Resources)object).getString(n9);
                    Intrinsics.e(object);
                }
            } else {
                object = ((Context)Utils.a()).getResources();
                n9 = R$string.search_sr_try_speaking_again;
                object = ((Resources)object).getString(n9);
                Intrinsics.e(object);
            }
        } else {
            object = ((Context)Utils.a()).getResources();
            n9 = R$string.search_sr_try_again;
            object = ((Resources)object).getString(n9);
            Intrinsics.e(object);
        }
        return object;
    }
}

