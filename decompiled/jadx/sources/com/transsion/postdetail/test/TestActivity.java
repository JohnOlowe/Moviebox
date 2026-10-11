package com.transsion.postdetail.test;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import ig.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import mo.c;
import mo.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/transsion/postdetail/test/TestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "V", "initPlayer", "W", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "TAG", "b", "json", "Landroidx/recyclerview/widget/RecyclerView;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/transsion/postdetail/test/a;", "d", "Lcom/transsion/postdetail/test/a;", "mAdapter", "e", "videoUrl", "Lcom/transsion/player/orplayer/g;", "f", "Lcom/transsion/player/orplayer/g;", "mPlayer", "Lqn/a;", "g", "Lqn/a;", "mItemChange", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestActivity extends AppCompatActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f58194a = TestActivity.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final String f58195b = "";

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView f58196c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public a f58197d;

    /* renamed from: e  reason: collision with root package name */
    private final String f58198e = "https://test-acdn.aoneroom.com/media/video/2022/08/11/5970c1ffed2920c3b2d80da029fe3944-sd.mp4";

    /* renamed from: f  reason: collision with root package name */
    private g f58199f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public qn.a f58200g;

    /* compiled from: source */
    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TestActivity f58201a;

        a(TestActivity testActivity) {
            this.f58201a = testActivity;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
            f.a.c(this, eVar);
        }

        public void onBufferedPosition(long j11, e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(e eVar) {
            f.a.e(this, eVar);
            qn.a T = this.f58201a.f58200g;
            if (T != null) {
                T.q();
            }
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            f.a.h(this, z10);
        }

        public void onLoadingBegin(e eVar) {
            f.a.i(this, eVar);
        }

        public void onLoadingEnd(e eVar) {
            f.a.k(this, eVar);
        }

        public void onLoadingProgress(int i11, float f11, e eVar) {
            f.a.m(this, i11, f11, eVar);
            a.C0299a aVar = lg.a.f27369a;
            String U = this.f58201a.f58194a;
            Intrinsics.g(U, "access$getTAG$p(...)");
            a.C0299a.f(aVar, U, "percent=" + i11, false, 4, (Object) null);
        }

        public void onLoopingStart() {
            f.a.o(this);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, e eVar) {
            Intrinsics.h(playError, "errorInfo");
            f.a.q(this, playError, eVar);
        }

        public void onPlayerRelease(e eVar) {
            f.a.t(this, eVar);
        }

        public void onPlayerReset() {
            f.a.v(this);
        }

        public void onPrepare(e eVar) {
            f.a.w(this, eVar);
        }

        public void onProgress(long j11, e eVar) {
            f.a.y(this, j11, eVar);
            a.C0299a aVar = lg.a.f27369a;
            String U = this.f58201a.f58194a;
            Intrinsics.g(U, "access$getTAG$p(...)");
            a.C0299a.f(aVar, U, "process=" + j11, false, 4, (Object) null);
        }

        public void onRenderFirstFrame() {
            a.C0299a aVar = lg.a.f27369a;
            String U = this.f58201a.f58194a;
            Intrinsics.g(U, "access$getTAG$p(...)");
            a.C0299a.f(aVar, U, "onRenderFirstFrame", false, 4, (Object) null);
            qn.a T = this.f58201a.f58200g;
            if (T != null) {
                T.p();
            }
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            f.a.C(this, i11);
        }

        public void onTracksChange(c cVar) {
            f.a.D(this, cVar);
        }

        public void onTracksVideoBitrateChange(int i11) {
            f.a.E(this, i11);
        }

        public void onVideoPause(e eVar) {
            f.a.F(this, eVar);
        }

        public void onVideoSizeChanged(int i11, int i12) {
            f.a.H(this, i11, i12);
        }

        public void onVideoStart(e eVar) {
            f.a.I(this, eVar);
            a.C0299a aVar = lg.a.f27369a;
            String U = this.f58201a.f58194a;
            Intrinsics.g(U, "access$getTAG$p(...)");
            a.C0299a.f(aVar, U, "onVideoStart", false, 4, (Object) null);
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f58202a;

        /* renamed from: b  reason: collision with root package name */
        private int f58203b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TestActivity f58204c;

        b(TestActivity testActivity) {
            this.f58204c = testActivity;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            int i13;
            boolean z10;
            a R;
            List<Object> data;
            PostSubjectItem postSubjectItem;
            List<Object> data2;
            Intrinsics.h(recyclerView, "recyclerView");
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                this.f58202a = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                this.f58203b = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                qn.a T = this.f58204c.f58200g;
                int i14 = 0;
                if (T != null) {
                    i13 = T.b();
                } else {
                    i13 = 0;
                }
                if (i13 < findFirstVisibleItemPosition || i13 > findLastVisibleItemPosition) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (linearLayoutManager.getChildCount() > 0 && (R = this.f58204c.f58197d) != null && (data = R.getData()) != null && (!data.isEmpty()) && z10) {
                    if (i12 < 0) {
                        i14 = linearLayoutManager.getChildCount() - 1;
                    }
                    View childAt = linearLayoutManager.getChildAt(i14);
                    if (childAt != null) {
                        int position = linearLayoutManager.getPosition(childAt);
                        a R2 = this.f58204c.f58197d;
                        if (R2 == null || (data2 = R2.getData()) == null) {
                            postSubjectItem = null;
                        } else {
                            postSubjectItem = (PostSubjectItem) data2.get(position);
                        }
                        qn.a T2 = this.f58204c.f58200g;
                        if (T2 != null) {
                            T2.s(postSubjectItem, childAt, position);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            throw new RuntimeException("Unsupported layoutManager.");
        }
    }

    private final void V() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 21; i11++) {
            ArrayList arrayList2 = new ArrayList();
            GifBean gifBean = r4;
            GifBean gifBean2 = new GifBean("https://test-acdn.aoneroom.com/image/2022/08/16/61e43091d911c7e773efd9189332fadb.webp", "https://test-acdn.aoneroom.com/media/video/2022/08/11/5970c1ffed2920c3b2d80da029fe3944-sd.mp4");
            Image image = new Image(200, 2000, "https://cdn.shalltry.com/tcmservice/tcmservice/111630622592760357.jpg", 200, (String) null, (String) null, gifBean, (String) null, (String) null, 0.0f, 0.0f, 0, 0, 0, 16256, (DefaultConstructorMarker) null);
            int i12 = i11 % 9;
            if (i12 >= 0) {
                int i13 = 0;
                while (true) {
                    arrayList2.add(image);
                    if (i13 == i12) {
                        break;
                    }
                    i13++;
                }
            }
            Media media = r6;
            Media media2 = new Media((List<Audio>) null, (Cover) null, (FirstFrame) null, arrayList2, MediaType.IMAGE.getValue(), (List<Video>) null, (Video) null);
            arrayList.add(new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, media, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -524288, 1, (DefaultConstructorMarker) null));
        }
        this.f58197d = new a(arrayList);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.addItemDecoration(new i(200, 0, 2, (DefaultConstructorMarker) null));
            recyclerView.setAdapter(this.f58197d);
        } else {
            recyclerView = null;
        }
        this.f58196c = recyclerView;
    }

    private final void W() {
        RecyclerView recyclerView = this.f58196c;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    private final void initPlayer() {
        ORPlayerView oRPlayerView = new ORPlayerView(this, RenderType.TEXTURE_VIEW);
        g a11 = new g.a(this).a();
        a11.setTextureView(oRPlayerView.getTextureView());
        a11.setScaleMode(ScaleMode.SCALE_ASPECT_FILL);
        this.f58200g = new qn.a(a11, oRPlayerView);
        a11.setPlayerListener(new a(this));
        this.f58199f = a11;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_test);
        V();
        initPlayer();
        W();
    }
}
