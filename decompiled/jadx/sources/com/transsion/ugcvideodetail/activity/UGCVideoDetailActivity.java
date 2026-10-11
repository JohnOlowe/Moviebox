package com.transsion.ugcvideodetail.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetail.R$id;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.videofloat.manager.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ox.e;
import qv.a;
import yr.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010$J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010$J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\u0005R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b9\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u0018\u0010>\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b=\u00106R\u0018\u0010@\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b?\u00106R\u0018\u0010B\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bA\u00106R\u0018\u0010D\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bC\u00106R\u0018\u0010F\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bE\u00106R\u0016\u0010I\u001a\u00020+8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bM\u00106R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010KR\u001b\u0010Y\u001a\u00020T8BX\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/transsion/ugcvideodetail/activity/UGCVideoDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lqv/a;", "Lcom/transsion/videofloat/manager/c;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "", "J0", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "N0", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "", "P0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "category", "O0", "(Ljava/lang/String;)V", "M0", "()Lqv/a;", "t0", "retryLoadData", "getPageName", "()Ljava/lang/String;", "onPause", "onDestroy", "j", "isMusicFloatingAttach", "()Z", "isChangeStatusBar", "i0", "r0", "q0", "isTranslucent", "isStatusDark", "", "statusColor", "()I", "Landroid/view/View;", "j0", "()Landroid/view/View;", "o0", "p0", "n0", "s0", "i", "Ljava/lang/String;", "videoId", "collectionId", "k", "subjectId", "l", "type", "m", "ops", "n", "fromOptId", "o", "pageStyle", "p", "previousPageVideoId", "q", "previousPageTrackId", "r", "I", "bottomFragmentSelected", "s", "Z", "withoutHistory", "t", "homeTabId", "u", "Landroidx/fragment/app/Fragment;", "mFragment", "v", "hasHandledActivityLimit", "Lrv/a;", "w", "Lkotlin/Lazy;", "L0", "()Lrv/a;", "detailApi", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCVideoDetailActivity extends BaseNewActivity<a> implements c {

    /* renamed from: i  reason: collision with root package name */
    public String f68116i;

    /* renamed from: j  reason: collision with root package name */
    public String f68117j;

    /* renamed from: k  reason: collision with root package name */
    public String f68118k;

    /* renamed from: l  reason: collision with root package name */
    public String f68119l;

    /* renamed from: m  reason: collision with root package name */
    public String f68120m;

    /* renamed from: n  reason: collision with root package name */
    public String f68121n;

    /* renamed from: o  reason: collision with root package name */
    public String f68122o;

    /* renamed from: p  reason: collision with root package name */
    public String f68123p;

    /* renamed from: q  reason: collision with root package name */
    public String f68124q;

    /* renamed from: r  reason: collision with root package name */
    public int f68125r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f68126s;

    /* renamed from: t  reason: collision with root package name */
    public String f68127t;

    /* renamed from: u  reason: collision with root package name */
    private Fragment f68128u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f68129v;

    /* renamed from: w  reason: collision with root package name */
    private final Lazy f68130w = LazyKt.b(new a());

    /* access modifiers changed from: private */
    public final void J0(Fragment fragment, String str) {
        Fragment fragment2 = fragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f68127t;
        a.C0299a.l(aVar, "UGCVideoDetailActivity", "createFragment: homeTabId:" + str2, false, 4, (Object) null);
        fragment2.setArguments(d.b(TuplesKt.a("id", this.f68116i), TuplesKt.a("ugcCategory", this.f68119l), TuplesKt.a("subject_id", this.f68118k), TuplesKt.a("collection_id", this.f68117j), TuplesKt.a("ops", this.f68120m), TuplesKt.a("from_opt_id", this.f68121n), TuplesKt.a("parent_video_id", this.f68123p), TuplesKt.a("parent_track_id", this.f68124q), TuplesKt.a("ugc_bottom_fragment_selected", Integer.valueOf(this.f68125r)), TuplesKt.a("ugc_without_history", Boolean.valueOf(this.f68126s)), TuplesKt.a("tab_id", this.f68127t)));
        p11.t(R$id.container, fragment2, str);
        this.f68128u = fragment2;
        p11.j();
    }

    /* access modifiers changed from: private */
    public static final rv.a K0() {
        return (rv.a) zg.c.f2522e.a().h(rv.a.class);
    }

    /* access modifiers changed from: private */
    public final rv.a L0() {
        return (rv.a) this.f68130w.getValue();
    }

    private final void N0() {
        ProgressBar progressBar = ((qv.a) getMViewBinding()).f76780c;
        Intrinsics.g(progressBar, "ugcPbLoading");
        jg.c.k(progressBar);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(this, (Continuation<? super UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean P0(UGCVideo uGCVideo) {
        return uGCVideo.isVerticalImmStyle();
    }

    /* renamed from: M0 */
    public qv.a getViewBinding() {
        qv.a c11 = qv.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void O0(String str) {
        int i11;
        if (!this.f68129v) {
            if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
                i11 = 1;
            } else {
                i11 = 3;
            }
            l.f1671a.x(i11, this);
            this.f68129v = true;
        }
    }

    public String getPageName() {
        return "/ugc_video/detail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isMusicFloatingAttach() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v4, types: [com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment] */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j() {
        /*
            r3 = this;
            androidx.fragment.app.Fragment r0 = r3.f68128u
            boolean r1 = r0 instanceof com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment
            r2 = 0
            if (r1 == 0) goto L_0x0014
            boolean r1 = r0 instanceof com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment
            if (r1 == 0) goto L_0x000e
            r2 = r0
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment r2 = (com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment) r2
        L_0x000e:
            if (r2 == 0) goto L_0x0024
            r2.L0()
            goto L_0x0024
        L_0x0014:
            boolean r1 = r0 instanceof com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment
            if (r1 == 0) goto L_0x0024
            boolean r1 = r0 instanceof com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment
            if (r1 == 0) goto L_0x001f
            r2 = r0
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment r2 = (com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment) r2
        L_0x001f:
            if (r2 == 0) goto L_0x0024
            r2.Y0()
        L_0x0024:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity.j():void");
    }

    public View j0() {
        View j02 = super.j0();
        b.a(j02);
        return j02;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        if (Intrinsics.c(this.f68119l, UGCVideoType.SHORT_TV.getValue())) {
            this.f68122o = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
        }
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        j();
        e.f76209a.b().i(this);
    }

    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            j();
        }
    }

    public boolean q0() {
        return false;
    }

    public boolean r0() {
        return false;
    }

    public int statusColor() {
        return R$color.black;
    }

    public void t0() {
        if (this.f68128u == null) {
            Fragment k02 = getSupportFragmentManager().k0("VideoDetailFragment");
            this.f68128u = k02;
            if (k02 == null) {
                String str = this.f68122o;
                if (Intrinsics.c(str, UGCPageStyle.UGC_PAGE_STYLE_HORIZONTAL_VIDEO.getValue())) {
                    J0(UGCVideoDetailFragment.D.a(), "UGCVideoDetailFragment");
                } else if (Intrinsics.c(str, UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue())) {
                    l.f1671a.x(2, this);
                    J0(UGCImmVideoDetailFragment.I.a(), "UGCImmVideoDetailFragment");
                } else {
                    N0();
                }
            }
        }
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
