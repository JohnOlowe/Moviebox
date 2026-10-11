package com.transsion.mbtools;

import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class MD5HashProvider$SYSTEM_SALT$2 extends Lambda implements Function0<String> {
    public static final MD5HashProvider$SYSTEM_SALT$2 INSTANCE = new MD5HashProvider$SYSTEM_SALT$2();

    MD5HashProvider$SYSTEM_SALT$2() {
        super(0);
    }

    public final String invoke() {
        String str = Build.ID;
        Intrinsics.g(str, "ID");
        String substring = str.substring(0, 4);
        Intrinsics.g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String str2 = Build.MANUFACTURER;
        Intrinsics.g(str2, "MANUFACTURER");
        char u12 = StringsKt.u1(str2);
        return substring + u12;
    }
}
