package com.transsion.player.longvideo.intercept;

import com.therouter.TheRouter;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.member.q;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f57028a = new h0();

    private h0() {
    }

    public final int a(Subject subject) {
        VipInfo vipInfo;
        Integer freeEpisodeCount;
        if (subject == null || (vipInfo = subject.getVipInfo()) == null || (freeEpisodeCount = vipInfo.getFreeEpisodeCount()) == null) {
            return 0;
        }
        return freeEpisodeCount.intValue();
    }

    public final int b(Subject subject) {
        VipInfo vipInfo;
        Integer requireMemberType;
        Integer previewSeconds;
        if (subject == null || (vipInfo = subject.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                return iPremiumApi.w();
            }
            return 300000;
        }
        VipInfo vipInfo2 = subject.getVipInfo();
        if (vipInfo2 == null || (previewSeconds = vipInfo2.getPreviewSeconds()) == null) {
            return 300000;
        }
        return previewSeconds.intValue();
    }

    public final boolean c(Subject subject, int i11) {
        int i12;
        VipInfo vipInfo;
        Integer freeEpisodeCount;
        if (subject == null || (vipInfo = subject.getVipInfo()) == null || (freeEpisodeCount = vipInfo.getFreeEpisodeCount()) == null) {
            i12 = 0;
        } else {
            i12 = freeEpisodeCount.intValue();
        }
        if (i12 > i11) {
            return true;
        }
        return false;
    }

    public final boolean d(Subject subject) {
        boolean z10;
        boolean z11;
        if (subject != null) {
            z10 = subject.isMovieType();
        } else {
            z10 = false;
        }
        if (!z10) {
            if (subject != null) {
                z11 = subject.isTvType();
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean e(Subject subject, String str) {
        int i11;
        int i12;
        VipInfo vipInfo;
        Integer requireMemberType;
        List S0;
        Integer num;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            i11 = iPremiumApi.t();
        } else {
            i11 = 720;
        }
        if (!(str == null || (S0 = StringsKt.S0(str, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
            Iterator it = S0.iterator();
            if (!it.hasNext()) {
                num = null;
            } else {
                Integer valueOf = Integer.valueOf(q.f57122a.e(StringsKt.n1((String) it.next()).toString()));
                while (it.hasNext()) {
                    Integer valueOf2 = Integer.valueOf(q.f57122a.e(StringsKt.n1((String) it.next()).toString()));
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
                num = valueOf;
            }
            if (num != null) {
                i12 = num.intValue();
                if ((subject == null || (vipInfo = subject.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) && i12 < i11) {
                    return false;
                }
                return true;
            }
        }
        i12 = 0;
        if (subject == null || (vipInfo = subject.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean f(Subject subject) {
        VipInfo vipInfo;
        Integer requireMemberType;
        if (subject == null || (vipInfo = subject.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
            return false;
        }
        return true;
    }
}
