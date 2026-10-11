package com.transsion.usercenter;

import android.text.InputFilter;
import android.text.Spanned;
import com.cloud.tmc.integration.event.EventConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class t implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private final int f69594a;

    /* renamed from: b  reason: collision with root package name */
    private a f69595b;

    /* compiled from: source */
    public interface a {
        void a();
    }

    public t(int i11) {
        this.f69594a = i11;
    }

    public final void a(a aVar) {
        this.f69595b = aVar;
    }

    public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        Intrinsics.h(charSequence, EventConstants.KEY_SOURCE);
        Intrinsics.h(spanned, "dest");
        int length = this.f69594a - (spanned.length() - (i14 - i13));
        if (length <= 0) {
            a aVar = this.f69595b;
            if (aVar == null) {
                return "";
            }
            aVar.a();
            return "";
        } else if (length >= i12 - i11) {
            return null;
        } else {
            int i15 = length + i11;
            if (!Character.isHighSurrogate(charSequence.charAt(i15 - 1)) || i15 - 1 != i11) {
                return charSequence.subSequence(i11, i15);
            }
            return "";
        }
    }
}
