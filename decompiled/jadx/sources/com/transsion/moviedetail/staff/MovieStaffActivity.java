package com.transsion.moviedetail.staff;

import ak.x;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.y;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetail.p006enum.SeenStatus;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import com.transsion.moviedetail.staff.bean.MovieStaffSubject;
import com.transsion.moviedetail.staff.bean.MovieStaffSubjectList;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.postdetail.bean.Pager;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import ej.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import nh.m;
import oh.c;

@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J+\u0010*\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u0019\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\u0005H\u0014¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0015H\u0016¢\u0006\u0004\b7\u0010 J\u000f\u00108\u001a\u00020\u0015H\u0016¢\u0006\u0004\b8\u0010 J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b<\u0010\u0004J\u001f\u0010A\u001a\u00020\u00052\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0007H\u0014¢\u0006\u0004\bD\u0010\nJ\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010\u0004R\u0018\u0010I\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001b\u0010O\u001a\u00020J8BX\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010o\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR*\u0010x\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001b0tj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b`u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006y"}, d2 = {"Lcom/transsion/moviedetail/staff/MovieStaffActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lcn/c;", "<init>", "()V", "", "initData", "Landroid/os/Bundle;", "savedInstanceState", "Q0", "(Landroid/os/Bundle;)V", "Lcom/transsion/moviedetail/staff/bean/MovieStaffSubjectList;", "it", "B0", "(Lcom/transsion/moviedetail/staff/bean/MovieStaffSubjectList;)V", "x0", "Lcom/transsion/moviedetailapi/bean/Staff;", "info", "b1", "(Lcom/transsion/moviedetailapi/bean/Staff;)V", "C0", "", "isExpanded", "Y0", "(Z)V", "I0", "L0", "", "module", "X0", "(Ljava/lang/String;)V", "V0", "()Z", "g1", "Z0", "w0", "", "position", "Lkotlin/Pair;", "", "", "data", "W0", "(ILkotlin/Pair;)V", "z0", "()I", "e1", "f1", "itemCount", "a1", "(Ljava/lang/Integer;)V", "A0", "()Lcn/c;", "onCreate", "onDestroy", "isTranslucent", "isStatusDark", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "outState", "onSaveInstanceState", "onPause", "onResume", "a", "Ljava/lang/String;", "id", "Lcom/transsion/moviedetail/staff/y;", "b", "Lkotlin/Lazy;", "y0", "()Lcom/transsion/moviedetail/staff/y;", "mMovieStaffViewModel", "Lcom/transsion/moviedetail/staff/s;", "c", "Lcom/transsion/moviedetail/staff/s;", "mMovieStaffAdapter", "d", "Lcom/transsion/moviedetailapi/bean/Staff;", "staff", "e", "Ljava/lang/Integer;", "staffType", "f", "I", "showCount", "Lcom/transsion/moviedetail/staff/w;", "g", "Lcom/transsion/moviedetail/staff/w;", "mMovieStaffSubRecyclerVIewScrollListener", "Lcom/transsion/moviedetail/staff/v;", "h", "Lcom/transsion/moviedetail/staff/v;", "mMovieStaffScrollListener", "Lhn/a;", "i", "Lhn/a;", "mMovieStaffItemMore", "j", "Z", "mIsLoadFinish", "k", "dealWith80", "l", "dealWithElse", "Lcom/transsion/share/share/ShareDialogFragment;", "m", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "n", "Ljava/util/HashSet;", "subjectIdSet", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MovieStaffActivity extends BaseActivity<cn.c> {

    /* renamed from: a  reason: collision with root package name */
    public String f56197a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f56198b = new ViewModelLazy(Reflection.b(y.class), new MovieStaffActivity$special$$inlined$viewModels$default$2(this), new MovieStaffActivity$special$$inlined$viewModels$default$1(this), new MovieStaffActivity$special$$inlined$viewModels$default$3((Function0) null, this));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public s f56199c;

    /* renamed from: d  reason: collision with root package name */
    private Staff f56200d;

    /* renamed from: e  reason: collision with root package name */
    private Integer f56201e;

    /* renamed from: f  reason: collision with root package name */
    private int f56202f = 9;

    /* renamed from: g  reason: collision with root package name */
    private w f56203g;

    /* renamed from: h  reason: collision with root package name */
    private v f56204h;

    /* renamed from: i  reason: collision with root package name */
    private hn.a f56205i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f56206j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f56207k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f56208l;

    /* renamed from: m  reason: collision with root package name */
    private ShareDialogFragment f56209m;

    /* renamed from: n  reason: collision with root package name */
    private HashSet f56210n = new HashSet();

    /* compiled from: source */
    public static final class a extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ MovieStaffActivity f56211e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f56212f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f56213g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ int f56214h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ int f56215i;

        a(MovieStaffActivity movieStaffActivity, int i11, int i12, int i13, int i14) {
            this.f56211e = movieStaffActivity;
            this.f56212f = i11;
            this.f56213g = i12;
            this.f56214h = i13;
            this.f56215i = i14;
        }

        public int f(int i11) {
            if (i11 < 0) {
                return this.f56215i;
            }
            s v02 = this.f56211e.f56199c;
            if (v02 == null) {
                Intrinsics.z("mMovieStaffAdapter");
                v02 = null;
            }
            if (!(v02.getItem(i11) instanceof Subject)) {
                return this.f56215i;
            }
            int i12 = this.f56212f;
            int i13 = i11 % i12;
            if (i13 == 0 || i13 == i12 - 1) {
                return this.f56213g + this.f56214h;
            }
            return this.f56213g;
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56216a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56216a = function1;
        }

        public final Function a() {
            return this.f56216a;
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
            this.f56216a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.share.share.a {
        c() {
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void b(String str) {
            a.C0741a.b(this, str);
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    private final void B0(MovieStaffSubjectList movieStaffSubjectList) {
        boolean z10;
        Integer num;
        boolean z11;
        int i11;
        Integer totalCount;
        if (movieStaffSubjectList != null) {
            w0();
            Pager pager = movieStaffSubjectList.getPager();
            boolean z12 = false;
            if (pager != null) {
                z10 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            } else {
                z10 = false;
            }
            this.f56206j = z10;
            List<MovieStaffSubject> items = movieStaffSubjectList.getItems();
            Pager pager2 = movieStaffSubjectList.getPager();
            s sVar = null;
            if (pager2 != null) {
                num = pager2.getTotalCount();
            } else {
                num = null;
            }
            a1(num);
            Collection collection = items;
            if (collection != null && !collection.isEmpty()) {
                hn.a aVar = this.f56205i;
                if (aVar == null) {
                    Pager pager3 = movieStaffSubjectList.getPager();
                    if (pager3 == null || (totalCount = pager3.getTotalCount()) == null) {
                        i11 = 0;
                    } else {
                        i11 = totalCount.intValue();
                    }
                    aVar = new hn.a(i11, 0, 2, (DefaultConstructorMarker) null);
                }
                this.f56205i = aVar;
                s sVar2 = this.f56199c;
                if (sVar2 == null) {
                    Intrinsics.z("mMovieStaffAdapter");
                    sVar2 = null;
                }
                int indexOf = sVar2.getData().indexOf(aVar);
                if (indexOf < 0) {
                    s sVar3 = this.f56199c;
                    if (sVar3 == null) {
                        Intrinsics.z("mMovieStaffAdapter");
                        sVar3 = null;
                    }
                    List U0 = CollectionsKt.U0(sVar3.getData());
                    Pager pager4 = movieStaffSubjectList.getPager();
                    if (pager4 != null) {
                        z11 = Intrinsics.c(pager4.getHasMore(), Boolean.TRUE);
                    } else {
                        z11 = false;
                    }
                    if (z11 || items.size() >= this.f56202f) {
                        int i12 = RangesKt.i(this.f56202f, items.size());
                        U0.addAll(0, items.subList(0, i12));
                        U0.add(i12, aVar);
                        aVar.e(i12);
                    } else {
                        U0.addAll(0, items);
                    }
                    s sVar4 = this.f56199c;
                    if (sVar4 == null) {
                        Intrinsics.z("mMovieStaffAdapter");
                    } else {
                        sVar = sVar4;
                    }
                    sVar.q1(U0);
                    return;
                }
                aVar.e(aVar.a() + items.size());
                Pager pager5 = movieStaffSubjectList.getPager();
                if (pager5 != null) {
                    z12 = Intrinsics.c(pager5.getHasMore(), Boolean.TRUE);
                }
                if (z12) {
                    s sVar5 = this.f56199c;
                    if (sVar5 == null) {
                        Intrinsics.z("mMovieStaffAdapter");
                    } else {
                        sVar = sVar5;
                    }
                    sVar.o(indexOf, items);
                    return;
                }
                s sVar6 = this.f56199c;
                if (sVar6 == null) {
                    Intrinsics.z("mMovieStaffAdapter");
                    sVar6 = null;
                }
                sVar6.getData().addAll(indexOf, items);
                s sVar7 = this.f56199c;
                if (sVar7 == null) {
                    Intrinsics.z("mMovieStaffAdapter");
                } else {
                    sVar = sVar7;
                }
                sVar.notifyItemRangeChanged(indexOf, items.size() + 1);
            }
        }
    }

    private final void C0() {
        ((cn.c) getMViewBinding()).f50731b.addOnOffsetChangedListener((AppBarLayout.g) new q(this));
    }

    /* access modifiers changed from: private */
    public static final void D0(MovieStaffActivity movieStaffActivity, AppBarLayout appBarLayout, int i11) {
        v vVar = movieStaffActivity.f56204h;
        if (vVar != null) {
            Intrinsics.e(appBarLayout);
            vVar.d(appBarLayout, i11);
        }
        if (Math.abs(i11) > a0.a(260.0f)) {
            if (!movieStaffActivity.f56207k) {
                movieStaffActivity.f56207k = true;
                movieStaffActivity.f56208l = false;
                movieStaffActivity.Y0(false);
                cn.c cVar = (cn.c) movieStaffActivity.getMViewBinding();
                ShapeableImageView shapeableImageView = cVar.f50735f;
                Intrinsics.g(shapeableImageView, "ivCoverSmall");
                jg.c.k(shapeableImageView);
                AppCompatTextView appCompatTextView = cVar.f50747r;
                Intrinsics.g(appCompatTextView, "tvTitle");
                jg.c.k(appCompatTextView);
                cVar.f50736g.setSelected(true);
                if (x.f50116a.a()) {
                    cVar.f50742m.setBackgroundResource(R$color.gray_0);
                    cVar.f50734e.setImageResource(R$mipmap.icon_white_back);
                    AppCompatTextView appCompatTextView2 = cVar.f50747r;
                    appCompatTextView2.setTextColor(androidx.core.content.b.getColor(appCompatTextView2.getContext(), R$color.white));
                    Log.e("zxb_log_download", "initAppBar: setDownloadIcon  11111");
                    cVar.f50737h.setImageResource(com.transsion.moviedetail.R$mipmap.movie_share_night);
                    ImmersionBar with = ImmersionBar.with((Activity) movieStaffActivity);
                    with.statusBarDarkFont(false);
                    with.init();
                    return;
                }
                cVar.f50742m.setBackgroundResource(R$color.white);
                cVar.f50734e.setImageResource(com.transsion.baseui.R$mipmap.movie_detail_icon_black_back);
                AppCompatTextView appCompatTextView3 = cVar.f50747r;
                appCompatTextView3.setTextColor(androidx.core.content.b.getColor(appCompatTextView3.getContext(), R$color.text_01));
                Log.e("zxb_log_download", "initAppBar: setDownloadIcon   22222");
                cVar.f50737h.setImageResource(com.transsion.moviedetail.R$mipmap.movie_share_light);
                ImmersionBar with2 = ImmersionBar.with((Activity) movieStaffActivity);
                with2.statusBarDarkFont(true);
                with2.init();
            }
        } else if (!movieStaffActivity.f56208l) {
            movieStaffActivity.f56208l = true;
            movieStaffActivity.f56207k = false;
            movieStaffActivity.Y0(true);
            cn.c cVar2 = (cn.c) movieStaffActivity.getMViewBinding();
            ShapeableImageView shapeableImageView2 = cVar2.f50735f;
            Intrinsics.g(shapeableImageView2, "ivCoverSmall");
            jg.c.g(shapeableImageView2);
            AppCompatTextView appCompatTextView4 = cVar2.f50747r;
            Intrinsics.g(appCompatTextView4, "tvTitle");
            jg.c.g(appCompatTextView4);
            cVar2.f50736g.setSelected(false);
            cVar2.f50742m.setBackgroundResource(R$color.transparent);
            cVar2.f50734e.setImageResource(R$mipmap.icon_white_back);
            Log.e("zxb_log_download", "initAppBar: setDownloadIcon  333333");
            cVar2.f50737h.setImageResource(com.transsion.moviedetail.R$mipmap.movie_share_night);
            ImmersionBar with3 = ImmersionBar.with((Activity) movieStaffActivity);
            with3.statusBarDarkFont(false);
            with3.init();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E0(MovieStaffActivity movieStaffActivity, int i11, int i12) {
        w wVar = movieStaffActivity.f56203g;
        if (wVar != null) {
            wVar.d(i11, i12);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(MovieStaffActivity movieStaffActivity, int i11, Pair pair) {
        Intrinsics.h(pair, "data");
        movieStaffActivity.W0(i11, pair);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v4, types: [androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARNING: type inference failed for: r3v5 */
    /* JADX WARNING: type inference failed for: r3v6, types: [androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARNING: type inference failed for: r3v8 */
    /* JADX WARNING: type inference failed for: r3v9 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void G0(com.transsion.moviedetail.staff.MovieStaffActivity r12, com.chad.library.adapter.base.BaseQuickAdapter r13, android.view.View r14, int r15) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            java.lang.String r2 = "mMovieStaffAdapter"
            r3 = 0
            if (r0 != 0) goto L_0x0015
            kotlin.jvm.internal.Intrinsics.z(r2)
            r0 = r3
        L_0x0015:
            java.lang.Object r0 = r0.getItem(r15)
            boolean r4 = r0 instanceof hn.a
            if (r4 == 0) goto L_0x015f
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 == 0) goto L_0x0156
            boolean r0 = r12.f56206j
            if (r0 == 0) goto L_0x0143
            hn.a r0 = r12.f56205i
            if (r0 == 0) goto L_0x0207
            com.transsion.moviedetail.staff.s r4 = r12.f56199c
            if (r4 != 0) goto L_0x0035
            kotlin.jvm.internal.Intrinsics.z(r2)
            r4 = r3
        L_0x0035:
            java.util.List r4 = r4.getData()
            int r4 = r4.indexOf(r0)
            boolean r5 = r0.d()
            if (r5 == 0) goto L_0x0094
            java.util.List r5 = r0.b()
            if (r5 != 0) goto L_0x004d
            java.util.List r5 = java.util.Collections.emptyList()
        L_0x004d:
            int r6 = r0.a()
            int r7 = r5.size()
            int r6 = r6 + r7
            r0.e(r6)
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            if (r0 != 0) goto L_0x0061
            kotlin.jvm.internal.Intrinsics.z(r2)
            r0 = r3
        L_0x0061:
            java.util.List r0 = r0.getData()
            kotlin.jvm.internal.Intrinsics.e(r5)
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            r0.addAll(r4, r6)
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            if (r0 != 0) goto L_0x0076
            kotlin.jvm.internal.Intrinsics.z(r2)
            goto L_0x0077
        L_0x0076:
            r3 = r0
        L_0x0077:
            int r0 = r5.size()
            int r0 = r0 + 1
            r3.notifyItemRangeChanged(r4, r0)
            g4.a r0 = r12.getMViewBinding()
            cn.c r0 = (cn.c) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f50740k
            com.transsion.moviedetail.staff.h r2 = new com.transsion.moviedetail.staff.h
            r2.<init>(r12)
            r3 = 200(0xc8, double:9.9E-322)
            r0.postDelayed(r2, r3)
            goto L_0x0207
        L_0x0094:
            com.transsion.moviedetail.staff.v r5 = r12.f56204h
            if (r5 == 0) goto L_0x009d
            int r6 = r12.f56202f
            r5.e(r6, r4)
        L_0x009d:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.transsion.moviedetail.staff.s r6 = r12.f56199c
            if (r6 != 0) goto L_0x00aa
            kotlin.jvm.internal.Intrinsics.z(r2)
            r6 = r3
        L_0x00aa:
            java.util.List r6 = r6.getData()
            r7 = 0
            int r8 = r12.f56202f
            java.util.List r6 = r6.subList(r7, r8)
            java.util.Collection r6 = (java.util.Collection) r6
            r5.addAll(r6)
            com.transsion.moviedetail.staff.s r6 = r12.f56199c
            if (r6 != 0) goto L_0x00c2
            kotlin.jvm.internal.Intrinsics.z(r2)
            r6 = r3
        L_0x00c2:
            java.util.List r6 = r6.getData()
            com.transsion.moviedetail.staff.s r7 = r12.f56199c
            if (r7 != 0) goto L_0x00ce
            kotlin.jvm.internal.Intrinsics.z(r2)
            r7 = r3
        L_0x00ce:
            java.util.List r7 = r7.getData()
            int r7 = r7.size()
            java.util.List r6 = r6.subList(r4, r7)
            java.util.Collection r6 = (java.util.Collection) r6
            r5.addAll(r6)
            int r6 = r0.a()
            com.transsion.moviedetail.staff.s r7 = r12.f56199c
            if (r7 != 0) goto L_0x00eb
            kotlin.jvm.internal.Intrinsics.z(r2)
            r7 = r3
        L_0x00eb:
            java.util.List r7 = r7.getData()
            int r7 = r7.size()
            int r8 = r5.size()
            int r7 = r7 - r8
            int r6 = r6 - r7
            r0.e(r6)
            com.transsion.moviedetail.staff.s r6 = r12.f56199c
            if (r6 != 0) goto L_0x0104
            kotlin.jvm.internal.Intrinsics.z(r2)
            r6 = r3
        L_0x0104:
            java.util.List r6 = r6.getData()
            int r7 = r12.f56202f
            java.util.List r4 = r6.subList(r7, r4)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.U0(r4)
            r0.f(r4)
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            if (r0 != 0) goto L_0x011f
            kotlin.jvm.internal.Intrinsics.z(r2)
            r0 = r3
        L_0x011f:
            java.util.List r0 = r0.getData()
            r0.clear()
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            if (r0 != 0) goto L_0x012e
            kotlin.jvm.internal.Intrinsics.z(r2)
            r0 = r3
        L_0x012e:
            java.util.List r0 = r0.getData()
            r0.addAll(r5)
            com.transsion.moviedetail.staff.s r0 = r12.f56199c
            if (r0 != 0) goto L_0x013d
            kotlin.jvm.internal.Intrinsics.z(r2)
            goto L_0x013e
        L_0x013d:
            r3 = r0
        L_0x013e:
            r3.notifyDataSetChanged()
            goto L_0x0207
        L_0x0143:
            com.transsion.moviedetail.staff.y r0 = r12.y0()
            com.transsion.moviedetailapi.bean.Staff r2 = r12.f56200d
            if (r2 == 0) goto L_0x014f
            java.lang.String r3 = r2.getStaffId()
        L_0x014f:
            int r1 = r12.f56202f
            r0.q(r3, r1)
            goto L_0x0207
        L_0x0156:
            com.tn.lib.widget.toast.core.h r0 = com.tn.lib.widget.toast.core.h.f33286a
            int r1 = com.transsion.usercenter.R$string.network_fail
            r0.k(r1)
            goto L_0x0207
        L_0x015f:
            boolean r2 = r0 instanceof com.transsion.moviedetailapi.bean.Subject
            if (r2 == 0) goto L_0x0207
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r4 = "module_name"
            java.lang.String r5 = "subject"
            r2.put(r4, r5)
            r7 = r0
            com.transsion.moviedetailapi.bean.Subject r7 = (com.transsion.moviedetailapi.bean.Subject) r7
            java.lang.String r0 = r7.getSubjectId()
            java.lang.String r4 = ""
            if (r0 != 0) goto L_0x017b
            r0 = r4
        L_0x017b:
            java.lang.String r5 = "subject_id"
            r2.put(r5, r0)
            java.lang.String r0 = r7.getOps()
            if (r0 != 0) goto L_0x0187
            r0 = r4
        L_0x0187:
            java.lang.String r5 = "ops"
            r2.put(r5, r0)
            com.transsion.moviedetailapi.bean.Staff r0 = r12.f56200d
            if (r0 == 0) goto L_0x0198
            java.lang.String r0 = r0.getStaffId()
            if (r0 != 0) goto L_0x0197
            goto L_0x0198
        L_0x0197:
            r4 = r0
        L_0x0198:
            java.lang.String r0 = "staff_id"
            r2.put(r0, r4)
            com.transsion.baselib.helper.a r0 = com.transsion.baselib.helper.a.f52514a
            java.lang.String r4 = "staff_info"
            r0.i(r4, r2)
            java.lang.Integer r0 = r7.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r2 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r2 = r2.getValue()
            if (r0 != 0) goto L_0x01b1
            goto L_0x01d4
        L_0x01b1:
            int r0 = r0.intValue()
            if (r0 != r2) goto L_0x01d4
            com.transsnet.downloader.DownloadManagerApi$a r0 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r0 = r0.a()
            java.lang.String r2 = r12.getPageName()
            java.lang.String r4 = r7.getOps()
            r10 = 384(0x180, float:5.38E-43)
            r11 = 0
            java.lang.String r3 = ""
            java.lang.String r5 = "download_subject"
            r6 = 0
            r8 = 0
            r9 = 0
            r1 = r12
            com.transsnet.downloader.DownloadManagerApi.e0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L_0x0207
        L_0x01d4:
            java.lang.String r0 = "/movie/detail"
            com.therouter.router.Navigator r0 = com.therouter.TheRouter.c(r0)
            java.lang.Integer r2 = r7.getSubjectType()
            if (r2 == 0) goto L_0x01e5
            int r2 = r2.intValue()
            goto L_0x01eb
        L_0x01e5:
            com.transsion.moviedetailapi.SubjectType r2 = com.transsion.moviedetailapi.SubjectType.MOVIE
            int r2 = r2.getValue()
        L_0x01eb:
            java.lang.String r4 = "subject_type"
            com.therouter.router.Navigator r0 = r0.F(r4, r2)
            java.lang.String r2 = "id"
            java.lang.String r4 = r7.getSubjectId()
            com.therouter.router.Navigator r0 = r0.K(r2, r4)
            java.lang.String r2 = r7.getOps()
            com.therouter.router.Navigator r0 = r0.K(r5, r2)
            r2 = 2
            com.therouter.router.Navigator.x(r0, r12, r3, r2, r3)
        L_0x0207:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.staff.MovieStaffActivity.G0(com.transsion.moviedetail.staff.MovieStaffActivity, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final void H0(MovieStaffActivity movieStaffActivity) {
        v vVar = movieStaffActivity.f56204h;
        if (vVar != null) {
            RecyclerView recyclerView = ((cn.c) movieStaffActivity.getMViewBinding()).f50740k;
            Intrinsics.g(recyclerView, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
            vVar.onScrolled(recyclerView, 0, 0);
        }
    }

    private final void I0() {
        ((cn.c) getMViewBinding()).f50736g.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public static final void J0(MovieStaffActivity movieStaffActivity, View view) {
        String str;
        movieStaffActivity.X0("save_picture");
        FileHelper fileHelper = FileHelper.f56571a;
        c.a aVar = oh.c.f34725a;
        AppCompatImageView appCompatImageView = ((cn.c) movieStaffActivity.getMViewBinding()).f50738i;
        Intrinsics.g(appCompatImageView, "ivStaff");
        Bitmap a11 = aVar.a(appCompatImageView);
        Staff staff = movieStaffActivity.f56200d;
        if (staff != null) {
            str = staff.getAvatarUrl();
        } else {
            str = null;
        }
        fileHelper.r(movieStaffActivity, a11, fileHelper.j(str), new i());
    }

    /* access modifiers changed from: private */
    public static final Unit K0(boolean z10, File file) {
        Intrinsics.h(file, "<unused var>");
        if (z10) {
            uh.b.f35468a.d(R$string.has_been_saved);
        } else {
            uh.b.f35468a.d(R$string.image_save_success);
        }
        return Unit.f74408a;
    }

    private final void L0() {
        cn.c cVar = (cn.c) getMViewBinding();
        cVar.f50734e.setOnClickListener(new r(this));
        cVar.f50737h.setOnClickListener(new c(this));
        cVar.f50739j.setOnClickListener(new d(this));
        cVar.f50738i.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void M0(MovieStaffActivity movieStaffActivity, View view) {
        movieStaffActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void N0(MovieStaffActivity movieStaffActivity, View view) {
        movieStaffActivity.Z0();
    }

    /* access modifiers changed from: private */
    public static final void O0(MovieStaffActivity movieStaffActivity, View view) {
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            movieStaffActivity.g1();
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(MovieStaffActivity movieStaffActivity, View view) {
        Staff staff = movieStaffActivity.f56200d;
        if (staff != null) {
            movieStaffActivity.X0("preview");
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.bigImageUrl = staff.getAvatarUrl();
            ImagePreviewActivity.Companion.a(movieStaffActivity, 0, CollectionsKt.q(imageInfo));
        }
    }

    private final void Q0(Bundle bundle) {
        if (bundle != null) {
            y0().n();
            List<MovieStaffSubjectList> list = (List) y0().u().f();
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (MovieStaffSubjectList items : list) {
                    List<MovieStaffSubject> items2 = items.getItems();
                    if (items2 != null) {
                        arrayList.addAll(items2);
                    }
                }
                B0(new MovieStaffSubjectList(arrayList, ((MovieStaffSubjectList) list.get(list.size() - 1)).getPager()));
            }
        }
        y0().t().j(this, new b(new l(this)));
        y0().v().j(this, new b(new m(this)));
        y0().w().j(this, new b(new n(this)));
        y0().s().j(this, new b(new o(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit R0(MovieStaffActivity movieStaffActivity, Staff staff) {
        movieStaffActivity.b1(staff);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(MovieStaffActivity movieStaffActivity, MovieStaffSubjectList movieStaffSubjectList) {
        movieStaffActivity.B0(movieStaffSubjectList);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit T0(MovieStaffActivity movieStaffActivity, Integer num) {
        int i11;
        if (num == null) {
            return Unit.f74408a;
        }
        Staff staff = movieStaffActivity.f56200d;
        if (staff != null) {
            staff.setSeenStatus(num.intValue());
        }
        AppCompatImageView appCompatImageView = ((cn.c) movieStaffActivity.getMViewBinding()).f50739j;
        if (num.intValue() == 0) {
            i11 = com.transsion.moviedetail.R$mipmap.movie_staff_icon_want_to_see_white;
        } else {
            i11 = com.transsion.moviedetail.R$mipmap.movie_detail_icon_want_to_see_selected;
        }
        appCompatImageView.setImageResource(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U0(MovieStaffActivity movieStaffActivity, MovieStaffList movieStaffList) {
        if (movieStaffList != null) {
            Collection items = movieStaffList.getItems();
            if (items != null && !items.isEmpty()) {
                s sVar = movieStaffActivity.f56199c;
                s sVar2 = null;
                if (sVar == null) {
                    Intrinsics.z("mMovieStaffAdapter");
                    sVar = null;
                }
                List<Object> data = sVar.getData();
                w wVar = movieStaffActivity.f56203g;
                if (wVar != null) {
                    wVar.e(movieStaffList.getItems());
                }
                if (data.isEmpty() || !(data.get(data.size() - 1) instanceof MovieStaffList)) {
                    s sVar3 = movieStaffActivity.f56199c;
                    if (sVar3 == null) {
                        Intrinsics.z("mMovieStaffAdapter");
                    } else {
                        sVar2 = sVar3;
                    }
                    sVar2.p(movieStaffList);
                }
            }
            movieStaffActivity.w0();
        }
        return Unit.f74408a;
    }

    private final boolean V0() {
        Staff staff = this.f56200d;
        if (staff == null || staff.getSeenStatus() != SeenStatus.WANT_TO_SEE.ordinal()) {
            return false;
        }
        return true;
    }

    private final void W0(int i11, Pair pair) {
        w wVar;
        boolean z10;
        String f11;
        Object first = pair.getFirst();
        long longValue = ((Number) pair.getSecond()).longValue();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "staff_info", "reportBrowseEvent  position:" + i11 + "  duration:" + longValue, false, 4, (Object) null);
        if (first instanceof MovieStaffSubject) {
            MovieStaffSubject movieStaffSubject = (MovieStaffSubject) first;
            if (this.f56210n.add(movieStaffSubject.getSubjectId())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("item_type", "subject");
                String subjectId = movieStaffSubject.getSubjectId();
                String str = "";
                if (subjectId == null) {
                    subjectId = str;
                }
                linkedHashMap.put("subject_id", subjectId);
                String ops = movieStaffSubject.getOps();
                if (ops == null) {
                    ops = str;
                }
                linkedHashMap.put("ops", ops);
                Boolean hasResource = movieStaffSubject.getHasResource();
                if (hasResource != null) {
                    z10 = hasResource.booleanValue();
                } else {
                    z10 = false;
                }
                linkedHashMap.put("has_resource", String.valueOf(z10));
                linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                linkedHashMap.put("browse_duration", String.valueOf(longValue));
                com.transsion.baselib.helper.a aVar2 = com.transsion.baselib.helper.a.f52514a;
                hj.b logViewConfig = getLogViewConfig();
                if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
                    str = f11;
                }
                aVar2.e(str, linkedHashMap);
            }
        } else if ((first instanceof MovieStaffList) && (wVar = this.f56203g) != null) {
            int a11 = wVar.a();
            int b11 = wVar.b();
            if (a11 >= 0 && b11 >= 0 && b11 >= a11 && a11 <= b11) {
                while (true) {
                    wVar.c(a11, longValue);
                    if (a11 != b11) {
                        a11++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private final void X0(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        Staff staff = this.f56200d;
        if (staff == null || (str2 = staff.getStaffId()) == null) {
            str2 = "";
        }
        hashMap.put("staff_id", str2);
        com.transsion.baselib.helper.a.f52514a.i("staff_info", hashMap);
    }

    private final void Y0(boolean z10) {
        if (z10) {
            ((cn.c) getMViewBinding()).f50742m.getLayoutParams().height = a0.a(44.0f);
            ((cn.c) getMViewBinding()).f50742m.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = ((cn.c) getMViewBinding()).f50742m.getLayoutParams();
            if (layoutParams instanceof CollapsingToolbarLayout.c) {
                ((CollapsingToolbarLayout.c) layoutParams).topMargin = d.c();
                return;
            }
            return;
        }
        ((cn.c) getMViewBinding()).f50742m.getLayoutParams().height = a0.a(44.0f) + d.c();
        ((cn.c) getMViewBinding()).f50742m.setPadding(0, d.c(), 0, 0);
        ViewGroup.LayoutParams layoutParams2 = ((cn.c) getMViewBinding()).f50742m.getLayoutParams();
        if (layoutParams2 instanceof CollapsingToolbarLayout.c) {
            ((CollapsingToolbarLayout.c) layoutParams2).topMargin = 0;
        }
    }

    private final void Z0() {
        String str;
        ShareDialogFragment shareDialogFragment;
        String str2;
        String str3;
        String str4;
        if (this.f56200d != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", "share");
            Staff staff = this.f56200d;
            if (staff == null || (str = staff.getStaffId()) == null) {
                str = "";
            }
            hashMap.put("staff_id", str);
            com.transsion.baselib.helper.a.f52514a.i("staff_info", hashMap);
            if (this.f56209m == null) {
                ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
                PostType postType = PostType.STAFF_TYPE;
                Staff staff2 = this.f56200d;
                if (staff2 != null) {
                    str2 = staff2.getStaffId();
                } else {
                    str2 = null;
                }
                String value = ReportType.STAFF.getValue();
                Staff staff3 = this.f56200d;
                if (staff3 != null) {
                    str3 = staff3.getName();
                } else {
                    str3 = null;
                }
                Staff staff4 = this.f56200d;
                if (staff4 != null) {
                    str4 = staff4.getDescription();
                } else {
                    str4 = null;
                }
                ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str2, "", value, str3, str4, false, false, false, "staff_info", (String) null, (String) null, 3072, (Object) null);
                this.f56209m = b11;
                if (b11 != null) {
                    b11.G0(new c());
                }
            }
            try {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.g0();
                ShareDialogFragment shareDialogFragment2 = this.f56209m;
                if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                    return;
                }
                if (supportFragmentManager.k0("share") == null && (shareDialogFragment = this.f56209m) != null) {
                    shareDialogFragment.show(supportFragmentManager, "share");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private final void a1(Integer num) {
        int i11;
        int i12;
        TextView textView = ((cn.c) getMViewBinding()).f50744o;
        Integer num2 = this.f56201e;
        if (num2 != null && num2.intValue() == 6) {
            i11 = com.transsion.moviedetail.R$string.staff_music_title;
        } else {
            i11 = com.transsion.moviedetail.R$string.movie_staff_filmography;
        }
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = 0;
        }
        textView.setText(getString(i11, new Object[]{Integer.valueOf(i12)}));
    }

    private final void b1(Staff staff) {
        int i11;
        if (staff != null) {
            w0();
            this.f56200d = staff;
            f1();
            ((cn.c) getMViewBinding()).f50746q.setText(staff.getName());
            ((cn.c) getMViewBinding()).f50747r.setText(staff.getName());
            List<StaffType> staffTypes = staff.getStaffTypes();
            String str = "";
            if (staffTypes != null) {
                for (StaffType staffType : staffTypes) {
                    if (str.length() > 0) {
                        str = str + "/";
                    }
                    str = str + staffType.getName();
                }
            }
            ViewGroup.LayoutParams layoutParams = ((cn.c) getMViewBinding()).f50744o.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            ((cn.c) getMViewBinding()).f50745p.setText(str);
            String description = staff.getDescription();
            if (description == null || description.length() == 0) {
                InfoExtendView infoExtendView = ((cn.c) getMViewBinding()).f50733d;
                Intrinsics.g(infoExtendView, "infoExtendView");
                jg.c.g(infoExtendView);
                ((cn.c) getMViewBinding()).f50744o.setPadding(((cn.c) getMViewBinding()).f50744o.getPaddingLeft(), 0, ((cn.c) getMViewBinding()).f50744o.getPaddingRight(), ((cn.c) getMViewBinding()).f50744o.getPaddingBottom());
            } else {
                ((cn.c) getMViewBinding()).f50733d.showData(staff.getDescription());
                InfoExtendView infoExtendView2 = ((cn.c) getMViewBinding()).f50733d;
                Intrinsics.g(infoExtendView2, "infoExtendView");
                jg.c.k(infoExtendView2);
                layoutParams2.topMargin = 0;
            }
            String avatarUrl = staff.getAvatarUrl();
            if (((cn.c) getMViewBinding()).f50738i.getTag() == null || !Intrinsics.c(((cn.c) getMViewBinding()).f50738i.getTag(), avatarUrl)) {
                ((cn.c) getMViewBinding()).f50738i.setTag(avatarUrl);
                if (avatarUrl == null || avatarUrl.length() == 0) {
                    AppCompatImageView appCompatImageView = ((cn.c) getMViewBinding()).f50738i;
                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
                    appCompatImageView.setScaleType(scaleType);
                    ((cn.c) getMViewBinding()).f50738i.setImageResource(com.transsion.moviedetail.R$mipmap.movie_staff_empty);
                    ((cn.c) getMViewBinding()).f50735f.setScaleType(scaleType);
                    ((cn.c) getMViewBinding()).f50735f.setImageResource(com.transsion.moviedetail.R$mipmap.movie_staff_empty);
                } else {
                    AppCompatImageView appCompatImageView2 = ((cn.c) getMViewBinding()).f50738i;
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
                    appCompatImageView2.setScaleType(scaleType2);
                    ((cn.c) getMViewBinding()).f50735f.setScaleType(scaleType2);
                    int e11 = y.e();
                    f.a aVar = f.f61182a;
                    f.b b11 = aVar.m(this).g(avatarUrl).m(e11).c((e11 * 480) / 360).b(new f(this));
                    AppCompatImageView appCompatImageView3 = ((cn.c) getMViewBinding()).f50738i;
                    Intrinsics.g(appCompatImageView3, "ivStaff");
                    b11.d(appCompatImageView3);
                    f.b b12 = aVar.m(this).g(avatarUrl).m(i.e(24.0f)).c(i.e(32.0f)).b(new g(this));
                    ShapeableImageView shapeableImageView = ((cn.c) getMViewBinding()).f50735f;
                    Intrinsics.g(shapeableImageView, "ivCoverSmall");
                    b12.d(shapeableImageView);
                }
            }
            AppCompatImageView appCompatImageView4 = ((cn.c) getMViewBinding()).f50739j;
            if (staff.getSeenStatus() == 0) {
                i11 = com.transsion.moviedetail.R$mipmap.movie_staff_icon_want_to_see_white;
            } else {
                i11 = com.transsion.moviedetail.R$mipmap.movie_detail_icon_want_to_see_selected;
            }
            appCompatImageView4.setImageResource(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c1(MovieStaffActivity movieStaffActivity, boolean z10, boolean z11, long j11) {
        if (!z10) {
            ((cn.c) movieStaffActivity.getMViewBinding()).f50738i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((cn.c) movieStaffActivity.getMViewBinding()).f50738i.setImageResource(com.transsion.moviedetail.R$mipmap.movie_staff_empty);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(MovieStaffActivity movieStaffActivity, boolean z10, boolean z11, long j11) {
        if (!z10) {
            ((cn.c) movieStaffActivity.getMViewBinding()).f50735f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((cn.c) movieStaffActivity.getMViewBinding()).f50735f.setImageResource(com.transsion.moviedetail.R$mipmap.movie_staff_empty);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        if (r0.intValue() == 6) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void e1() {
        /*
            r2 = this;
            java.lang.Integer r0 = r2.f56201e
            if (r0 != 0) goto L_0x0005
            goto L_0x000d
        L_0x0005:
            int r0 = r0.intValue()
            r1 = 6
            if (r0 != r1) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r1 = 9
        L_0x000f:
            r2.f56202f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.staff.MovieStaffActivity.e1():void");
    }

    private final void f1() {
        Staff staff;
        Integer num;
        StaffType staffType;
        if (this.f56201e == null && (staff = this.f56200d) != null) {
            if (staff.getStaffType() == null) {
                List<StaffType> staffTypes = staff.getStaffTypes();
                if (staffTypes == null || (staffType = (StaffType) CollectionsKt.v0(staffTypes)) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(staffType.getId());
                }
            } else {
                num = staff.getStaffType();
            }
            this.f56201e = num;
            e1();
        }
    }

    private final void g1() {
        String staffId;
        String staffId2;
        String str = "";
        String str2 = null;
        if (V0()) {
            y y02 = y0();
            Staff staff = this.f56200d;
            if (staff != null) {
                str2 = staff.getStaffId();
            }
            y02.y(str2, 0);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", "want_to_see_cancel");
            Staff staff2 = this.f56200d;
            if (!(staff2 == null || (staffId2 = staff2.getStaffId()) == null)) {
                str = staffId2;
            }
            hashMap.put("staff_id", str);
            com.transsion.baselib.helper.a.f52514a.i("staff_info", hashMap);
            return;
        }
        y y03 = y0();
        Staff staff3 = this.f56200d;
        if (staff3 != null) {
            str2 = staff3.getStaffId();
        }
        y03.y(str2, 1);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("module_name", "want_to_see");
        Staff staff4 = this.f56200d;
        if (!(staff4 == null || (staffId = staff4.getStaffId()) == null)) {
            str = staffId;
        }
        hashMap2.put("staff_id", str);
        com.transsion.baselib.helper.a.f52514a.i("staff_info", hashMap2);
    }

    private final void initData() {
        String str;
        Staff staff = this.f56200d;
        s sVar = null;
        if (staff != null) {
            str = staff.getStaffId();
        } else {
            str = null;
        }
        this.f56199c = new s(str, this.f56201e, new b(this));
        this.f56203g = new w();
        s sVar2 = this.f56199c;
        if (sVar2 == null) {
            Intrinsics.z("mMovieStaffAdapter");
            sVar2 = null;
        }
        v vVar = new v(sVar2, new j(this));
        ((cn.c) getMViewBinding()).f50740k.addOnScrollListener(vVar);
        this.f56204h = vVar;
        s sVar3 = this.f56199c;
        if (sVar3 == null) {
            Intrinsics.z("mMovieStaffAdapter");
            sVar3 = null;
        }
        sVar3.M0(false);
        s sVar4 = this.f56199c;
        if (sVar4 == null) {
            Intrinsics.z("mMovieStaffAdapter");
            sVar4 = null;
        }
        sVar4.w1(new k(this));
        ((cn.c) getMViewBinding()).f50740k.setAnimation((Animation) null);
        RecyclerView recyclerView = ((cn.c) getMViewBinding()).f50740k;
        s sVar5 = this.f56199c;
        if (sVar5 == null) {
            Intrinsics.z("mMovieStaffAdapter");
        } else {
            sVar = sVar5;
        }
        recyclerView.setAdapter(sVar);
        int e11 = y.e();
        int e12 = i.e(8.0f);
        int z02 = z0() + (com.transsion.baseui.util.b.a(this) ? 1 : 0);
        ((cn.c) getMViewBinding()).f50740k.addItemDecoration(new u(i.e(12.0f), i.e(4.0f), 0, i.e(12.0f), z02));
        RecyclerView recyclerView2 = ((cn.c) getMViewBinding()).f50740k;
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, e11, 1, false);
        gridLayoutManager.d0(new a(this, z02, (e11 - (e12 * 2)) / z02, e12, e11));
        recyclerView2.setLayoutManager(gridLayoutManager);
        a1(0);
        b1(this.f56200d);
    }

    private final void w0() {
        String str;
        hj.b logViewConfig;
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 == null || !logViewConfig2.i()) {
            Staff staff = this.f56200d;
            if (staff != null) {
                str = staff.getMySeeTime();
            } else {
                str = null;
            }
            if (str != null && str.length() != 0 && y0().s().f() != null && y0().v().f() != null && (logViewConfig = getLogViewConfig()) != null) {
                logViewConfig.k(true);
            }
        }
    }

    private final void x0() {
        String str;
        String str2;
        String str3 = null;
        if (y0().t().f() == null) {
            y y02 = y0();
            Staff staff = this.f56200d;
            if (staff != null) {
                str2 = staff.getStaffId();
            } else {
                str2 = null;
            }
            y02.p(str2);
        }
        if (y0().u().f() == null) {
            y y03 = y0();
            Staff staff2 = this.f56200d;
            if (staff2 != null) {
                str = staff2.getStaffId();
            } else {
                str = null;
            }
            y03.q(str, this.f56202f);
        }
        if (y0().s().f() == null) {
            y y04 = y0();
            Staff staff3 = this.f56200d;
            if (staff3 != null) {
                str3 = staff3.getStaffId();
            }
            y04.o(str3);
        }
    }

    private final y y0() {
        return (y) this.f56198b.getValue();
    }

    private final int z0() {
        Integer num = this.f56201e;
        if (num != null && num.intValue() == 6) {
            return 2;
        }
        return 3;
    }

    /* renamed from: A0 */
    public cn.c getViewBinding() {
        cn.c c11 = cn.c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("staff_info", false, 2, (DefaultConstructorMarker) null);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        x0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        HashMap g11;
        String str;
        TheRouter.l(this);
        super.onCreate(bundle);
        l.f1671a.x(3, this);
        Staff staff = (Staff) getIntent().getSerializableExtra("staff");
        this.f56200d = staff;
        if (staff == null) {
            Staff staff2 = new Staff();
            staff2.setStaffId(this.f56197a);
            this.f56200d = staff2;
        }
        f1();
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            Staff staff3 = this.f56200d;
            if (staff3 != null) {
                str = staff3.getStaffId();
            } else {
                str = null;
            }
            String str2 = (String) g11.put("staff_id", str);
        }
        ViewGroup.LayoutParams layoutParams = ((cn.c) getMViewBinding()).f50742m.getLayoutParams();
        if (layoutParams instanceof CollapsingToolbarLayout.c) {
            ((CollapsingToolbarLayout.c) layoutParams).topMargin = d.c();
        }
        ((cn.c) getMViewBinding()).f50737h.init(this);
        C0();
        initData();
        Q0(bundle);
        L0();
        I0();
        x0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        m.f34545a.m(this);
    }

    public void onDisconnected() {
        super.onDisconnected();
    }

    public void onPause() {
        super.onPause();
        v vVar = this.f56204h;
        if (vVar != null) {
            vVar.f();
        }
    }

    public void onResume() {
        super.onResume();
        v vVar = this.f56204h;
        if (vVar != null) {
            vVar.g();
        }
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
    }
}
