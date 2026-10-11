package com.transsion.rewardscenter.task.ad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final MemberTaskAdHelper f59956e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f59957f;

    /* renamed from: g  reason: collision with root package name */
    private int f59958g;

    /* renamed from: h  reason: collision with root package name */
    private int f59959h;

    /* renamed from: i  reason: collision with root package name */
    private int f59960i;

    /* renamed from: j  reason: collision with root package name */
    private final int f59961j = AdTaskType.REGULAR_AD.getValue();

    /* renamed from: k  reason: collision with root package name */
    private final int f59962k = R$layout.member_task_regular_item_layout;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59963a;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.rewardscenter.task.ad.AdTaskState[] r0 = com.transsion.rewardscenter.task.ad.AdTaskState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.DOWNLOADING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.INSTALLED     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.PLAYED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.COMPLETED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.NORMAL     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.PLAYING     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f59963a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.m.a.<clinit>():void");
        }
    }

    public m(MemberTaskAdHelper memberTaskAdHelper) {
        this.f59956e = memberTaskAdHelper;
    }

    private final void C(v.a aVar) {
        NativeWrapperAdView h11 = aVar.h();
        if (h11 != null) {
            NativeWrapperAdView.simulatingClick$default(h11, aVar.c(), (r) null, aVar.j(), 2, (Object) null);
        }
    }

    private final void D(v.a aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "member_ad_task_regular");
        hashMap.put("ad_state", aVar.e().name());
        hashMap.put("pull_new", String.valueOf(aVar.k()));
        i.f61672a.p("MemberAdTask", hashMap);
    }

    private final void E() {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "member_ad_task_regular");
        i.f61672a.D("MemberAdTask", hashMap);
    }

    private final void F(BaseViewHolder baseViewHolder, v.a aVar) {
        ViewGroup viewGroup;
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R$id.ad_container);
        MemberTaskAdHelper memberTaskAdHelper = this.f59956e;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.Q(aVar);
        }
        NativeWrapperAdView h11 = aVar.h();
        if (h11 != null) {
            ViewParent parent = h11.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(h11);
            }
            frameLayout.removeAllViews();
            frameLayout.addView(h11);
        }
    }

    private final void G(v.a aVar) {
        u.f59977a.v(aVar.i(), aVar.e());
    }

    private final void H(BaseViewHolder baseViewHolder, v.a aVar, boolean z10) {
        String str;
        TextView textView = (TextView) baseViewHolder.getView(R$id.btn_action);
        int i11 = a.f59963a[aVar.e().ordinal()];
        if (i11 == 1) {
            textView.setText("Downloading...");
            textView.setTextColor(this.f59959h);
        } else if (i11 == 2 || i11 == 3) {
            textView.setText("Claim");
            textView.setTextColor(this.f59958g);
        } else if (i11 != 4) {
            if (z10) {
                str = "Install";
            } else {
                str = "Open";
            }
            textView.setText(str);
            textView.setTextColor(this.f59958g);
        } else {
            textView.setText("Completed");
            textView.setTextColor(this.f59960i);
        }
    }

    static /* synthetic */ void I(m mVar, BaseViewHolder baseViewHolder, v.a aVar, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        mVar.H(baseViewHolder, aVar, z10);
    }

    private final void J(BaseViewHolder baseViewHolder, v.a aVar, boolean z10) {
        c.c((TextView) baseViewHolder.getView(R$id.btn_action), 0, new j(this, aVar, z10, baseViewHolder), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit K(m mVar, v.a aVar, boolean z10, BaseViewHolder baseViewHolder, View view) {
        Intrinsics.h(view, "it");
        mVar.D(aVar);
        int i11 = a.f59963a[aVar.e().ordinal()];
        if (i11 == 2) {
            MemberTaskAdHelper memberTaskAdHelper = mVar.f59956e;
            if (memberTaskAdHelper != null) {
                memberTaskAdHelper.z(aVar, new k(aVar, mVar, baseViewHolder));
            }
        } else if (i11 == 3) {
            MemberTaskAdHelper memberTaskAdHelper2 = mVar.f59956e;
            if (memberTaskAdHelper2 != null) {
                memberTaskAdHelper2.z(aVar, new l(aVar, mVar, baseViewHolder));
            }
        } else if (i11 == 5) {
            if (z10) {
                aVar.m(AdTaskState.DOWNLOADING);
                aVar.o(System.currentTimeMillis());
            } else {
                aVar.m(AdTaskState.PLAYING);
            }
            I(mVar, baseViewHolder, aVar, false, 4, (Object) null);
            mVar.G(aVar);
            mVar.C(aVar);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L(v.a aVar, m mVar, BaseViewHolder baseViewHolder) {
        aVar.m(AdTaskState.COMPLETED);
        I(mVar, baseViewHolder, aVar, false, 4, (Object) null);
        mVar.G(aVar);
        mVar.f59956e.y(aVar.i(), Integer.valueOf(mVar.f59956e.q(aVar.c().getSceneId())));
        u.f59977a.q(aVar);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M(v.a aVar, m mVar, BaseViewHolder baseViewHolder) {
        aVar.m(AdTaskState.COMPLETED);
        I(mVar, baseViewHolder, aVar, false, 4, (Object) null);
        mVar.G(aVar);
        return Unit.f74408a;
    }

    private final void N(BaseViewHolder baseViewHolder, boolean z10) {
        TextView textView = (TextView) baseViewHolder.getView(R$id.member_point);
        Integer num = null;
        if (z10) {
            MemberTaskItem h11 = u.f59977a.h();
            if (h11 != null) {
                num = h11.getRewardAmount();
            }
            textView.setText("+" + num + " points");
            return;
        }
        MemberTaskItem g11 = u.f59977a.g();
        if (g11 != null) {
            num = g11.getRewardAmount();
        }
        textView.setText("+" + num + " points");
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, v vVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(vVar, WebConstants.FIELD_ITEM);
        if (vVar instanceof v.a) {
            v.a aVar = (v.a) vVar;
            F(baseViewHolder, aVar);
            boolean k11 = aVar.k();
            N(baseViewHolder, k11);
            if (!k11 && aVar.e() == AdTaskState.COMPLETED) {
                aVar.m(AdTaskState.NORMAL);
            }
            H(baseViewHolder, aVar, k11);
            J(baseViewHolder, aVar, k11);
            if (!this.f59957f) {
                this.f59957f = true;
                E();
            }
        }
    }

    public int l() {
        return this.f59961j;
    }

    public int m() {
        return this.f59962k;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(m(), viewGroup, false);
        this.f59958g = b.getColor(viewGroup.getContext(), R$color.white);
        this.f59959h = b.getColor(viewGroup.getContext(), R$color.white_50);
        this.f59960i = b.getColor(viewGroup.getContext(), R$color.white_40);
        Intrinsics.e(inflate);
        return new BaseViewHolder(inflate);
    }
}
