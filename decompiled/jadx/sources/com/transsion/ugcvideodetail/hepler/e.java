package com.transsion.ugcvideodetail.hepler;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.play.detail.widget.PlayDetailResTabTitleView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

/* compiled from: source */
public final class e {

    /* renamed from: r  reason: collision with root package name */
    public static final a f68467r = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f68468a;

    /* renamed from: b  reason: collision with root package name */
    private final UGCVideoDetailViewModel f68469b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final UGCVideo f68470c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final DownloadBean f68471d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final MagicIndicator f68472e;

    /* renamed from: f  reason: collision with root package name */
    private final ViewPager2 f68473f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String f68474g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final UGCVideoPlayFrom f68475h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final String f68476i;

    /* renamed from: j  reason: collision with root package name */
    private final int f68477j;

    /* renamed from: k  reason: collision with root package name */
    private final AppBarLayout f68478k;

    /* renamed from: l  reason: collision with root package name */
    private ORCommonNavigator f68479l;

    /* renamed from: m  reason: collision with root package name */
    private b f68480m;

    /* renamed from: n  reason: collision with root package name */
    private FragmentStateAdapter f68481n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f68482o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f68483p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final List f68484q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public final class b extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f68485b;

        /* renamed from: c  reason: collision with root package name */
        private final List f68486c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f68487d;

        public b(e eVar, ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "tabList");
            this.f68487d = eVar;
            this.f68485b = viewPager2;
            this.f68486c = list;
        }

        private final LinearLayout.LayoutParams j() {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.setMarginStart(dk.a.b(6));
            layoutParams.setMarginEnd(dk.a.b(2));
            return layoutParams;
        }

        /* access modifiers changed from: private */
        public static final void k(int i11, e eVar, PlayDetailResTabTitleView playDetailResTabTitleView, b bVar, View view) {
            if (i11 == 1 && eVar.f68483p) {
                eVar.f68483p = false;
                playDetailResTabTitleView.setDotVisibility(false);
                com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("key_subj_comment_dot", false);
            }
            ViewPager2 viewPager2 = bVar.f68485b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            if (this.f68487d.f68475h == UGCVideoPlayFrom.LOCAL_VIDEO) {
                return this.f68487d.f68484q.size() - 1;
            }
            return this.f68487d.f68484q.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            if (this.f68487d.f68475h == UGCVideoPlayFrom.LOCAL_VIDEO) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(0);
                return linePagerIndicator;
            }
            LinePagerIndicator linePagerIndicator2 = new LinePagerIndicator(context);
            linePagerIndicator2.setMode(1);
            linePagerIndicator2.setLineHeight((float) i.e(3.0f));
            linePagerIndicator2.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator2.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator2.setColors(-1, -1, -1);
            return linePagerIndicator2;
        }

        public j00.d c(Context context, int i11) {
            int i12;
            String str;
            UGCVideoInteractiveInfo interactiveInfo;
            String commentNum;
            Integer v11;
            Intrinsics.h(context, "context");
            PlayDetailResTabTitleView playDetailResTabTitleView = new PlayDetailResTabTitleView(context);
            e eVar = this.f68487d;
            if (i11 == 1) {
                playDetailResTabTitleView.setDotVisibility(eVar.f68483p);
                UGCVideo h11 = eVar.f68470c;
                if (h11 == null || (interactiveInfo = h11.getInteractiveInfo()) == null || (commentNum = interactiveInfo.getCommentNum()) == null || (v11 = StringsKt.v(commentNum)) == null) {
                    i12 = 0;
                } else {
                    i12 = v11.intValue();
                }
                String str2 = "";
                if (i12 > 99) {
                    str = "99+";
                } else if (i12 <= 0) {
                    str = str2;
                } else {
                    str = String.valueOf(i12);
                }
                Object obj = this.f68486c.get(i11);
                if (str.length() != 0) {
                    str2 = "(" + str + ")";
                }
                playDetailResTabTitleView.setTitle(obj + str2);
            } else {
                playDetailResTabTitleView.setTitle((String) this.f68486c.get(i11));
            }
            playDetailResTabTitleView.setOnClickListener(new f(i11, eVar, playDetailResTabTitleView, this));
            return playDetailResTabTitleView;
        }

        public LinearLayout.LayoutParams h(Context context, int i11) {
            Intrinsics.h(context, "context");
            return j();
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f68488a;

        c(e eVar) {
            this.f68488a = eVar;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            MagicIndicator d11 = this.f68488a.f68472e;
            if (d11 != null) {
                d11.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            MagicIndicator d11 = this.f68488a.f68472e;
            if (d11 != null) {
                d11.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            MagicIndicator d11 = this.f68488a.f68472e;
            if (d11 != null) {
                d11.onPageSelected(i11);
            }
            this.f68488a.f68482o = i11;
            if (i11 == 1) {
                this.f68488a.t();
            }
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f68489a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(e eVar, Fragment fragment) {
            super(fragment);
            this.f68489a = eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0054  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0079  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0093  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0098  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00a9  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00ac  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00c6  */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x0113  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.fragment.app.Fragment createFragment(int r15) {
            /*
                r14 = this;
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 0
                r4 = 1
                com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams r11 = new com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.f68470c
                r12 = 0
                if (r5 == 0) goto L_0x0019
                java.lang.String r5 = r5.getOps()
                if (r5 != 0) goto L_0x0017
                goto L_0x0019
            L_0x0017:
                r6 = r5
                goto L_0x0027
            L_0x0019:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.baselib.db.download.DownloadBean r5 = r5.f68471d
                if (r5 == 0) goto L_0x0026
                java.lang.String r5 = r5.getOps()
                goto L_0x0017
            L_0x0026:
                r6 = r12
            L_0x0027:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.f68470c
                if (r5 == 0) goto L_0x0038
                java.lang.String r5 = r5.getUgcVideoId()
                if (r5 != 0) goto L_0x0036
                goto L_0x0038
            L_0x0036:
                r7 = r5
                goto L_0x0046
            L_0x0038:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.baselib.db.download.DownloadBean r5 = r5.f68471d
                if (r5 == 0) goto L_0x0045
                java.lang.String r5 = r5.getUgcVideoId()
                goto L_0x0036
            L_0x0045:
                r7 = r12
            L_0x0046:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.f68470c
                if (r5 == 0) goto L_0x005a
                com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r5 = r5.getBelongToCollection()
                if (r5 == 0) goto L_0x005a
                java.lang.String r5 = r5.getCollectionId()
                r8 = r5
                goto L_0x005b
            L_0x005a:
                r8 = r12
            L_0x005b:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.f68470c
                if (r5 == 0) goto L_0x006c
                java.lang.String r5 = r5.getSubjectId()
                if (r5 != 0) goto L_0x006a
                goto L_0x006c
            L_0x006a:
                r9 = r5
                goto L_0x007a
            L_0x006c:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.baselib.db.download.DownloadBean r5 = r5.f68471d
                if (r5 == 0) goto L_0x0079
                java.lang.String r5 = r5.getSubjectId()
                goto L_0x006a
            L_0x0079:
                r9 = r12
            L_0x007a:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.f68470c
                if (r5 == 0) goto L_0x008b
                java.lang.String r5 = r5.getCategory()
                if (r5 != 0) goto L_0x0089
                goto L_0x008b
            L_0x0089:
                r10 = r5
                goto L_0x0099
            L_0x008b:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.baselib.db.download.DownloadBean r5 = r5.f68471d
                if (r5 == 0) goto L_0x0098
                java.lang.String r5 = r5.getUgcVideoType()
                goto L_0x0089
            L_0x0098:
                r10 = r12
            L_0x0099:
                r5 = r11
                r5.<init>(r6, r7, r8, r9, r10)
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r5 = r5.f68475h
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r6 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.ON_LINE_VIDEO
                java.lang.String r7 = "TYPE_LOCAL_OUT"
                if (r5 != r6) goto L_0x00ac
                java.lang.String r5 = "TYPE_ONLINE"
                goto L_0x00be
            L_0x00ac:
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                com.transsion.baselib.db.download.DownloadBean r5 = r5.f68471d
                if (r5 == 0) goto L_0x00bd
                boolean r5 = r5.isInnerRes()
                if (r5 != r4) goto L_0x00bd
                java.lang.String r5 = "TYPE_LOCAL_INNER"
                goto L_0x00be
            L_0x00bd:
                r5 = r7
            L_0x00be:
                java.lang.String r6 = "from_opt_id"
                java.lang.String r8 = "video_params"
                java.lang.String r9 = "page_name"
                if (r15 != 0) goto L_0x0113
                com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment$a r15 = com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment.f68276j
                com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment r15 = r15.a()
                com.transsion.ugcvideodetail.hepler.e r10 = r14.f68489a
                java.lang.String r13 = r10.f68474g
                kotlin.Pair r9 = kotlin.TuplesKt.a(r9, r13)
                kotlin.Pair r8 = kotlin.TuplesKt.a(r8, r11)
                java.lang.String r11 = "type"
                kotlin.Pair r11 = kotlin.TuplesKt.a(r11, r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r7)
                if (r5 == 0) goto L_0x00f0
                com.transsion.baselib.db.download.DownloadBean r5 = r10.f68471d
                if (r5 == 0) goto L_0x00f0
                java.lang.String r12 = r5.getName()
            L_0x00f0:
                java.lang.String r5 = "content_name"
                kotlin.Pair r5 = kotlin.TuplesKt.a(r5, r12)
                java.lang.String r7 = r10.f68476i
                kotlin.Pair r6 = kotlin.TuplesKt.a(r6, r7)
                r7 = 5
                kotlin.Pair[] r7 = new kotlin.Pair[r7]
                r7[r3] = r9
                r7[r4] = r8
                r7[r2] = r11
                r7[r1] = r5
                r7[r0] = r6
                android.os.Bundle r0 = androidx.core.os.d.b(r7)
                r15.setArguments(r0)
                goto L_0x014a
            L_0x0113:
                com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment$a r15 = com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment.f68267h
                com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment r15 = r15.a()
                com.transsion.ugcvideodetail.hepler.e r5 = r14.f68489a
                java.lang.String r7 = r5.f68474g
                kotlin.Pair r7 = kotlin.TuplesKt.a(r9, r7)
                kotlin.Pair r8 = kotlin.TuplesKt.a(r8, r11)
                java.lang.String r9 = "page_from"
                java.lang.String r10 = r5.f68474g
                kotlin.Pair r9 = kotlin.TuplesKt.a(r9, r10)
                java.lang.String r5 = r5.f68476i
                kotlin.Pair r5 = kotlin.TuplesKt.a(r6, r5)
                kotlin.Pair[] r0 = new kotlin.Pair[r0]
                r0[r3] = r7
                r0[r4] = r8
                r0[r2] = r9
                r0[r1] = r5
                android.os.Bundle r0 = androidx.core.os.d.b(r0)
                r15.setArguments(r0)
            L_0x014a:
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.e.d.createFragment(int):androidx.fragment.app.Fragment");
        }

        public int getItemCount() {
            if (this.f68489a.f68475h == UGCVideoPlayFrom.LOCAL_VIDEO) {
                return this.f68489a.f68484q.size() - 1;
            }
            return this.f68489a.f68484q.size();
        }
    }

    public e(Fragment fragment, UGCVideoDetailViewModel uGCVideoDetailViewModel, UGCVideo uGCVideo, DownloadBean downloadBean, MagicIndicator magicIndicator, ViewPager2 viewPager2, String str, UGCVideoPlayFrom uGCVideoPlayFrom, String str2, int i11, AppBarLayout appBarLayout) {
        int i12;
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(uGCVideoPlayFrom, "playFrom");
        this.f68468a = fragment;
        this.f68469b = uGCVideoDetailViewModel;
        this.f68470c = uGCVideo;
        this.f68471d = downloadBean;
        this.f68472e = magicIndicator;
        this.f68473f = viewPager2;
        this.f68474g = str;
        this.f68475h = uGCVideoPlayFrom;
        this.f68476i = str2;
        this.f68477j = i11;
        this.f68478k = appBarLayout;
        if (uGCVideoPlayFrom == UGCVideoPlayFrom.LOCAL_VIDEO) {
            i12 = 0;
        } else {
            i12 = 1;
        }
        this.f68482o = RangesKt.m(i11, 0, i12);
        this.f68484q = CollectionsKt.o(Utils.a().getString(R$string.for_you), Utils.a().getString(R$string.name_comments));
        n();
        q();
        p();
        o();
    }

    private final void m() {
        ViewPager2 viewPager2 = this.f68473f;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(new c(this));
        }
        ViewPager2 viewPager22 = this.f68473f;
        if (viewPager22 != null) {
            viewPager22.setCurrentItem(this.f68482o, false);
        }
    }

    private final void o() {
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(this.f68468a.requireContext());
        oRCommonNavigator.setFollowTouch(true);
        b bVar = new b(this, this.f68473f, this.f68484q);
        this.f68480m = bVar;
        oRCommonNavigator.setAdapter(bVar);
        this.f68479l = oRCommonNavigator;
        MagicIndicator magicIndicator = this.f68472e;
        if (magicIndicator != null) {
            magicIndicator.setNavigator(oRCommonNavigator);
        }
        MagicIndicator magicIndicator2 = this.f68472e;
        if (magicIndicator2 != null) {
            magicIndicator2.onPageSelected(this.f68482o);
        }
    }

    private final void p() {
        d dVar = new d(this, this.f68468a);
        this.f68481n = dVar;
        ViewPager2 viewPager2 = this.f68473f;
        if (viewPager2 != null) {
            viewPager2.setAdapter(dVar);
        }
        ViewPager2 viewPager22 = this.f68473f;
        if (viewPager22 != null) {
            viewPager22.setUserInputEnabled(false);
        }
        m();
    }

    private final void q() {
        Fragment fragment = this.f68468a;
        d dVar = new d(this);
        String name = CommentEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(fragment, name, Lifecycle.State.CREATED, y0.c().d(), false, dVar);
    }

    /* access modifiers changed from: private */
    public static final Unit r(e eVar, CommentEvent commentEvent) {
        String str;
        int i11;
        String str2;
        j00.d dVar;
        PlayDetailResTabTitleView playDetailResTabTitleView;
        UGCVideoInteractiveInfo interactiveInfo;
        String commentNum;
        Integer v11;
        Intrinsics.h(commentEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            UGCVideo uGCVideo = eVar.f68470c;
            if (uGCVideo != null) {
                str = uGCVideo.getUgcVideoId();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, commentEvent.getSubjectId())) {
                UGCVideo uGCVideo2 = eVar.f68470c;
                if (uGCVideo2 == null || (interactiveInfo = uGCVideo2.getInteractiveInfo()) == null || (commentNum = interactiveInfo.getCommentNum()) == null || (v11 = StringsKt.v(commentNum)) == null) {
                    i11 = 0;
                } else {
                    i11 = v11.intValue();
                }
                int i12 = i11 + 1;
                String str3 = "";
                if (i12 > 99) {
                    str2 = "99+";
                } else if (i12 <= 0) {
                    str2 = str3;
                } else {
                    str2 = String.valueOf(i12);
                }
                Object obj = eVar.f68484q.get(1);
                if (str2.length() != 0) {
                    str3 = "(" + str2 + ")";
                }
                String str4 = obj + str3;
                ORCommonNavigator oRCommonNavigator = eVar.f68479l;
                if (oRCommonNavigator != null) {
                    dVar = oRCommonNavigator.getPagerTitleView(1);
                } else {
                    dVar = null;
                }
                if (dVar instanceof PlayDetailResTabTitleView) {
                    playDetailResTabTitleView = (PlayDetailResTabTitleView) dVar;
                } else {
                    playDetailResTabTitleView = null;
                }
                if (playDetailResTabTitleView != null) {
                    playDetailResTabTitleView.setTitle(str4);
                }
            }
        } catch (Exception e11) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail " + e11.getMessage(), false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void t() {
        AppBarLayout appBarLayout = this.f68478k;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false, true);
        }
    }

    public final void s(boolean z10) {
        if (!com.transsion.baseui.util.c.f52699a.a(90991, 500) && this.f68468a.isAdded() && !this.f68468a.isDetached() && !this.f68468a.isRemoving()) {
            List<Fragment> y02 = this.f68468a.getChildFragmentManager().y0();
            Intrinsics.g(y02, "getFragments(...)");
            for (Fragment fragment : y02) {
                if (fragment instanceof ix.a) {
                    ((ix.a) fragment).onScreenChange(z10);
                }
            }
        }
    }

    private final void n() {
    }
}
