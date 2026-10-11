/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class e$a {
    private e$a() {
    }

    public /* synthetic */ e$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final CharSequence a(String string2, String object) {
        Throwable throwable2;
        String string3;
        block7: {
            int n8;
            Object object2;
            Object object3;
            CharSequence charSequence;
            block6: {
                block5: {
                    string3 = "";
                    charSequence = "toUpperCase(...)";
                    object3 = "mKeyWord";
                    Intrinsics.h(string2, (String)object3);
                    try {
                        object3 = Result.Companion;
                        object3 = Locale.ROOT;
                        string2 = string2.toUpperCase((Locale)object3);
                        Intrinsics.g(string2, (String)charSequence);
                        if (object == null) break block5;
                        object3 = ((String)object).toUpperCase((Locale)object3);
                        Intrinsics.g(object3, (String)charSequence);
                        if (object3 == null) break block5;
                        object2 = object3;
                        break block6;
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                }
                object2 = string3;
            }
            charSequence = StringsKt.n1(string2);
            charSequence = charSequence.toString();
            int n9 = charSequence.length();
            if (n9 == 0) {
                return object;
            }
            n9 = 2;
            object3 = null;
            if ((n9 = (int)(StringsKt.c0((CharSequence)object2, string2, false, n9, null) ? 1 : 0)) == 0) {
                return object;
            }
            int n10 = 6;
            n9 = StringsKt.o0((CharSequence)object2, string2, 0, false, n10, null);
            int n11 = string2.length() + n9;
            object3 = new SpannableStringBuilder();
            ((SpannableStringBuilder)object3).append((CharSequence)object);
            if (n11 != 0 && n9 != (n8 = -1)) {
                object2 = "#10A84D";
                int n12 = Color.parseColor((String)object2);
                object = new ForegroundColorSpan(n12);
                n12 = 33;
                ((SpannableStringBuilder)object3).setSpan(object, n9, n11, n12);
            }
            return object3;
        }
        object = Result.Companion;
        Result.constructor-impl(ResultKt.a(throwable2));
        return string3;
    }
}

