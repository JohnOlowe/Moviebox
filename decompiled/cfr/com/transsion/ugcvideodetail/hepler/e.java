/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.c;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.play.detail.widget.PlayDetailResTabTitleView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.hepler.d;
import com.transsion.ugcvideodetail.hepler.e$a;
import com.transsion.ugcvideodetail.hepler.e$b;
import com.transsion.ugcvideodetail.hepler.e$c;
import com.transsion.ugcvideodetail.hepler.e$d;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ik.a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class e {
    public static final e$a r;
    private final Fragment a;
    private final UGCVideoDetailViewModel b;
    private final UGCVideo c;
    private final DownloadBean d;
    private final MagicIndicator e;
    private final ViewPager2 f;
    private final String g;
    private final UGCVideoPlayFrom h;
    private final String i;
    private final int j;
    private final AppBarLayout k;
    private ORCommonNavigator l;
    private e$b m;
    private FragmentStateAdapter n;
    private int o;
    private boolean p;
    private final List q;

    static {
        e$a e$a;
        r = e$a = new e$a(null);
    }

    public e(Fragment object, UGCVideoDetailViewModel object2, UGCVideo uGCVideo, DownloadBean downloadBean, MagicIndicator magicIndicator, ViewPager2 viewPager2, String string2, UGCVideoPlayFrom uGCVideoPlayFrom, String string3, int n8, AppBarLayout appBarLayout) {
        int n9;
        Intrinsics.h(object, "fragment");
        String string4 = "playFrom";
        Intrinsics.h((Object)uGCVideoPlayFrom, string4);
        this.a = object;
        this.b = object2;
        this.c = uGCVideo;
        this.d = downloadBean;
        this.e = magicIndicator;
        this.f = viewPager2;
        this.g = string2;
        this.h = uGCVideoPlayFrom;
        this.i = string3;
        this.j = n8;
        this.k = appBarLayout;
        object = UGCVideoPlayFrom.LOCAL_VIDEO;
        int n10 = 0;
        object2 = null;
        if (uGCVideoPlayFrom == object) {
            n9 = 0;
            object = null;
        } else {
            n9 = 1;
        }
        this.o = n9 = RangesKt.m(n8, 0, n9);
        object = Utils.a();
        n10 = R$string.for_you;
        object = ((Context)object).getString(n10);
        object2 = Utils.a();
        int n11 = R$string.name_comments;
        object2 = ((Context)object2).getString(n11);
        this.q = object = CollectionsKt.o(object, object2);
        this.n();
        this.q();
        this.p();
        this.o();
    }

    public static /* synthetic */ Unit a(e e9, CommentEvent commentEvent) {
        return com.transsion.ugcvideodetail.hepler.e.r(e9, commentEvent);
    }

    public static final /* synthetic */ DownloadBean b(e e9) {
        return e9.d;
    }

    public static final /* synthetic */ String c(e e9) {
        return e9.i;
    }

    public static final /* synthetic */ MagicIndicator d(e e9) {
        return e9.e;
    }

    public static final /* synthetic */ String e(e e9) {
        return e9.g;
    }

    public static final /* synthetic */ UGCVideoPlayFrom f(e e9) {
        return e9.h;
    }

    public static final /* synthetic */ List g(e e9) {
        return e9.q;
    }

    public static final /* synthetic */ UGCVideo h(e e9) {
        return e9.c;
    }

    public static final /* synthetic */ boolean i(e e9) {
        return e9.p;
    }

    public static final /* synthetic */ void j(e e9) {
        e9.t();
    }

    public static final /* synthetic */ void k(e e9, int n8) {
        e9.o = n8;
    }

    public static final /* synthetic */ void l(e e9, boolean bl) {
        e9.p = bl;
    }

    private final void m() {
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null) {
            e$c e$c = new e$c(this);
            viewPager2.registerOnPageChangeCallback(e$c);
        }
        if ((viewPager2 = this.f) != null) {
            int n8 = this.o;
            viewPager2.setCurrentItem(n8, false);
        }
    }

    private final void n() {
    }

    private final void o() {
        Object object = this.a.requireContext();
        FrameLayout frameLayout = new ORCommonNavigator((Context)object);
        int n8 = 1;
        ((ORCommonNavigator)frameLayout).setFollowTouch(n8 != 0);
        ViewPager2 viewPager2 = this.f;
        List list2 = this.q;
        this.m = object = new e$b(this, viewPager2, list2);
        ((ORCommonNavigator)frameLayout).setAdapter((a)object);
        this.l = frameLayout;
        object = this.e;
        if (object != null) {
            ((MagicIndicator)object).setNavigator((h00.a)((Object)frameLayout));
        }
        if ((frameLayout = this.e) != null) {
            n8 = this.o;
            ((MagicIndicator)frameLayout).onPageSelected(n8);
        }
    }

    private final void p() {
        Object object = this.a;
        e$d e$d = new e$d(this, (Fragment)object);
        this.n = e$d;
        object = this.f;
        if (object != null) {
            ((ViewPager2)object).setAdapter(e$d);
        }
        if ((object = this.f) != null) {
            e$d = null;
            ((ViewPager2)object).setUserInputEnabled(false);
        }
        this.m();
    }

    private final void q() {
        Fragment fragment = this.a;
        d d9 = new d(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = CommentEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(fragment, string2, lifecycle$State, a22, false, d9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit r(e object, CommentEvent object2) {
        Object object3;
        int n8;
        Exception exception2;
        Object object4;
        block8: {
            block7: {
                block6: {
                    Intrinsics.h(object2, "value");
                    try {
                        object4 = ((e)object).c;
                        if (object4 == null) break block6;
                        object4 = ((UGCVideo)object4).getUgcVideoId();
                        break block7;
                    }
                    catch (Exception exception2) {
                        break block8;
                    }
                }
                n8 = 0;
                object4 = null;
            }
            object2 = ((CommentEvent)object2).getSubjectId();
            int n9 = Intrinsics.c(object4, object2);
            if (n9 == 0) return Unit.a;
            object2 = ((e)object).c;
            if (object2 != null && (object2 = ((UGCVideo)object2).getInteractiveInfo()) != null && (object2 = ((UGCVideoInteractiveInfo)object2).getCommentNum()) != null && (object2 = StringsKt.v((String)object2)) != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            n8 = 1;
            int n10 = 99;
            CharSequence charSequence = "";
            object2 = (n9 += n8) > n10 ? "99+" : (n9 <= 0 ? charSequence : String.valueOf(n9));
            object3 = ((e)object).q;
            object3 = object3.get(n8);
            int n11 = object2.length();
            if (n11 != 0) {
                charSequence = new StringBuilder();
                String string2 = "(";
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append((String)object2);
                object2 = ")";
                ((StringBuilder)charSequence).append((String)object2);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object3);
            ((StringBuilder)object2).append((String)charSequence);
            object2 = ((StringBuilder)object2).toString();
            object = ((e)object).l;
            object = object != null ? ((ORCommonNavigator)object).getPagerTitleView(n8) : null;
            n8 = object instanceof PlayDetailResTabTitleView;
            object = n8 != 0 ? (PlayDetailResTabTitleView)object : null;
            {
                if (object == null) return Unit.a;
                ((PlayDetailResTabTitleView)object).setTitle((String)object2);
                return Unit.a;
            }
        }
        object2 = lg.a.a;
        String string3 = exception2.getMessage();
        object4 = new StringBuilder();
        object3 = " callback change data fail ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(string3);
        string3 = ((StringBuilder)object4).toString();
        n8 = 2;
        a$a.g((a$a)object2, string3, false, n8, null);
        return Unit.a;
    }

    private final void t() {
        AppBarLayout appBarLayout = this.k;
        if (appBarLayout != null) {
            boolean bl = true;
            appBarLayout.setExpanded(false, bl);
        }
    }

    public final void s(boolean bl) {
        Object object = com.transsion.baseui.util.c.a;
        int n8 = 90991;
        long l8 = 500L;
        boolean bl2 = ((c)object).a(n8, l8);
        if (bl2) {
            return;
        }
        object = this.a;
        bl2 = ((Fragment)object).isAdded();
        if (bl2 && !(bl2 = ((Fragment)(object = this.a)).isDetached()) && !(bl2 = ((Fragment)(object = this.a)).isRemoving())) {
            object = this.a.getChildFragmentManager().y0();
            Object object2 = "getFragments(...)";
            Intrinsics.g(object, (String)object2);
            object = ((Iterable)object).iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = (Fragment)object.next();
                boolean bl3 = object2 instanceof ix.a;
                if (!bl3) continue;
                object2 = (ix.a)object2;
                object2.onScreenChange(bl);
            }
        }
    }
}

