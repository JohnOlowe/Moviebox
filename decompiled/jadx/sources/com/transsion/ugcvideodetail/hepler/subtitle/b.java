package com.transsion.ugcvideodetail.hepler.subtitle;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface b {

    /* renamed from: g1  reason: collision with root package name */
    public static final a f68527g1 = a.f68528a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f68528a = new a();

        private a() {
        }

        public final b a(FragmentActivity fragmentActivity, String str, ViewGroup viewGroup, SimpleSubtitleView simpleSubtitleView, a aVar, UGCImmVideo uGCImmVideo, UGCVideoPlayStream uGCVideoPlayStream) {
            Intrinsics.h(fragmentActivity, "activity");
            Intrinsics.h(str, "pageName");
            Intrinsics.h(viewGroup, "subtitleLayout");
            Intrinsics.h(simpleSubtitleView, "subtitleView");
            return new UGCImmVideoSubtitleControlImp(fragmentActivity, str, viewGroup, simpleSubtitleView, aVar, uGCImmVideo, uGCVideoPlayStream);
        }
    }

    void a(Function1 function1);

    void b(Function1 function1);

    void c(boolean z10);

    void d(long j11);

    void e();

    void f(eu.a aVar);

    void onDestroy();
}
