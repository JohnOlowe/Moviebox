package com.transsion.mbwidget.data;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/transsion/mbwidget/data/SportType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "FOOTBALL", "CRICKET", "BASKETBALL", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum SportType {
    FOOTBALL,
    CRICKET,
    BASKETBALL;
    
    public static final a Companion = null;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SportType a(String str) {
            String str2;
            if (str != null) {
                str2 = str.toLowerCase(Locale.ROOT);
                Intrinsics.g(str2, "toLowerCase(...)");
            } else {
                str2 = null;
            }
            if (str2 == null) {
                return null;
            }
            int hashCode = str2.hashCode();
            if (hashCode != 394668909) {
                if (hashCode != 727149765) {
                    if (hashCode == 1032299505 && str2.equals("cricket")) {
                        return SportType.CRICKET;
                    }
                    return null;
                } else if (!str2.equals("basketball")) {
                    return null;
                } else {
                    return SportType.BASKETBALL;
                }
            } else if (str2.equals("football")) {
                return SportType.FOOTBALL;
            } else {
                return null;
            }
        }

        private a() {
        }
    }

    static {
        SportType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
        Companion = new a((DefaultConstructorMarker) null);
    }

    public static EnumEntries<SportType> getEntries() {
        return $ENTRIES;
    }
}
