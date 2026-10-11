package com.transsion.home.activity;

import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import bl.d;
import com.therouter.TheRouter;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.util.f;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.tab.MovieFragment;
import com.transsion.home.p000enum.HomeTabId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import oh.h;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/transsion/home/activity/MovieFilterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lgl/c;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "j0", "", "tabId", "", "o0", "(Ljava/lang/Integer;)Z", "m0", "n0", "r0", "(I)V", "h0", "(I)I", "q0", "p0", "isTranslucent", "()Z", "isStatusDark", "i0", "()Lgl/c;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "retryLoadData", "", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "I", "b", "Z", "showViewPager", "c", "Ljava/lang/String;", "tabCode", "d", "mFilterJson", "", "Lcom/transsion/home/bean/HomeTabItem;", "e", "Ljava/util/List;", "tabItems", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MovieFilterActivity extends BaseActivity<gl.c> implements g {

    /* renamed from: a  reason: collision with root package name */
    public int f53342a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f53343b = true;

    /* renamed from: c  reason: collision with root package name */
    public String f53344c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f53345d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List f53346e = new ArrayList();

    /* compiled from: source */
    public static final class a extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieFilterActivity f53347a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(MovieFilterActivity movieFilterActivity) {
            super((FragmentActivity) movieFilterActivity);
            this.f53347a = movieFilterActivity;
        }

        public Fragment createFragment(int i11) {
            String str;
            int i12;
            MovieFilterActivity movieFilterActivity = this.f53347a;
            int i13 = movieFilterActivity.f53342a;
            Integer tabId = ((HomeTabItem) movieFilterActivity.f53346e.get(i11)).getTabId();
            if (tabId != null && i13 == tabId.intValue()) {
                str = this.f53347a.f53345d;
            } else {
                str = null;
            }
            MovieFragment.a aVar = MovieFragment.A;
            Integer tabId2 = ((HomeTabItem) this.f53347a.f53346e.get(i11)).getTabId();
            if (tabId2 != null) {
                i12 = tabId2.intValue();
            } else {
                i12 = 2;
            }
            return aVar.a(i12, true, str, ((HomeTabItem) this.f53347a.f53346e.get(i11)).getTabCode());
        }

        public int getItemCount() {
            return this.f53347a.f53346e.size();
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieFilterActivity f53348a;

        b(MovieFilterActivity movieFilterActivity) {
            this.f53348a = movieFilterActivity;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            ((gl.c) this.f53348a.getMViewBinding()).f61346b.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            ((gl.c) this.f53348a.getMViewBinding()).f61346b.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            ((gl.c) this.f53348a.getMViewBinding()).f61346b.onPageSelected(i11);
        }
    }

    private final int h0(int i11) {
        int size = this.f53346e.size();
        for (int i12 = 0; i12 < size; i12++) {
            Integer tabId = ((HomeTabItem) this.f53346e.get(i12)).getTabId();
            if (tabId != null && tabId.intValue() == i11) {
                return i12;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.transsion.home.bean.AppTab} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j0() {
        /*
            r15 = this;
            com.transsion.home.viewmodel.preload.PreloadTrendingData$a r0 = com.transsion.home.viewmodel.preload.PreloadTrendingData.f1831n
            com.transsion.home.viewmodel.preload.PreloadTrendingData r1 = r0.a()
            androidx.lifecycle.b0 r1 = r1.D()
            java.lang.Object r1 = r1.f()
            com.transsion.home.bean.AppTab r1 = (com.transsion.home.bean.AppTab) r1
            if (r1 != 0) goto L_0x0021
            com.transsion.home.viewmodel.preload.PreloadTrendingData r0 = r0.a()
            androidx.lifecycle.b0 r0 = r0.C()
            java.lang.Object r0 = r0.f()
            r1 = r0
            com.transsion.home.bean.AppTab r1 = (com.transsion.home.bean.AppTab) r1
        L_0x0021:
            java.util.List r0 = r15.f53346e
            r0.clear()
            boolean r0 = r15.f53343b
            if (r0 == 0) goto L_0x0075
            int r0 = r15.f53342a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r15.o0(r0)
            if (r0 != 0) goto L_0x0037
            goto L_0x0075
        L_0x0037:
            if (r1 == 0) goto L_0x00a5
            java.util.List r0 = r1.getHomeTabs()
            if (r0 == 0) goto L_0x00a5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0045:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00a5
            java.lang.Object r1 = r0.next()
            com.transsion.home.bean.HomeTabItem r1 = (com.transsion.home.bean.HomeTabItem) r1
            if (r1 == 0) goto L_0x0058
            java.lang.String r2 = r1.getType()
            goto L_0x0059
        L_0x0058:
            r2 = 0
        L_0x0059:
            com.transsion.home.enum.HomeTabType r3 = com.transsion.home.p000enum.HomeTabType.SUB_OPERATION
            java.lang.String r3 = r3.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
            if (r2 == 0) goto L_0x0045
            java.lang.Integer r2 = r1.getTabId()
            boolean r2 = r15.o0(r2)
            if (r2 == 0) goto L_0x0045
            java.util.List r2 = r15.f53346e
            r2.add(r1)
            goto L_0x0045
        L_0x0075:
            java.util.List r0 = r15.f53346e
            int r1 = r15.f53342a
            java.lang.String r7 = r15.f53344c
            com.transsion.home.bean.HomeTabItem r14 = new com.transsion.home.bean.HomeTabItem
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r12 = 480(0x1e0, float:6.73E-43)
            r13 = 0
            java.lang.String r3 = ""
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0.add(r14)
            g4.a r0 = r15.getMViewBinding()
            gl.c r0 = (gl.c) r0
            net.lucode.hackware.magicindicator.MagicIndicator r0 = r0.f61346b
            java.lang.String r1 = "magicIndicator"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            jg.c.g(r0)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.activity.MovieFilterActivity.j0():void");
    }

    /* access modifiers changed from: private */
    public static final void k0(MovieFilterActivity movieFilterActivity, View view) {
        yj.b bVar = (yj.b) yj.a.f64358a.a(yj.b.class);
        if (bVar != null) {
            bVar.c("", movieFilterActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(MovieFilterActivity movieFilterActivity, View view) {
        movieFilterActivity.q0();
        movieFilterActivity.finish();
    }

    private final void m0() {
        ((gl.c) getMViewBinding()).f61348d.setAdapter(new a(this));
        ((gl.c) getMViewBinding()).f61348d.registerOnPageChangeCallback(new b(this));
        r0(this.f53342a);
    }

    private final void n0() {
        MagicIndicator magicIndicator = ((gl.c) getMViewBinding()).f61346b;
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(new c(this));
        magicIndicator.setNavigator(commonNavigator);
    }

    private final boolean o0(Integer num) {
        HomeTabId.a aVar = HomeTabId.Companion;
        int d11 = aVar.d();
        if (num == null || num.intValue() != d11) {
            int f11 = aVar.f();
            if (num == null || num.intValue() != f11) {
                int b11 = aVar.b();
                if (num != null && num.intValue() == b11) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    private final void p0() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "back_browse");
        hashMap.put("tabId", String.valueOf(this.f53342a));
        com.transsion.baselib.helper.a.f52514a.e(getPageName(), hashMap);
    }

    private final void q0() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "back_click");
        hashMap.put("tabId", String.valueOf(this.f53342a));
        com.transsion.baselib.helper.a.f52514a.f(getPageName(), hashMap);
    }

    private final void r0(int i11) {
        ((gl.c) getMViewBinding()).f61348d.setCurrentItem(h0(i11), false);
    }

    public String getPageName() {
        return "movie_filter_page";
    }

    /* renamed from: i0 */
    public gl.c getViewBinding() {
        gl.c c11 = gl.c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        TitleLayout titleLayout = ((gl.c) getMViewBinding()).f61347c;
        titleLayout.setRightView(R$mipmap.ic_search_movie, (View.OnClickListener) new bl.c(this));
        titleLayout.setLeftOnclick(new d(this));
        p0();
        String string = getString(R$string.filter);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
        h hVar = h.f34729a;
        Context context = titleLayout.getContext();
        Intrinsics.g(context, "getContext(...)");
        titleLayout.setPadding(0, hVar.d(context), 0, 0);
        j0();
        n0();
        m0();
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b bVar = new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
        bVar.l(true);
        return bVar;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }

    /* compiled from: source */
    public static final class c extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MovieFilterActivity f53349b;

        c(MovieFilterActivity movieFilterActivity) {
            this.f53349b = movieFilterActivity;
        }

        public int a() {
            return this.f53349b.f53346e.size();
        }

        public j00.c b(Context context) {
            GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(this.f53349b);
            MovieFilterActivity movieFilterActivity = this.f53349b;
            gradientLinePagerIndicator.setMode(2);
            gradientLinePagerIndicator.setLineHeight((float) com.transsion.usercenter.setting.labelsfeedback.a.b(3));
            gradientLinePagerIndicator.setLineWidth((float) com.transsion.usercenter.setting.labelsfeedback.a.b(24));
            gradientLinePagerIndicator.setRoundRadius((float) com.transsion.usercenter.setting.labelsfeedback.a.a(1.5f));
            gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            int color = androidx.core.content.b.getColor(movieFilterActivity, R$color.white);
            gradientLinePagerIndicator.setColors(color, color, color);
            return gradientLinePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(this.f53349b, 17, com.transsion.usercenter.setting.labelsfeedback.a.b(12));
            MovieFilterActivity movieFilterActivity = this.f53349b;
            customPagerTitleView.setText(((HomeTabItem) movieFilterActivity.f53346e.get(i11)).getName());
            customPagerTitleView.setOnClickListener(new a(movieFilterActivity, i11));
            return customPagerTitleView;
        }

        /* compiled from: source */
        public static final class a extends f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ MovieFilterActivity f53350e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f53351f;

            a(MovieFilterActivity movieFilterActivity, int i11) {
                this.f53350e = movieFilterActivity;
                this.f53351f = i11;
            }

            public void d(View view) {
                ((gl.c) this.f53350e.getMViewBinding()).f61348d.setCurrentItem(this.f53351f, false);
                ((gl.c) this.f53350e.getMViewBinding()).f61346b.onPageScrolled(this.f53351f, 0.0f, 0);
            }

            public void c(View view) {
            }
        }
    }
}
