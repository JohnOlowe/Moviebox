package com.transsion.postdetail.ui.activity;

import ak.x;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import aq.h;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import com.transsion.postdetail.ui.fragment.PostDetailFragment;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\tJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u001cJ\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b/\u0010,R\u0016\u00103\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u00108\u001a\u00020#8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0018\u0010<\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b;\u0010,R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bA\u0010,R\u0016\u0010D\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bC\u00102R\u001b\u0010J\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0016\u0010Q\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010,¨\u0006T"}, d2 = {"Lcom/transsion/postdetail/ui/activity/PostDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lso/d;", "<init>", "()V", "", "M0", "", "L0", "()Z", "N0", "", "mediaType", "Landroidx/fragment/app/Fragment;", "Q0", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "O0", "P0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onResume", "onStop", "H0", "()Lso/d;", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "isTranslucent", "isChangeStatusBar", "", "statusColor", "()I", "isStatusDark", "r0", "retryLoadData", "getPageName", "d0", "i", "Ljava/lang/String;", "j", "postId", "k", "itemType", "l", "Z", "fromComment", "m", "ops", "n", "I", "tabId", "o", "videoLoadMore", "p", "pageFrom", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "q", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "itemObject", "r", "commentId", "s", "needBackToRoom", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "t", "Lkotlin/Lazy;", "I0", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "viewModel", "u", "Landroidx/fragment/app/Fragment;", "mFragment", "v", "target", "w", "emptyDesc", "x", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostDetailActivity extends BaseNewActivity<d> {

    /* renamed from: x  reason: collision with root package name */
    public static final a f58221x = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public String f58222i;

    /* renamed from: j  reason: collision with root package name */
    public String f58223j;

    /* renamed from: k  reason: collision with root package name */
    public String f58224k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f58225l;

    /* renamed from: m  reason: collision with root package name */
    public String f58226m;

    /* renamed from: n  reason: collision with root package name */
    public int f58227n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f58228o = true;

    /* renamed from: p  reason: collision with root package name */
    public String f58229p;

    /* renamed from: q  reason: collision with root package name */
    public PostSubjectItem f58230q;

    /* renamed from: r  reason: collision with root package name */
    public String f58231r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f58232s;

    /* renamed from: t  reason: collision with root package name */
    private final Lazy f58233t = new ViewModelLazy(Reflection.b(PostDetailViewModel.class), new PostDetailActivity$special$$inlined$viewModels$default$2(this), new PostDetailActivity$special$$inlined$viewModels$default$1(this), new PostDetailActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* renamed from: u  reason: collision with root package name */
    private Fragment f58234u;

    /* renamed from: v  reason: collision with root package name */
    private Fragment f58235v;

    /* renamed from: w  reason: collision with root package name */
    private String f58236w = "";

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
        private final /* synthetic */ Function1 f58237a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58237a = function1;
        }

        public final Function a() {
            return this.f58237a;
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
            this.f58237a.invoke(obj);
        }
    }

    private final PostDetailViewModel I0() {
        return (PostDetailViewModel) this.f58233t.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit J0(PostDetailActivity postDetailActivity, PostSubjectItem postSubjectItem) {
        String str;
        if (postSubjectItem == null) {
            postDetailActivity.y0();
        } else {
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            postDetailActivity.f58222i = str;
            if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                ImmVideoHelper.f57729h.a().s(postSubjectItem);
            }
            postDetailActivity.f58230q = postSubjectItem;
            postDetailActivity.w0();
            postDetailActivity.N0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K0(PostDetailActivity postDetailActivity, String str) {
        if (Intrinsics.c(str, "404")) {
            String string = postDetailActivity.getString(R$string.post_delete_tips);
            Intrinsics.g(string, "getString(...)");
            postDetailActivity.f58236w = string;
        }
        return Unit.f74408a;
    }

    private final boolean L0() {
        if (Intrinsics.c(MediaType.VIDEO.getValue(), this.f58222i) || Intrinsics.c(MediaType.AUDIO.getValue(), this.f58222i) || x.f50116a.a()) {
            return true;
        }
        return false;
    }

    private final void M0() {
        String str;
        z0();
        if (!m.f34545a.e()) {
            B0();
        } else if (this.f58223j == null || !((str = this.f58222i) == null || str.length() == 0)) {
            N0();
        } else {
            PostDetailViewModel I0 = I0();
            String str2 = this.f58223j;
            if (str2 == null) {
                str2 = "";
            }
            I0.x(str2);
        }
    }

    private final void N0() {
        P0();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        Fragment Q0 = Q0(this.f58222i);
        if (Q0 != null) {
            p11.s(R$id.container, Q0);
        } else {
            Q0 = null;
        }
        this.f58235v = Q0;
        p11.j();
    }

    private final void O0() {
        if (TextUtils.equals(MediaType.VIDEO.getValue(), this.f58222i)) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.e();
            }
        }
    }

    private final void P0() {
        if (TextUtils.equals(MediaType.VIDEO.getValue(), this.f58222i)) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.c();
            }
        }
    }

    private final Fragment Q0(String str) {
        Fragment fragment;
        if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
            x0();
            PostSubjectItem postSubjectItem = this.f58230q;
            if (postSubjectItem != null) {
                ImmVideoHelper.f57729h.a().s(postSubjectItem);
            }
            fragment = VideoFragment.a.b(VideoFragment.Companion, this.f58223j, this.f58224k, Integer.valueOf(this.f58227n), this.f58228o, this.f58225l, this.f58226m, false, this.f58231r, this.f58229p, this.f58232s, (ArrayList) null, false, false, 7232, (Object) null);
        } else {
            setRequestedOrientation(1);
            fragment = PostDetailFragment.Companion.a(this.f58223j, this.f58225l, this.f58226m, this.f58230q, this.f58231r, this.f58229p);
        }
        this.f58234u = fragment;
        return fragment;
    }

    /* renamed from: H0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String d0() {
        return this.f58236w;
    }

    public String getPageName() {
        return "postdetail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return L0();
    }

    public boolean isStatusDark() {
        if (L0()) {
            return false;
        }
        return super.isStatusDark();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        if (this.f58232s) {
            h.i(h.f50200a, (String) null, (String) null, (String) null, false, 15, (Object) null);
            finish();
            return;
        }
        Fragment fragment = this.f58234u;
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
    }

    public void onResume() {
        super.onResume();
        P0();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        O0();
    }

    public void p0() {
        I0().A().j(this, new b(new b(this)));
        I0().y().j(this, new b(new c(this)));
    }

    public boolean r0() {
        if (Intrinsics.c(MediaType.VIDEO.getValue(), this.f58222i)) {
            return false;
        }
        return super.r0();
    }

    public void retryLoadData() {
        if (this.f58235v == null) {
            M0();
        }
    }

    public void s0() {
        M0();
    }

    public int statusColor() {
        if (L0()) {
            return R$color.gray_0_1;
        }
        return super.statusColor();
    }

    public void n0() {
    }

    public void o0() {
    }
}
