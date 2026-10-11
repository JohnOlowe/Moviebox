package com.transsion.ad.strategy;

import com.transsion.ad.R$anim;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: source */
public final class AdOverridePendingTransitionManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdOverridePendingTransitionManager f51569a = new AdOverridePendingTransitionManager();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/transsion/ad/strategy/AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;", "", "<init>", "(Ljava/lang/String;I)V", "OVERRIDE_PENDING_TRANSITION_1", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum AdOverridePendingTransitionEnum {
        OVERRIDE_PENDING_TRANSITION_1;

        static {
            AdOverridePendingTransitionEnum[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<AdOverridePendingTransitionEnum> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f51570a;

        static {
            int[] iArr = new int[AdOverridePendingTransitionEnum.values().length];
            try {
                iArr[AdOverridePendingTransitionEnum.OVERRIDE_PENDING_TRANSITION_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f51570a = iArr;
        }
    }

    private AdOverridePendingTransitionManager() {
    }

    public final Pair a(AdOverridePendingTransitionEnum adOverridePendingTransitionEnum) {
        int i11;
        if (adOverridePendingTransitionEnum == null) {
            i11 = -1;
        } else {
            i11 = a.f51570a[adOverridePendingTransitionEnum.ordinal()];
        }
        if (i11 == -1) {
            return null;
        }
        if (i11 == 1) {
            return new Pair(Integer.valueOf(R$anim.slide_in_from_top), Integer.valueOf(R$anim.no_anim));
        }
        throw new NoWhenBranchMatchedException();
    }
}
