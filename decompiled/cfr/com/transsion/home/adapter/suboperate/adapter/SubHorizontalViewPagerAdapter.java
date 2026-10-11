/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.t;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.a;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter$a;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter$onBindViewHolder$1;
import com.transsion.home.adapter.suboperate.adapter.l;
import com.transsion.home.adapter.suboperate.adapter.m;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import rl.h;

public final class SubHorizontalViewPagerAdapter
extends RecyclerView$Adapter {
    private final List a;
    private final int b;
    private final OperateItem c;
    private final int d;
    private final int e;

    public SubHorizontalViewPagerAdapter(List list2, int n8, OperateItem operateItem, int n9, int n10) {
        Intrinsics.h(list2, "banners");
        Intrinsics.h(operateItem, "operateItem");
        this.a = list2;
        this.b = n8;
        this.c = operateItem;
        this.d = n9;
        this.e = n10;
    }

    public static /* synthetic */ void g(BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, int n8, View view) {
        SubHorizontalViewPagerAdapter.l(bannerData, subHorizontalViewPagerAdapter, n8, view);
    }

    public static /* synthetic */ void h(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, Context context, int n8, View view) {
        SubHorizontalViewPagerAdapter.m(subHorizontalViewPagerAdapter$a, bannerData, subHorizontalViewPagerAdapter, context, n8, view);
    }

    private final Subject i(BannerData bannerData) {
        if (bannerData == null) {
            return null;
        }
        String string2 = bannerData.getSubjectId();
        Integer n8 = bannerData.getSubjectType();
        Integer n9 = bannerData.getSeenStatus();
        Subject subject = new Subject(string2, n8, null, null, null, null, null, null, null, null, null, null, null, null, null, n9, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -32772, -1 >>> 5, null);
        return subject;
    }

    private static final void l(BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, int n8, View object) {
        if (bannerData != null && (object = bannerData.getDeepLink()) != null) {
            Object object2 = com.transsion.baselib.helper.b.a;
            String string2 = bannerData.getOps();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append("&module_name=opt_banner_free&autoPlay=true&ops=");
            stringBuilder.append(string2);
            object = Uri.parse(stringBuilder.toString());
            object = ((com.transsion.baselib.helper.b)object2).g((Uri)object);
            if (object != null) {
                ds.c.j((Uri)object);
            }
            object = DownloadManagerApi.j;
            object2 = ((DownloadManagerApi$a)object).a();
            string2 = bannerData.getSubjectId();
            int n9 = 12;
            stringBuilder = null;
            boolean bl = DownloadManagerApi.x0((DownloadManagerApi)object2, string2, null, false, false, n9, null);
            object = bl ? "play_subject" : "download_subject";
            subHorizontalViewPagerAdapter.p(bannerData, n8, (String)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void m(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, Context context, int n8, View view) {
        Object object = bannerData;
        Object object2 = subHorizontalViewPagerAdapter;
        Object object3 = subHorizontalViewPagerAdapter$a.f();
        int n9 = ((DownloadView)object3).getShowType();
        int n10 = 2;
        String string2 = "opt_rank_list";
        if (n9 != n10 && (n9 = ((DownloadView)(object3 = subHorizontalViewPagerAdapter$a.f())).getShowType()) != (n10 = 3)) {
            Subject subject;
            object3 = SubTabFragment.u;
            n10 = subHorizontalViewPagerAdapter.b;
            object3 = ((SubTabFragment$a)object3).a(n10);
            Object object4 = bannerData != null ? bannerData.getSubjectId() : null;
            String string3 = object4;
            object4 = subject;
            subject = new Subject(string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -2, -1 >>> 5, null);
            Intrinsics.e(context);
            object4 = context;
            object3 = h.g(subject, (String)object3, context, string2);
            n10 = n8;
            super.o((BannerData)object, n8, (String)object3);
            return;
        }
        if (object != null) {
            object3 = CourseManager.a;
            String string4 = bannerData.getSubjectId();
            Integer n11 = bannerData.getSeenStatus();
            ((CourseManager)object3).w(string4, n11);
            object = ((SubHorizontalViewPagerAdapter)object2).i((BannerData)object);
            object3 = SubTabFragment.u;
            int n12 = ((SubHorizontalViewPagerAdapter)object2).b;
            object2 = ((SubTabFragment$a)object3).a(n12);
            wk.a.b((Subject)object, (String)object2, string2);
        }
    }

    private final void o(BannerData object, int n8, String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "click_banner";
        hashMap.put("event_type", string3);
        String string4 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string4, (String)object2);
        hashMap.put("module_name", string2);
        n8 = this.b;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            il.b.c((BannerData)object, hashMap);
        }
        il.b.a(this.c, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.b;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    private final void p(BannerData object, int n8, String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "click_banner_poster";
        hashMap.put("event_type", string3);
        String string4 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string4, (String)object2);
        hashMap.put("module_name", string2);
        n8 = this.b;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            il.b.c((BannerData)object, hashMap);
        }
        il.b.a(this.c, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.b;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void q(BannerData object, DownloadView downloadView) {
        int n8;
        int n9;
        Object object2;
        int n10;
        Boolean bl;
        Object object3;
        int n11 = 0;
        if (object != null) {
            object3 = ((BannerData)object).getHasResource();
            bl = Boolean.TRUE;
            n10 = Intrinsics.c(object3, bl);
        } else {
            n10 = 0;
            object3 = null;
        }
        int n12 = 1;
        if (n10 != 0 && (n10 = ((HomeTabId$a)(object3 = HomeTabId.Companion)).h((Integer)(object2 = Integer.valueOf(n9 = this.b)), n12 != 0)) != 0) {
            jg.c.k(downloadView);
        } else {
            if (object != null) {
                object3 = ((BannerData)object).getHasResource();
                object2 = Boolean.TRUE;
                n10 = Intrinsics.c(object3, object2);
            } else {
                n10 = 0;
                object3 = null;
            }
            if (n10 != 0) {
                jg.c.k(downloadView);
            } else {
                jg.c.g(downloadView);
            }
        }
        object3 = HomeTabId.Companion;
        n9 = this.b;
        object2 = n9;
        n10 = ((HomeTabId$a)object3).h((Integer)object2, n12 != 0);
        if (n10 == 0) {
            object3 = t.a;
            n10 = ((t)object3).b();
            if (n10 != 0) {
                if (object != null && (n10 = ((BannerData)object).getSubjectType()) == (n9 = ((SubjectType)((Object)(object2 = SubjectType.SHORT_TV))).getValue())) {
                    n11 = n12;
                }
                if (n11 == 0) {
                    downloadView.setShowPlayType();
                    return;
                }
            }
            if (object != null) {
                object = ((BannerData)object).getSubjectId();
            } else {
                boolean bl2 = false;
                object = null;
            }
            object3 = object;
            int n13 = R$string.download_now;
            int n14 = 14;
            n12 = 0;
            bl = null;
            n9 = 0;
            object2 = null;
            DownloadView.setShowType$default(downloadView, (String)object, null, null, false, n13, n14, null);
            return;
        }
        if (object != null && (object = ((BannerData)object).getSeenStatus()) != null && (n8 = ((Integer)object).intValue()) == n12) {
            n11 = n12;
        }
        if (n11 != 0) {
            downloadView.setCourseAdded();
            return;
        }
        downloadView.setAddCourse();
    }

    private final void r(SubHorizontalViewPagerAdapter$a object, int n8) {
        int n9;
        HomeTabId$a homeTabId$a = HomeTabId.Companion;
        int n10 = this.b;
        Integer n11 = n10;
        boolean bl = homeTabId$a.h(n11, (n9 = 1) != 0);
        if (!bl) {
            return;
        }
        if (n8 == n9) {
            object = ((SubHorizontalViewPagerAdapter$a)object).f();
            ((DownloadView)object).setCourseAdded();
        } else {
            object = ((SubHorizontalViewPagerAdapter$a)object).f();
            ((DownloadView)object).setAddCourse();
        }
    }

    public int getItemCount() {
        return -1 >>> 1;
    }

    public void j(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, int n8) {
        Object object;
        m m8;
        int n9;
        int n10;
        Object object2;
        Intrinsics.h(subHorizontalViewPagerAdapter$a, "holder");
        Context context = subHorizontalViewPagerAdapter$a.getImageView().getContext();
        int n11 = this.a.size();
        n11 = n8 % n11;
        Object object3 = this.a;
        Object object4 = object2 = object3.get(n11);
        object4 = (BannerData)object2;
        object2 = subHorizontalViewPagerAdapter$a.getImageView().getLayoutParams();
        ((ViewGroup.LayoutParams)object2).height = n10 = this.e;
        object2 = "";
        if (object4 != null && (n10 = (int)(((BannerData)object4).getBuiltIn() ? 1 : 0)) == (n9 = 1)) {
            n0 n02 = o0.a(y0.b());
            n10 = 0;
            object3 = null;
            SubHorizontalViewPagerAdapter$onBindViewHolder$1 subHorizontalViewPagerAdapter$onBindViewHolder$1 = new SubHorizontalViewPagerAdapter$onBindViewHolder$1((BannerData)object4, subHorizontalViewPagerAdapter$a, null);
            int n12 = 3;
            m8 = null;
            i.d(n02, null, null, subHorizontalViewPagerAdapter$onBindViewHolder$1, n12, null);
        } else {
            object3 = f.a;
            Intrinsics.e(context);
            object3 = ((f$a)object3).m(context);
            if (object4 == null || (object = ((BannerData)object4).getImage()) == null || (object = ((Image)object).getUrl()) == null) {
                object = object2;
            }
            object3 = ((f$b)object3).g((String)object);
            n9 = this.d;
            object3 = ((f$b)object3).m(n9);
            if (object4 == null || (object = ((BannerData)object4).getImage()) == null || (object = ((Image)object).getThumbnail()) == null) {
                object = object2;
            }
            object3 = ((f$b)object3).l((String)object);
            object = subHorizontalViewPagerAdapter$a.getImageView();
            ((f$b)object3).d((ImageView)object);
        }
        object3 = subHorizontalViewPagerAdapter$a.g();
        if (object4 != null && (object = ((BannerData)object4).getContent()) != null) {
            object2 = object;
        }
        ((TextView)object3).setText((CharSequence)object2);
        object2 = subHorizontalViewPagerAdapter$a.f();
        this.q((BannerData)object4, (DownloadView)object2);
        object2 = subHorizontalViewPagerAdapter$a.getImageView();
        object3 = new l((BannerData)object4, this, n8);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = subHorizontalViewPagerAdapter$a.f();
        object3 = m8;
        object = subHorizontalViewPagerAdapter$a;
        m8 = new m(subHorizontalViewPagerAdapter$a, (BannerData)object4, this, context, n8);
        ((View)object2).setOnClickListener(m8);
    }

    public void k(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, int n8, List list2) {
        Intrinsics.h(subHorizontalViewPagerAdapter$a, "holder");
        Intrinsics.h(list2, "payloads");
        Collection collection = list2;
        collection = list2;
        boolean bl = collection.isEmpty();
        if (!bl) {
            n8 = list2.size() + -1;
            Object object = list2.get(n8);
            boolean bl2 = object instanceof Integer;
            if (bl2) {
                object = (Number)object;
                n8 = ((Number)object).intValue();
                this.r(subHorizontalViewPagerAdapter$a, n8);
            }
            return;
        }
        this.j(subHorizontalViewPagerAdapter$a, n8);
    }

    public SubHorizontalViewPagerAdapter$a n(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        Object object = LayoutInflater.from(view.getContext());
        int n9 = R$layout.item_sub_horizontal_view_pager;
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.e(view);
        object = new SubHorizontalViewPagerAdapter$a(view);
        return object;
    }
}

