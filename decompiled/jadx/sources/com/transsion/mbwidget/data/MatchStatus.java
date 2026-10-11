package com.transsion.mbwidget.data;

import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/transsion/mbwidget/data/MatchStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NOT_START", "ING", "ENDED", "UNKNOWN", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum MatchStatus {
    NOT_START,
    ING,
    ENDED,
    UNKNOWN;
    
    public static final a Companion = null;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MatchStatus a(String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -460443627) {
                    if (hashCode != 361535485) {
                        if (hashCode == 884395540 && str.equals(SportLiveAdapter.N)) {
                            return MatchStatus.NOT_START;
                        }
                    } else if (str.equals(SportLiveAdapter.O)) {
                        return MatchStatus.ING;
                    }
                } else if (str.equals(SportLiveAdapter.P)) {
                    return MatchStatus.ENDED;
                }
            }
            return MatchStatus.UNKNOWN;
        }

        private a() {
        }
    }

    static {
        MatchStatus[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
        Companion = new a((DefaultConstructorMarker) null);
    }

    public static EnumEntries<MatchStatus> getEntries() {
        return $ENTRIES;
    }
}
