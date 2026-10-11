/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.hepler.subtitle.b;
import kotlin.jvm.internal.Intrinsics;

public final class b$a {
    static final /* synthetic */ b$a a;

    static {
        b$a b$a;
        a = b$a = new b$a();
    }

    private b$a() {
    }

    public final b a(FragmentActivity fragmentActivity, String string2, ViewGroup viewGroup, SimpleSubtitleView simpleSubtitleView, a a9, UGCImmVideo uGCImmVideo, UGCVideoPlayStream uGCVideoPlayStream) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(viewGroup, "subtitleLayout");
        Intrinsics.h(simpleSubtitleView, "subtitleView");
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = new UGCImmVideoSubtitleControlImp(fragmentActivity, string2, viewGroup, simpleSubtitleView, a9, uGCImmVideo, uGCVideoPlayStream);
        return uGCImmVideoSubtitleControlImp;
    }
}

