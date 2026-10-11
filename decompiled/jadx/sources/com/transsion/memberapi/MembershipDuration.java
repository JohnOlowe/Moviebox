package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/transsion/memberapi/MembershipDuration;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "DAY", "WEEK", "MONTH", "QUARTER", "HALF_YEAR", "YEAR", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum MembershipDuration {
    DAY(1),
    WEEK(2),
    MONTH(3),
    QUARTER(4),
    HALF_YEAR(5),
    YEAR(6);
    
    public static final a Companion = null;
    private final int value;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        MembershipDuration[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
        Companion = new a((DefaultConstructorMarker) null);
    }

    private MembershipDuration(int i11) {
        this.value = i11;
    }

    public static EnumEntries<MembershipDuration> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
