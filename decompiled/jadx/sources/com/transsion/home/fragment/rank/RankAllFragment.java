package com.transsion.home.fragment.rank;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.foundation.lazy.t;
import androidx.compose.runtime.i;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.v1;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.r;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.R$string;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.viewmodel.RankAllViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import gl.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import nh.n;
import oh.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0$2\b\u0010&\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@²\u0006\u0010\u0010?\u001a\u0004\u0018\u00010\f8\n@\nX\u0002"}, d2 = {"Lcom/transsion/home/fragment/rank/RankAllFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/u;", "<init>", "()V", "", "C0", "E0", "Landroid/view/View;", "getNoNetworkView", "()Landroid/view/View;", "v0", "", "getPageName", "()Ljava/lang/String;", "Lcom/transsion/home/bean/CategoryType;", "category", "", "position", "D0", "(Lcom/transsion/home/bean/CategoryType;I)V", "Landroid/view/LayoutInflater;", "inflater", "z0", "(Landroid/view/LayoutInflater;)Lgl/u;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "startLoading", "hideLoading", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "items", "defaultCateGory", "i0", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/i;I)V", "Lcom/transsion/home/viewmodel/RankAllViewModel;", "a", "Lcom/transsion/home/viewmodel/RankAllViewModel;", "viewModel", "Lcom/transsion/home/fragment/rank/RankListFragment;", "b", "Lcom/transsion/home/fragment/rank/RankListFragment;", "listFragment", "", "c", "Z", "hasRenderFirst", "d", "Landroid/view/View;", "mErrorView", "e", "I", "tabId", "f", "Ljava/lang/String;", "rankingListId", "g", "currentCategory", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RankAllFragment extends BaseFragment<u> {

    /* renamed from: g  reason: collision with root package name */
    public static final a f54313g = new a((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    public static final int f54314h = 8;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public RankAllViewModel f54315a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public RankListFragment f54316b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f54317c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public View f54318d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f54319e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f54320f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RankAllFragment a(String str, Integer num, String str2, String str3) {
            int i11;
            Bundle bundle = new Bundle();
            bundle.putString("category", str);
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            bundle.putInt("tabId", i11);
            bundle.putString("defaultCategory", str2);
            bundle.putString("rankingListId", str3);
            RankAllFragment rankAllFragment = new RankAllFragment();
            rankAllFragment.setArguments(bundle);
            return rankAllFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements Function3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CategoryType f54321a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RankAllFragment f54322b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f54323c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i1 f54324d;

        b(CategoryType categoryType, RankAllFragment rankAllFragment, int i11, i1 i1Var) {
            this.f54321a = categoryType;
            this.f54322b = rankAllFragment;
            this.f54323c = i11;
            this.f54324d = i1Var;
        }

        /* access modifiers changed from: private */
        public static final Unit c(CategoryType categoryType, RankAllFragment rankAllFragment, int i11, i1 i1Var) {
            if (!Intrinsics.c(RankAllFragment.j0(i1Var), categoryType.getType())) {
                RankAllFragment.k0(i1Var, categoryType.getType());
                RankListFragment p02 = rankAllFragment.f54316b;
                if (p02 != null) {
                    p02.startLoading();
                }
                RankAllViewModel t02 = rankAllFragment.f54315a;
                if (t02 != null) {
                    t02.k(RankAllFragment.j0(i1Var), rankAllFragment.f54319e, rankAllFragment.f54320f);
                }
                rankAllFragment.D0(categoryType, i11);
            }
            return Unit.f74408a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: kotlin.jvm.functions.Function0} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(androidx.compose.foundation.lazy.b r27, androidx.compose.runtime.i r28, int r29) {
            /*
                r26 = this;
                r0 = r26
                r1 = r28
                r2 = r29
                java.lang.String r3 = "$this$item"
                r4 = r27
                kotlin.jvm.internal.Intrinsics.h(r4, r3)
                r3 = r2 & 17
                r4 = 16
                if (r3 != r4) goto L_0x001f
                boolean r3 = r28.h()
                if (r3 != 0) goto L_0x001a
                goto L_0x001f
            L_0x001a:
                r28.G()
                goto L_0x01e5
            L_0x001f:
                boolean r3 = androidx.compose.runtime.k.H()
                if (r3 == 0) goto L_0x002e
                r3 = -1
                java.lang.String r5 = "com.transsion.home.fragment.rank.RankAllFragment.SetRankCategoryUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankAllFragment.kt:282)"
                r6 = -1073765077(0xffffffffbfffa52b, float:-1.997228)
                androidx.compose.runtime.k.Q(r6, r2, r3, r5)
            L_0x002e:
                androidx.compose.runtime.i1 r2 = r0.f54324d
                java.lang.String r2 = com.transsion.home.fragment.rank.RankAllFragment.j0(r2)
                com.transsion.home.bean.CategoryType r3 = r0.f54321a
                java.lang.String r3 = r3.getType()
                boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r3)
                if (r2 == 0) goto L_0x0043
                int r3 = com.transsion.home.R$color.rank_all_list_background
                goto L_0x0045
            L_0x0043:
                int r3 = com.transsion.home.R$color.rank_all_category_background
            L_0x0045:
                androidx.compose.ui.b$a r5 = androidx.compose.ui.b.f5736a
                androidx.compose.ui.b$c r5 = r5.h()
                androidx.compose.ui.f$a r7 = androidx.compose.ui.f.f5827a
                r10 = 0
                r6 = 1
                r11 = 0
                androidx.compose.ui.f r8 = androidx.compose.foundation.layout.SizeKt.d(r7, r10, r6, r11)
                r9 = 0
                r12 = 3
                androidx.compose.ui.f r13 = androidx.compose.foundation.layout.SizeKt.p(r8, r11, r9, r12, r11)
                long r14 = i0.b.a(r3, r1, r9)
                r17 = 2
                r18 = 0
                r16 = 0
                androidx.compose.ui.f r3 = androidx.compose.foundation.BackgroundKt.b(r13, r14, r16, r17, r18)
                float r8 = (float) r9
                float r8 = o0.i.g(r8)
                com.transsion.home.fragment.rank.RankAllFragment r13 = r0.f54322b
                androidx.fragment.app.FragmentActivity r13 = r13.getActivity()
                if (r13 == 0) goto L_0x0083
                boolean r13 = com.transsion.baseui.util.b.a(r13)
                if (r13 != r6) goto L_0x0083
                r6 = 20
                float r6 = (float) r6
            L_0x007e:
                float r6 = o0.i.g(r6)
                goto L_0x0085
            L_0x0083:
                float r6 = (float) r4
                goto L_0x007e
            L_0x0085:
                androidx.compose.ui.f r13 = androidx.compose.foundation.layout.PaddingKt.f(r3, r8, r6)
                r3 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
                r1.P(r3)
                com.transsion.home.bean.CategoryType r3 = r0.f54321a
                boolean r3 = r1.A(r3)
                com.transsion.home.fragment.rank.RankAllFragment r6 = r0.f54322b
                boolean r6 = r1.A(r6)
                r3 = r3 | r6
                int r6 = r0.f54323c
                boolean r6 = r1.c(r6)
                r3 = r3 | r6
                com.transsion.home.bean.CategoryType r6 = r0.f54321a
                com.transsion.home.fragment.rank.RankAllFragment r8 = r0.f54322b
                int r14 = r0.f54323c
                androidx.compose.runtime.i1 r15 = r0.f54324d
                java.lang.Object r10 = r28.y()
                if (r3 != 0) goto L_0x00b9
                androidx.compose.runtime.i$a r3 = androidx.compose.runtime.i.f5385a
                java.lang.Object r3 = r3.a()
                if (r10 != r3) goto L_0x00c1
            L_0x00b9:
                com.transsion.home.fragment.rank.i r10 = new com.transsion.home.fragment.rank.i
                r10.<init>(r6, r8, r14, r15)
                r1.p(r10)
            L_0x00c1:
                r17 = r10
                kotlin.jvm.functions.Function0 r17 = (kotlin.jvm.functions.Function0) r17
                r28.K()
                r18 = 7
                r19 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                androidx.compose.ui.f r3 = androidx.compose.foundation.ClickableKt.d(r13, r14, r15, r16, r17, r18, r19)
                com.transsion.home.bean.CategoryType r6 = r0.f54321a
                androidx.compose.foundation.layout.b r8 = androidx.compose.foundation.layout.b.f4485a
                androidx.compose.foundation.layout.b$d r8 = r8.c()
                r10 = 48
                androidx.compose.ui.layout.t r5 = androidx.compose.foundation.layout.a0.b(r8, r5, r1, r10)
                int r8 = androidx.compose.runtime.g.a(r1, r9)
                androidx.compose.runtime.s r10 = r28.n()
                androidx.compose.ui.f r3 = androidx.compose.ui.ComposedModifierKt.e(r1, r3)
                androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.f6873c1
                kotlin.jvm.functions.Function0 r14 = r13.a()
                androidx.compose.runtime.f r15 = r28.i()
                boolean r15 = r15 instanceof androidx.compose.runtime.f
                if (r15 != 0) goto L_0x00ff
                androidx.compose.runtime.g.b()
            L_0x00ff:
                r28.C()
                boolean r15 = r28.e()
                if (r15 == 0) goto L_0x010c
                r1.F(r14)
                goto L_0x010f
            L_0x010c:
                r28.o()
            L_0x010f:
                androidx.compose.runtime.i r14 = androidx.compose.runtime.f3.a(r28)
                kotlin.jvm.functions.Function2 r15 = r13.c()
                androidx.compose.runtime.f3.b(r14, r5, r15)
                kotlin.jvm.functions.Function2 r5 = r13.e()
                androidx.compose.runtime.f3.b(r14, r10, r5)
                kotlin.jvm.functions.Function2 r5 = r13.b()
                boolean r10 = r14.e()
                if (r10 != 0) goto L_0x0139
                java.lang.Object r10 = r14.y()
                java.lang.Integer r15 = java.lang.Integer.valueOf(r8)
                boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r15)
                if (r10 != 0) goto L_0x0147
            L_0x0139:
                java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
                r14.p(r10)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r14.k(r8, r5)
            L_0x0147:
                kotlin.jvm.functions.Function2 r5 = r13.d()
                androidx.compose.runtime.f3.b(r14, r3, r5)
                androidx.compose.foundation.layout.d0 r3 = androidx.compose.foundation.layout.d0.f4498a
                r3 = 1353739126(0x50b06b76, float:2.367866E10)
                r1.P(r3)
                if (r2 == 0) goto L_0x017c
                float r3 = (float) r12
                float r3 = o0.i.g(r3)
                androidx.compose.ui.f r3 = androidx.compose.foundation.layout.SizeKt.l(r7, r3)
                float r4 = (float) r4
                float r4 = o0.i.g(r4)
                androidx.compose.ui.f r12 = androidx.compose.foundation.layout.SizeKt.e(r3, r4)
                int r3 = com.tn.lib.widget.R$color.brand
                long r13 = i0.b.a(r3, r1, r9)
                r16 = 2
                r17 = 0
                r15 = 0
                androidx.compose.ui.f r3 = androidx.compose.foundation.BackgroundKt.b(r12, r13, r15, r16, r17)
                androidx.compose.foundation.layout.BoxKt.a(r3, r1, r9)
            L_0x017c:
                r28.K()
                if (r2 == 0) goto L_0x0184
                int r2 = com.tn.lib.widget.R$color.brand
                goto L_0x0186
            L_0x0184:
                int r2 = com.transsion.home.R$color.rank_all_category_text
            L_0x0186:
                java.lang.String r3 = r6.getName()
                if (r3 != 0) goto L_0x018e
                java.lang.String r3 = ""
            L_0x018e:
                r22 = r3
                long r3 = i0.b.a(r2, r1, r9)
                r2 = 14
                long r5 = o0.x.c(r2)
                androidx.compose.ui.text.font.h$a r2 = androidx.compose.ui.text.font.h.f7774b
                androidx.compose.ui.text.font.s r9 = r2.b()
                androidx.compose.ui.text.font.p$a r2 = androidx.compose.ui.text.font.p.f7799b
                androidx.compose.ui.text.font.p r8 = r2.c()
                androidx.compose.ui.text.style.p$a r2 = androidx.compose.ui.text.style.p.f8092a
                int r16 = r2.b()
                r2 = 12
                float r2 = (float) r2
                float r2 = o0.i.g(r2)
                r10 = 2
                r12 = 0
                androidx.compose.ui.f r2 = androidx.compose.foundation.layout.PaddingKt.g(r7, r2, r12, r10, r11)
                r24 = 3504(0xdb0, float:4.91E-42)
                r25 = 116624(0x1c790, float:1.63425E-40)
                r7 = 0
                r10 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r17 = 1
                r18 = 2
                r19 = 0
                r20 = 0
                r21 = 0
                r23 = 199728(0x30c30, float:2.79879E-40)
                r1 = r22
                r22 = r28
                androidx.compose.material3.TextKt.a(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r28.r()
                boolean r1 = androidx.compose.runtime.k.H()
                if (r1 == 0) goto L_0x01e5
                androidx.compose.runtime.k.P()
            L_0x01e5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.rank.RankAllFragment.b.b(androidx.compose.foundation.lazy.b, androidx.compose.runtime.i, int):void");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((androidx.compose.foundation.lazy.b) obj, (i) obj2, ((Number) obj3).intValue());
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    static final class c implements Function2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RankAllFragment f54325a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RankAllData f54326b;

        c(RankAllFragment rankAllFragment, RankAllData rankAllData) {
            this.f54325a = rankAllFragment;
            this.f54326b = rankAllData;
        }

        public final void a(i iVar, int i11) {
            String str;
            String str2;
            List list;
            List<CategoryType> categoryList;
            if ((i11 & 3) != 2 || !iVar.h()) {
                if (k.H()) {
                    k.Q(45154986, i11, -1, "com.transsion.home.fragment.rank.RankAllFragment.initView.<anonymous>.<anonymous> (RankAllFragment.kt:134)");
                }
                Bundle arguments = this.f54325a.getArguments();
                String str3 = null;
                if (arguments != null) {
                    str = arguments.getString("defaultCategory");
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0) {
                    RankAllData rankAllData = this.f54326b;
                    if (rankAllData != null) {
                        str2 = rankAllData.getCurrentCategoryType();
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = str;
                }
                if (str != null && str.length() != 0) {
                    RankAllData rankAllData2 = this.f54326b;
                    if (rankAllData2 != null && (categoryList = rankAllData2.getCategoryList()) != null) {
                        Iterable iterable = categoryList;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it = iterable.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.c(((CategoryType) it.next()).getType(), str2)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    RankAllData rankAllData3 = this.f54326b;
                    if (rankAllData3 != null) {
                        str3 = rankAllData3.getCurrentCategoryType();
                    }
                    str2 = str3;
                }
                RankAllFragment rankAllFragment = this.f54325a;
                RankAllData rankAllData4 = this.f54326b;
                if (rankAllData4 == null || (list = rankAllData4.getCategoryList()) == null) {
                    list = new ArrayList();
                }
                rankAllFragment.i0(list, str2, iVar, 0);
                if (k.H()) {
                    k.P();
                    return;
                }
                return;
            }
            iVar.G();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((i) obj, ((Number) obj2).intValue());
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class d implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RankAllFragment f54327a;

        d(RankAllFragment rankAllFragment) {
            this.f54327a = rankAllFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            View q02;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f54327a.isResumed() && (q02 = this.f54327a.f54318d) != null && jg.c.i(q02)) {
                View q03 = this.f54327a.f54318d;
                if (q03 != null) {
                    jg.c.g(q03);
                }
                this.f54327a.lazyLoadData();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54328a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54328a = function1;
        }

        public final Function a() {
            return this.f54328a;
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
            this.f54328a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(RankAllFragment rankAllFragment, View view) {
        FragmentActivity activity = rankAllFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B0(RankAllFragment rankAllFragment, RankAllData rankAllData) {
        int i11;
        ComposeView composeView;
        List<Subject> subjects;
        if (rankAllFragment.f54317c) {
            RankListFragment rankListFragment = rankAllFragment.f54316b;
            if (rankListFragment != null) {
                rankListFragment.hideLoading();
            }
        } else {
            rankAllFragment.hideLoading();
        }
        if (rankAllData == null || (subjects = rankAllData.getSubjects()) == null) {
            i11 = 0;
        } else {
            i11 = subjects.size();
        }
        if (i11 <= 0) {
            rankAllFragment.E0();
            return Unit.f74408a;
        }
        if (!rankAllFragment.f54317c) {
            u uVar = (u) rankAllFragment.getMViewBinding();
            if (!(uVar == null || (composeView = uVar.f61549b) == null)) {
                composeView.setContent(androidx.compose.runtime.internal.b.b(45154986, true, new c(rankAllFragment, rankAllData)));
            }
            rankAllFragment.f54317c = true;
        }
        RankListFragment rankListFragment2 = rankAllFragment.f54316b;
        if (rankListFragment2 != null) {
            rankListFragment2.k0(rankAllData);
        }
        hj.b logViewConfig = rankAllFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        return Unit.f74408a;
    }

    private final void C0() {
        setNetListener(new d(this));
    }

    /* access modifiers changed from: private */
    public final void D0(CategoryType categoryType, int i11) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", "category_click");
        if (categoryType == null || (str = categoryType.getType()) == null) {
            str = "";
        }
        linkedHashMap.put("category", str);
        linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        hj.i.f61672a.p(getPageName(), linkedHashMap);
    }

    private final void E0() {
        new Handler(Looper.getMainLooper()).postDelayed(new e(this), 200);
    }

    /* access modifiers changed from: private */
    public static final void F0(RankAllFragment rankAllFragment) {
        View view;
        FrameLayout frameLayout;
        if (!rankAllFragment.isDetached() && rankAllFragment.isAdded() && rankAllFragment.getContext() != null) {
            if (m.f34545a.e()) {
                view = rankAllFragment.v0();
            } else {
                view = rankAllFragment.getNoNetworkView();
            }
            if (rankAllFragment.f54317c) {
                RankListFragment rankListFragment = rankAllFragment.f54316b;
                if (rankListFragment != null) {
                    rankListFragment.j0(view);
                }
            } else {
                u uVar = (u) rankAllFragment.getMViewBinding();
                if (!(uVar == null || (frameLayout = uVar.f61550c) == null)) {
                    frameLayout.removeAllViews();
                    frameLayout.addView(view);
                    frameLayout.setVisibility(0);
                }
            }
            rankAllFragment.f54318d = view;
        }
    }

    private final View getNoNetworkView() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(requireContext);
        noNetworkBigView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        noNetworkBigView.retry(new f(noNetworkBigView, this));
        noNetworkBigView.goToSetting(new g(this));
        r.a(getPageName());
        return noNetworkBigView;
    }

    private final String getPageName() {
        return "rank_all_page";
    }

    /* access modifiers changed from: private */
    public static final String j0(i1 i1Var) {
        return (String) i1Var.getValue();
    }

    /* access modifiers changed from: private */
    public static final void k0(i1 i1Var, String str) {
        i1Var.setValue(str);
    }

    /* access modifiers changed from: private */
    public static final Unit l0(List list, RankAllFragment rankAllFragment, i1 i1Var, androidx.compose.foundation.lazy.u uVar) {
        Intrinsics.h(uVar, "$this$LazyColumn");
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            CategoryType categoryType = (CategoryType) next;
            String type = categoryType.getType();
            t.a(uVar, type + i11, (Object) null, androidx.compose.runtime.internal.b.b(-1073765077, true, new b(categoryType, rankAllFragment, i11, i1Var)), 2, (Object) null);
            i11 = i12;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(RankAllFragment rankAllFragment, List list, String str, int i11, i iVar, int i12) {
        rankAllFragment.i0(list, str, iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    private final View v0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(3, 1, false, "", "");
        stateView.retry(new h(this));
        return stateView;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(RankAllFragment rankAllFragment) {
        rankAllFragment.lazyLoadData();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(NoNetworkBigView noNetworkBigView, RankAllFragment rankAllFragment) {
        jg.c.g(noNetworkBigView);
        rankAllFragment.lazyLoadData();
        r.b(rankAllFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(RankAllFragment rankAllFragment) {
        r.c(rankAllFragment.getPageName());
        return Unit.f74408a;
    }

    public void hideLoading() {
        ConstraintLayout constraintLayout;
        u uVar = (u) getMViewBinding();
        if (uVar != null && (constraintLayout = uVar.f61551d) != null) {
            jg.c.h(constraintLayout);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i0(java.util.List r19, java.lang.String r20, androidx.compose.runtime.i r21, int r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r22
            java.lang.String r4 = "items"
            kotlin.jvm.internal.Intrinsics.h(r1, r4)
            r4 = -1793930920(0xffffffff9512c958, float:-2.9643297E-26)
            r5 = r21
            androidx.compose.runtime.i r15 = r5.g(r4)
            r5 = r3 & 6
            r6 = 2
            if (r5 != 0) goto L_0x0026
            boolean r5 = r15.A(r1)
            if (r5 == 0) goto L_0x0023
            r5 = 4
            goto L_0x0024
        L_0x0023:
            r5 = r6
        L_0x0024:
            r5 = r5 | r3
            goto L_0x0027
        L_0x0026:
            r5 = r3
        L_0x0027:
            r7 = r3 & 48
            if (r7 != 0) goto L_0x0037
            boolean r7 = r15.O(r2)
            if (r7 == 0) goto L_0x0034
            r7 = 32
            goto L_0x0036
        L_0x0034:
            r7 = 16
        L_0x0036:
            r5 = r5 | r7
        L_0x0037:
            r7 = r3 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L_0x0047
            boolean r7 = r15.A(r0)
            if (r7 == 0) goto L_0x0044
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0046
        L_0x0044:
            r7 = 128(0x80, float:1.8E-43)
        L_0x0046:
            r5 = r5 | r7
        L_0x0047:
            r7 = r5 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L_0x005b
            boolean r7 = r15.h()
            if (r7 != 0) goto L_0x0054
            goto L_0x005b
        L_0x0054:
            r15.G()
            r17 = r15
            goto L_0x00e1
        L_0x005b:
            boolean r7 = androidx.compose.runtime.k.H()
            if (r7 == 0) goto L_0x0067
            r7 = -1
            java.lang.String r8 = "com.transsion.home.fragment.rank.RankAllFragment.SetRankCategoryUI (RankAllFragment.kt:276)"
            androidx.compose.runtime.k.Q(r4, r5, r7, r8)
        L_0x0067:
            r4 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r15.P(r4)
            java.lang.Object r4 = r15.y()
            androidx.compose.runtime.i$a r5 = androidx.compose.runtime.i.f5385a
            java.lang.Object r7 = r5.a()
            if (r4 != r7) goto L_0x0081
            r4 = 0
            androidx.compose.runtime.i1 r4 = androidx.compose.runtime.u2.c(r2, r4, r6, r4)
            r15.p(r4)
        L_0x0081:
            androidx.compose.runtime.i1 r4 = (androidx.compose.runtime.i1) r4
            r15.K()
            androidx.compose.ui.f$a r6 = androidx.compose.ui.f.f5827a
            int r7 = com.transsion.home.R$color.rank_all_category_background
            r8 = 0
            long r7 = i0.b.a(r7, r15, r8)
            r10 = 2
            r11 = 0
            r9 = 0
            androidx.compose.ui.f r6 = androidx.compose.foundation.BackgroundKt.b(r6, r7, r9, r10, r11)
            r7 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
            r15.P(r7)
            boolean r7 = r15.A(r1)
            boolean r8 = r15.A(r0)
            r7 = r7 | r8
            java.lang.Object r8 = r15.y()
            if (r7 != 0) goto L_0x00b1
            java.lang.Object r5 = r5.a()
            if (r8 != r5) goto L_0x00b9
        L_0x00b1:
            com.transsion.home.fragment.rank.c r8 = new com.transsion.home.fragment.rank.c
            r8.<init>(r1, r0, r4)
            r15.p(r8)
        L_0x00b9:
            r13 = r8
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r15.K()
            r4 = 0
            r16 = 254(0xfe, float:3.56E-43)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r14
            r14 = r15
            r17 = r15
            r15 = r4
            androidx.compose.foundation.lazy.LazyDslKt.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r4 = androidx.compose.runtime.k.H()
            if (r4 == 0) goto L_0x00e1
            androidx.compose.runtime.k.P()
        L_0x00e1:
            androidx.compose.runtime.g2 r4 = r17.j()
            if (r4 == 0) goto L_0x00ef
            com.transsion.home.fragment.rank.d r5 = new com.transsion.home.fragment.rank.d
            r5.<init>(r0, r1, r2, r3)
            r4.a(r5)
        L_0x00ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.rank.RankAllFragment.i0(java.util.List, java.lang.String, androidx.compose.runtime.i, int):void");
    }

    public void initView(View view, Bundle bundle) {
        b0 j11;
        TitleLayout titleLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (titleLayout = uVar.f61552e) == null)) {
            titleLayout.setLeftOnclick(new a(this));
            String string = getString(R$string.str_ranking);
            Intrinsics.g(string, "getString(...)");
            titleLayout.setTitleText(string);
            h hVar = h.f34729a;
            Context context = titleLayout.getContext();
            Intrinsics.g(context, "getContext(...)");
            titleLayout.setPadding(0, hVar.d(context), 0, 0);
        }
        RankAllViewModel rankAllViewModel = this.f54315a;
        if (!(rankAllViewModel == null || (j11 = rankAllViewModel.j()) == null)) {
            j11.j(this, new e(new b(this)));
        }
        Fragment j02 = getChildFragmentManager().j0(R$id.rank_all_category_item_fragment);
        Intrinsics.f(j02, "null cannot be cast to non-null type com.transsion.home.fragment.rank.RankListFragment");
        this.f54316b = (RankListFragment) j02;
        C0();
    }

    public void lazyLoadData() {
        int i11;
        String str;
        if (this.f54317c) {
            RankListFragment rankListFragment = this.f54316b;
            if (rankListFragment != null) {
                rankListFragment.startLoading();
            }
        } else {
            startLoading();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tabId");
        } else {
            i11 = 0;
        }
        this.f54319e = i11;
        Bundle arguments2 = getArguments();
        String str2 = null;
        if (arguments2 != null) {
            str = arguments2.getString("rankingListId");
        } else {
            str = null;
        }
        this.f54320f = str;
        RankAllViewModel rankAllViewModel = this.f54315a;
        if (rankAllViewModel != null) {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                str2 = arguments3.getString("category");
            }
            rankAllViewModel.k(str2, this.f54319e, this.f54320f);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void startLoading() {
        FrameLayout frameLayout;
        ConstraintLayout constraintLayout;
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (constraintLayout = uVar.f61551d) == null)) {
            jg.c.k(constraintLayout);
        }
        u uVar2 = (u) getMViewBinding();
        if (uVar2 != null && (frameLayout = uVar2.f61550c) != null) {
            jg.c.g(frameLayout);
        }
    }

    /* renamed from: z0 */
    public u getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f54315a = (RankAllViewModel) new v0((y0) activity).a(RankAllViewModel.class);
        }
        u c11 = u.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
