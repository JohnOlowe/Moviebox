package com.transsion.postdetail.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import com.transsion.postdetail.ui.fragment.PostImageTextDetailFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IFloatingApi;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import so.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010\u0015J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010+R\u0016\u00102\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b3\u0010+R\u0016\u00107\u001a\u00020$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b8\u00101R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b:\u0010+R*\u0010A\u001a\u0016\u0012\u0004\u0012\u00020=\u0018\u00010<j\n\u0012\u0004\u0012\u00020=\u0018\u0001`>8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bB\u00101R\u0016\u0010E\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bD\u00101R\u0018\u0010H\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bI\u00101R\u001b\u0010P\u001a\u00020K8BX\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010R¨\u0006X"}, d2 = {"Lcom/transsion/postdetail/ui/activity/PostDetailVideoActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lso/d;", "<init>", "()V", "", "J0", "K0", "", "mediaType", "Landroidx/fragment/app/Fragment;", "N0", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "L0", "M0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "D0", "()Z", "isMonitorNetworkState", "onBackPressed", "onResume", "onStop", "G0", "()Lso/d;", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "isTranslucent", "isStatusDark", "", "statusColor", "()I", "r0", "retryLoadData", "getPageName", "i", "Ljava/lang/String;", "j", "postId", "k", "itemType", "l", "Z", "fromComment", "m", "ops", "n", "I", "tabId", "o", "videoLoadMore", "p", "pageFrom", "Ljava/util/ArrayList;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lkotlin/collections/ArrayList;", "q", "Ljava/util/ArrayList;", "downloadedShortsList", "r", "prioritizeDownloaded", "s", "isFromDownloaded", "t", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "itemObject", "u", "isBuiltIn", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "v", "Lkotlin/Lazy;", "H0", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "viewModel", "w", "Landroidx/fragment/app/Fragment;", "mFragment", "x", "target", "y", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostDetailVideoActivity extends BaseNewActivity<d> {

    /* renamed from: y  reason: collision with root package name */
    public static final a f58238y = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public String f58239i;

    /* renamed from: j  reason: collision with root package name */
    public String f58240j;

    /* renamed from: k  reason: collision with root package name */
    public String f58241k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f58242l;

    /* renamed from: m  reason: collision with root package name */
    public String f58243m;

    /* renamed from: n  reason: collision with root package name */
    public int f58244n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f58245o = true;

    /* renamed from: p  reason: collision with root package name */
    public String f58246p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f58247q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f58248r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f58249s;

    /* renamed from: t  reason: collision with root package name */
    public PostSubjectItem f58250t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f58251u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f58252v = new ViewModelLazy(Reflection.b(PostDetailViewModel.class), new PostDetailVideoActivity$special$$inlined$viewModels$default$2(this), new PostDetailVideoActivity$special$$inlined$viewModels$default$1(this), new PostDetailVideoActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* renamed from: w  reason: collision with root package name */
    private Fragment f58253w;

    /* renamed from: x  reason: collision with root package name */
    private Fragment f58254x;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58255a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58255a = function1;
        }

        public final Function a() {
            return this.f58255a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f58255a.invoke(obj);
        }
    }

    private final PostDetailViewModel H0() {
        return (PostDetailViewModel) this.f58252v.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit I0(PostDetailVideoActivity postDetailVideoActivity, PostSubjectItem postSubjectItem) {
        String str;
        if (postSubjectItem == null) {
            postDetailVideoActivity.y0();
        } else {
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            postDetailVideoActivity.f58239i = str;
            if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                ImmVideoHelper.f57729h.a().s(postSubjectItem);
            }
            postDetailVideoActivity.f58250t = postSubjectItem;
            postDetailVideoActivity.K0();
        }
        return Unit.f74408a;
    }

    private final void J0() {
        String str;
        Media media;
        Media media2;
        z0();
        if (this.f58251u || this.f58249s || m.f34545a.e()) {
            if (this.f58249s && TextUtils.isEmpty(this.f58239i)) {
                PostSubjectItem postSubjectItem = this.f58250t;
                String str2 = null;
                if (postSubjectItem == null || (media2 = postSubjectItem.getMedia()) == null) {
                    str = null;
                } else {
                    str = media2.getMediaType();
                }
                if (TextUtils.isEmpty(str)) {
                    str2 = MediaType.VIDEO.getValue();
                } else {
                    PostSubjectItem postSubjectItem2 = this.f58250t;
                    if (!(postSubjectItem2 == null || (media = postSubjectItem2.getMedia()) == null)) {
                        str2 = media.getMediaType();
                    }
                }
                this.f58239i = str2;
            }
            if (this.f58240j == null || !TextUtils.isEmpty(this.f58239i)) {
                K0();
                return;
            }
            PostDetailViewModel H0 = H0();
            String str3 = this.f58240j;
            if (str3 == null) {
                str3 = "";
            }
            H0.x(str3);
            return;
        }
        B0();
    }

    private final void K0() {
        x0();
        M0();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        Fragment N0 = N0(this.f58239i);
        if (N0 != null) {
            p11.s(R$id.container, N0);
        } else {
            N0 = null;
        }
        this.f58254x = N0;
        p11.j();
    }

    private final void L0() {
        if (TextUtils.equals(MediaType.VIDEO.getValue(), this.f58239i)) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.e();
            }
        }
    }

    private final void M0() {
        if (TextUtils.equals(MediaType.VIDEO.getValue(), this.f58239i)) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.c();
            }
        }
    }

    private final Fragment N0(String str) {
        Fragment fragment;
        String str2 = str;
        if (Intrinsics.c(str2, MediaType.AUDIO.getValue())) {
            setRequestedOrientation(1);
            fragment = PostAudioDetailFragment.f58439q.a(this.f58240j, this.f58242l, this.f58243m, this.f58250t);
        } else if (Intrinsics.c(str2, MediaType.VIDEO.getValue())) {
            PostSubjectItem postSubjectItem = this.f58250t;
            if (postSubjectItem != null) {
                ImmVideoHelper.f57729h.a().s(postSubjectItem);
            }
            fragment = VideoFragment.a.b(VideoFragment.Companion, this.f58240j, this.f58241k, Integer.valueOf(this.f58244n), this.f58245o, this.f58242l, this.f58243m, false, (String) null, this.f58246p, false, this.f58247q, this.f58248r, this.f58249s, 704, (Object) null);
        } else {
            setRequestedOrientation(1);
            fragment = PostImageTextDetailFragment.f58480k.a(this.f58240j, this.f58242l, this.f58243m, this.f58250t, this.f58246p);
        }
        this.f58253w = fragment;
        return fragment;
    }

    public boolean D0() {
        return true;
    }

    /* renamed from: G0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "postdetail";
    }

    public String i0() {
        return "";
    }

    public boolean isMonitorNetworkState() {
        if (this.f58251u || this.f58249s) {
            return false;
        }
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        v0();
    }

    public void onBackPressed() {
        Fragment fragment = this.f58253w;
        if (fragment instanceof PostAudioDetailFragment) {
            Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.PostAudioDetailFragment");
            ((PostAudioDetailFragment) fragment).p1();
        }
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        l.f1671a.x(3, this);
        if ((this.f58251u || this.f58249s) && !m.f34545a.e()) {
            s0();
        }
    }

    public void onResume() {
        super.onResume();
        M0();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        L0();
    }

    public void p0() {
        H0().A().j(this, new b(new d(this)));
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        if (this.f58254x == null) {
            J0();
        }
    }

    public void s0() {
        J0();
    }

    public int statusColor() {
        return R$color.base_color_black;
    }

    public void n0() {
    }
}
