package com.transsion.home.p000enum;

import ak.g;
import ak.o;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b!\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/transsion/home/enum/HomeTabId;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "Trending", "Movie", "Education", "Music", "TVShow", "Apps", "ShortTV", "Animation", "Midnight", "AD", "Game", "MusicOperate", "ShortTVDiscover", "TVChannel", "UGC_Trending", "UGC_Movie", "UGC_Education", "UGC_Music", "UGC_TVShow", "UGC_ShortTV", "UGC_TVChannel", "UGC_Kids_Education", "UGC_Kids_Movie", "UGC_Kids_Animation", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: com.transsion.home.enum.HomeTabId  reason: invalid package */
/* compiled from: source */
public enum HomeTabId {
    Trending(1),
    Movie(2),
    Education(3),
    Music(4),
    TVShow(5),
    Apps(6),
    ShortTV(7),
    Animation(8),
    Midnight(9),
    AD(10),
    Game(11),
    MusicOperate(12),
    ShortTVDiscover(13),
    TVChannel(42),
    UGC_Trending(1000),
    UGC_Movie(1001),
    UGC_Education(1002),
    UGC_Music(1003),
    UGC_TVShow(1004),
    UGC_ShortTV(1005),
    UGC_TVChannel(1033),
    UGC_Kids_Education(1012),
    UGC_Kids_Movie(1023),
    UGC_Kids_Animation(1024);
    
    public static final a Companion = null;
    /* access modifiers changed from: private */
    public static Set<Integer> educationList;
    private final int value;

    /* renamed from: com.transsion.home.enum.HomeTabId$a */
    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int c() {
            if (!g.f50097a.b()) {
                return HomeTabId.Education.getValue();
            }
            if (o.f50104a.i()) {
                return HomeTabId.UGC_Kids_Education.getValue();
            }
            return HomeTabId.UGC_Education.getValue();
        }

        public final void a(Integer num) {
            if (num != null) {
                HomeTabId.educationList.add(Integer.valueOf(num.intValue()));
            }
        }

        public final int b() {
            if (o.f50104a.i()) {
                return HomeTabId.UGC_Kids_Animation.getValue();
            }
            return HomeTabId.Animation.getValue();
        }

        public final int d() {
            if (!g.f50097a.b()) {
                return HomeTabId.Movie.getValue();
            }
            if (o.f50104a.i()) {
                return HomeTabId.UGC_Kids_Movie.getValue();
            }
            return HomeTabId.UGC_Movie.getValue();
        }

        public final int e() {
            if (g.f50097a.b()) {
                return HomeTabId.UGC_Music.getValue();
            }
            return HomeTabId.MusicOperate.getValue();
        }

        public final int f() {
            if (g.f50097a.b()) {
                return HomeTabId.UGC_TVShow.getValue();
            }
            return HomeTabId.TVShow.getValue();
        }

        public final int g() {
            if (g.f50097a.b()) {
                return HomeTabId.UGC_Trending.getValue();
            }
            return HomeTabId.Trending.getValue();
        }

        public final boolean h(Integer num, boolean z10) {
            if (z10) {
                int value = HomeTabId.Education.getValue();
                if ((num != null && num.intValue() == value) || CollectionsKt.b0(HomeTabId.educationList, num)) {
                    return true;
                }
                return false;
            }
            int c11 = c();
            if ((num != null && num.intValue() == c11) || CollectionsKt.b0(HomeTabId.educationList, num)) {
                return true;
            }
            return false;
        }

        private a() {
        }
    }

    static {
        HomeTabId[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
        Companion = new a((DefaultConstructorMarker) null);
        educationList = new LinkedHashSet();
    }

    private HomeTabId(int i11) {
        this.value = i11;
    }

    public static EnumEntries<HomeTabId> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
