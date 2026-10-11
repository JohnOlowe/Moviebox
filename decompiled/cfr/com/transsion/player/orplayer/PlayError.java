/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.transsion.player.orplayer.PlayError$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PlayError {
    public static final PlayError$a Companion;
    public static final int ERROR_LOADING_TIMEOUT = 537067524;
    private final Integer errorCode;
    private String errorMessage;
    private Throwable exoCause;

    static {
        PlayError$a playError$a;
        Companion = playError$a = new PlayError$a(null);
    }

    public PlayError() {
        this(null, null, 3, null);
    }

    public PlayError(Integer n8, String string2) {
        this.errorCode = n8;
        this.errorMessage = string2;
    }

    public /* synthetic */ PlayError(Integer n8, String string2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = null;
        }
        if ((n9 &= 2) != 0) {
            string2 = null;
        }
        this(n8, string2);
    }

    public static /* synthetic */ PlayError copy$default(PlayError playError, Integer n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = playError.errorCode;
        }
        if ((n9 &= 2) != 0) {
            string2 = playError.errorMessage;
        }
        return playError.copy(n8, string2);
    }

    public final Integer component1() {
        return this.errorCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final PlayError copy(Integer n8, String string2) {
        PlayError playError = new PlayError(n8, string2);
        return playError;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayError;
        if (!bl2) {
            return false;
        }
        object = (PlayError)object;
        Object object2 = this.errorCode;
        Integer n8 = ((PlayError)object).errorCode;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.errorMessage;
        object = ((PlayError)object).errorMessage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Throwable getExoCause() {
        return this.exoCause;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.errorCode;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        String string2 = this.errorMessage;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n8 + n10;
    }

    public final void setErrorMessage(String string2) {
        this.errorMessage = string2;
    }

    public final void setExoCause(Throwable throwable) {
        this.exoCause = throwable;
    }

    public String toString() {
        Integer n8 = this.errorCode;
        String string2 = this.errorMessage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayError(errorCode=");
        stringBuilder.append(n8);
        stringBuilder.append(", errorMessage=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

