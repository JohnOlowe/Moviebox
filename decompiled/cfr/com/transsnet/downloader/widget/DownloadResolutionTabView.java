/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.r;
import com.transsnet.downloader.widget.DownloadResolutionTabView$a;
import com.transsnet.downloader.widget.s;
import com.transsnet.downloader.widget.t;
import com.transsnet.downloader.widget.u;
import com.transsnet.downloader.widget.v;
import ig.a;
import java.util.Collection;
import java.util.List;
import jg.c;
import jn.f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import p6.d;
import py.y0;
import uh.b;
import uh.b$a;

public final class DownloadResolutionTabView
extends BLConstraintLayout {
    private final String a;
    private final y0 b;
    private final int c;
    private r d;
    private Function2 e;
    private Function2 f;
    private Function0 g;
    private Function0 h;
    private int i;
    private int j;
    private Subject k;
    private int l;
    private Integer m;

    public DownloadResolutionTabView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadResolutionTabView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadResolutionTabView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = "DownloadResolutionTabView";
        this.c = n9 = a0.a(16.0f);
        this.i = n9 = -1;
        this.j = n9;
        this.l = 1;
        n9 = R$layout.layout_download_re_resolution_tab;
        View.inflate((Context)object, n9, this);
        object = y0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        this.n();
    }

    public static final /* synthetic */ void access$refreshResolutionRes(DownloadResolutionTabView downloadResolutionTabView, BaseQuickAdapter baseQuickAdapter, int n8) {
        downloadResolutionTabView.o(baseQuickAdapter, n8);
    }

    public static /* synthetic */ void h(DownloadResolutionTabView downloadResolutionTabView, View view) {
        DownloadResolutionTabView.q(downloadResolutionTabView, view);
    }

    public static /* synthetic */ void i(DownloadResolutionTabView downloadResolutionTabView, View view) {
        DownloadResolutionTabView.r(downloadResolutionTabView, view);
    }

    public static /* synthetic */ void j(DownloadResolutionTabView downloadResolutionTabView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadResolutionTabView.m(downloadResolutionTabView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void k(DownloadResolutionTabView downloadResolutionTabView, View view) {
        DownloadResolutionTabView.s(downloadResolutionTabView, view);
    }

    private final void l() {
        Object object = new r();
        Object object2 = this.k;
        ((r)object).E1((Subject)object2);
        object2 = new v(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.d = object;
        object = this.b.h;
        Context context = ((View)object).getContext();
        int n8 = 4;
        object2 = new NpaGridLayoutManager(context, n8);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        int n9 = ((RecyclerView)object).getItemDecorationCount();
        if (n9 == 0) {
            int n10 = dk.a.b(8);
            n8 = 0;
            object2 = new a(n10, 0, 0, 0);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        object2 = this.d;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
    }

    private static final void m(DownloadResolutionTabView object, BaseQuickAdapter baseQuickAdapter, View object2, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Object object3 = "view";
        Intrinsics.h(object2, (String)object3);
        int n9 = ((DownloadResolutionTabView)object).i;
        if (n8 == n9) {
            return;
        }
        object2 = nh.m.a;
        n9 = ((m)object2).e() ? 1 : 0;
        if (n9 == 0) {
            object = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n10);
            return;
        }
        object2 = baseQuickAdapter.f0(n8);
        boolean bl = object2 instanceof DownloadResolutionItem;
        if (bl) {
            object2 = (DownloadResolutionItem)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            bl = false;
            object3 = new Object[]{};
            Class<IMemberApi> clazz = IMemberApi.class;
            if ((object3 = (IMemberApi)TheRouter.d(clazz, (Object[])object3)) != null) {
                n9 = ((DownloadResolutionItem)object2).getResolution();
                object2 = n9;
                clazz = new DownloadResolutionTabView$a((DownloadResolutionTabView)object, baseQuickAdapter, n8);
                object3.o((Integer)object2, (zm.a)((Object)clazz));
            }
        }
    }

    private final void n() {
        int n8;
        ViewGroup.LayoutParams layoutParams;
        block3: {
            block2: {
                layoutParams = this.getLayoutParams();
                if (layoutParams == null) break block2;
                layoutParams = this.getLayoutParams();
                String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                Intrinsics.f(layoutParams, string2);
                layoutParams = (ConstraintLayout$b)layoutParams;
                if (layoutParams != null) break block3;
            }
            n8 = -1;
            int n9 = -2;
            layoutParams = new ConstraintLayout$b(n8, n9);
        }
        n8 = this.c;
        ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(n8);
        n8 = this.c;
        ((ViewGroup.MarginLayoutParams)layoutParams).setMarginEnd(n8);
        this.setLayoutParams(layoutParams);
        this.l();
        this.p();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void o(BaseQuickAdapter object, int n8) {
        boolean bl;
        Object object2;
        int n9;
        Object object3;
        block10: {
            Throwable throwable2;
            block9: {
                Boolean bl2;
                object3 = null;
                try {
                    n9 = this.i;
                    object2 = ((BaseQuickAdapter)object).f0(n9);
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                bl = object2 instanceof DownloadResolutionItem;
                if (bl) {
                    object2 = (DownloadResolutionItem)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    bl = false;
                    bl2 = null;
                    ((DownloadResolutionItem)object2).setSelected(false);
                }
                n9 = this.i;
                bl2 = Boolean.FALSE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n9, bl2);
                break block10;
            }
            throwable2.printStackTrace();
        }
        object2 = ((BaseQuickAdapter)object).f0(n8);
        bl = object2 instanceof DownloadResolutionItem;
        if (bl) {
            object3 = object2;
            object3 = (DownloadResolutionItem)object2;
        }
        if (object3 != null) {
            n9 = 1;
            ((DownloadResolutionItem)object3).setSelected(n9 != 0);
        }
        object2 = Boolean.TRUE;
        ((RecyclerView$Adapter)object).notifyItemChanged(n8, object2);
        this.i = n8;
        if (object3 != null && (object = this.e) != null) {
            Integer n10 = n8;
            object.invoke(n10, object3);
        }
    }

    private final void p() {
        View view = this.b.b;
        View.OnClickListener onClickListener = new s(this);
        view.setOnClickListener(onClickListener);
        view = this.b.i;
        onClickListener = new t(this);
        view.setOnClickListener(onClickListener);
        view = this.b.f;
        onClickListener = new u(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void q(DownloadResolutionTabView object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((DownloadResolutionTabView)object).k;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void r(DownloadResolutionTabView object, View view) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "DownloadDialog";
        String string3 = "innerTvTitle click then switch audio track";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = ((DownloadResolutionTabView)object).g;
        if (object != null) {
            object.invoke();
        }
    }

    private static final void s(DownloadResolutionTabView object, View view) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "DownloadDialog";
        String string3 = "Switch seasons";
        a$a.f(a$a, string2, string3, false, n8, null);
        com.blankj.utilcode.util.a.b();
        object = ((DownloadResolutionTabView)object).h;
        if (object != null) {
            object.invoke();
        }
    }

    private final void t(int n8) {
        int n9;
        String string2 = null;
        this.l = n8;
        Object object = this.k;
        int n10 = 0;
        String string3 = null;
        int n11 = 1;
        if (object != null && (n9 = ((Subject)object).isTvType()) == n11) {
            object = this.b.f;
            Context context = this.getContext();
            if (context != null) {
                n10 = R$string.download_video_detail_season_index;
                String string4 = jn.f.a(n8);
                Object[] objectArray = new Object[n11];
                objectArray[0] = string4;
                string3 = context.getString(n10, objectArray);
            }
            ((TextView)object).setText(string3);
        } else {
            object = this.k;
            if (object != null && (n9 = ((Subject)object).isEduType()) == n11) {
                object = this.b.f;
                Context context = this.getContext();
                if (context != null) {
                    n10 = R$string.download_video_detail_unit_index;
                    String string5 = jn.f.a(n8);
                    Object[] objectArray = new Object[n11];
                    objectArray[0] = string5;
                    string3 = context.getString(n10, objectArray);
                }
                ((TextView)object).setText(string3);
            } else {
                BLTextView bLTextView = this.b.f;
                string2 = "ivSeasons";
                Intrinsics.g(bLTextView, string2);
                jg.c.g(bLTextView);
            }
        }
    }

    public final void setAudioClickListener(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.g = function0;
    }

    public final void setAudioContentData(List object, int n8) {
        int n9;
        Intrinsics.h(object, "data");
        Object object2 = lg.a.a;
        int n10 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAudioContentData size:");
        stringBuilder.append(n10);
        String string2 = stringBuilder.toString();
        int n11 = 4;
        a$a.f((a$a)object2, "DownloadDialog", string2, false, n11, null);
        this.j = n8;
        BLTextView bLTextView = this.b.i;
        Intrinsics.g(bLTextView, "tvLanguage");
        object2 = object;
        object2 = (Collection)object;
        int n12 = object2.isEmpty();
        int n13 = 0;
        stringBuilder = null;
        if (n12 != 0 || (n12 = object.size()) <= (n9 = 1)) {
            n9 = 0;
            string2 = null;
        }
        if (n9 == 0) {
            n13 = 8;
        }
        bLTextView.setVisibility(n13);
        if (n8 >= 0 && n8 < (n10 = object.size())) {
            bLTextView = this.b.i;
            object = ((DubsInfo)object.get(n8)).getLanName();
            bLTextView.setText((CharSequence)object);
        }
    }

    public final void setAudioItemClickListener(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.f = function2;
    }

    public final void setResolutionContentData(List collection, int n8) {
        Intrinsics.h(collection, "data");
        Object object = this.b.h;
        Intrinsics.g(object, "qualityRecyclerView");
        jg.c.k((View)object);
        object = this.b.k;
        String string2 = "vLine";
        Intrinsics.g(object, string2);
        jg.c.k((View)object);
        this.i = n8;
        object = this.d;
        if (object != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
            boolean bl = collection.isEmpty();
            if (!bl) {
                this.o((BaseQuickAdapter)object, n8);
            }
        }
    }

    public final void setResolutionItemClickListener(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.e = function2;
    }

    public final void setSeason(int n8) {
        this.t(n8);
    }

    public final void setSeasonClickListener(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.h = function0;
    }

    public final void setSeasons(int n8) {
        Integer n9;
        this.m = n9 = Integer.valueOf(n8);
        int n10 = 1;
        String string2 = "ivSeasons";
        if (n8 <= n10) {
            BLTextView bLTextView = this.b.f;
            Intrinsics.g(bLTextView, string2);
            jg.c.g(bLTextView);
        } else {
            BLTextView bLTextView = this.b.f;
            Intrinsics.g(bLTextView, string2);
            jg.c.k(bLTextView);
        }
    }

    public final void setSubject(Subject object) {
        Object object2 = "subject";
        Intrinsics.h(object, (String)object2);
        this.k = object;
        object = ((Subject)object).getResourceDetectors();
        if (object != null && (object = (ResourceDetectors)CollectionsKt.k0((List)object)) != null) {
            object2 = this.b.d;
            object = ((ResourceDetectors)object).getUploadBy();
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public final void updateAudioTrack(String string2) {
        this.b.i.setText(string2);
    }
}

