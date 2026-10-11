package com.transsion.room.sub.adapter.subscription;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import com.transsion.room.sub.bean.subscription.UserItemFollowings;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001e\u001fB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/transsion/room/sub/adapter/subscription/s;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/room/sub/bean/subscription/UserInfoFollowings;", "Lr6/i;", "", "data", "Lsj/b;", "exposureHelper", "", "showNumberTh", "<init>", "(Ljava/util/List;Lsj/b;Z)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/transsion/room/sub/adapter/subscription/b;", "itemClickListener", "", "Q1", "(Lcom/transsion/room/sub/adapter/subscription/b;)V", "G", "Lsj/b;", "H", "Z", "I", "Lcom/transsion/room/sub/adapter/subscription/b;", "clickListener", "J", "a", "b", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class s extends BaseProviderMultiAdapter<UserInfoFollowings> implements i {
    public static final a J = new a((DefaultConstructorMarker) null);
    private static final String K = "FollowingsFeedAdapter";
    public static final int L = 1;
    private final sj.b G;
    private final boolean H;
    private b I;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final sj.b f60555e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f60556f;

        /* renamed from: g  reason: collision with root package name */
        private b f60557g;

        public b(sj.b bVar, boolean z10) {
            this.f60555e = bVar;
            this.f60556f = z10;
        }

        /* access modifiers changed from: private */
        public static final void B(b bVar, UserInfoFollowings userInfoFollowings, View view) {
            String str;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            b bVar2 = bVar.f60557g;
            if (bVar2 != null) {
                UserItemFollowings userInfo = userInfoFollowings.getUserInfo();
                if (userInfo != null) {
                    str = userInfo.getUserId();
                } else {
                    str = null;
                }
                bVar2.b(str);
            }
        }

        /* access modifiers changed from: private */
        public static final void C(b bVar, UserInfoFollowings userInfoFollowings, View view) {
            String str;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            b bVar2 = bVar.f60557g;
            if (bVar2 != null) {
                UserItemFollowings userInfo = userInfoFollowings.getUserInfo();
                if (userInfo != null) {
                    str = userInfo.getUserId();
                } else {
                    str = null;
                }
                bVar2.b(str);
            }
        }

        /* renamed from: A */
        public void b(BaseViewHolder baseViewHolder, UserInfoFollowings userInfoFollowings) {
            String str;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(userInfoFollowings, "userItem");
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_avatar);
            String str2 = null;
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                UserItemFollowings userInfo = userInfoFollowings.getUserInfo();
                if (userInfo != null) {
                    str = userInfo.getAvatar();
                } else {
                    str = null;
                }
                m11.g(str).d(shapeableImageView);
                shapeableImageView.setOnClickListener(new t(this, userInfoFollowings));
            }
            a.C0299a.f(lg.a.f27369a, s.K, "tv_name " + userInfoFollowings, false, 4, (Object) null);
            LinearLayout linearLayout = (LinearLayout) baseViewHolder.getViewOrNull(R$id.container);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new u(this, userInfoFollowings));
            }
            int i11 = R$id.tv_name;
            UserItemFollowings userInfo2 = userInfoFollowings.getUserInfo();
            if (userInfo2 != null) {
                str2 = userInfo2.getNickname();
            }
            baseViewHolder.setText(i11, (CharSequence) str2);
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.tv_name);
            if (textView != null) {
                textView.setVisibility(0);
            }
            GradientTextView gradientTextView = (GradientTextView) baseViewHolder.getViewOrNull(R$id.tv_new_video);
            if (gradientTextView == null) {
                return;
            }
            if (userInfoFollowings.getHasUnread()) {
                gradientTextView.setVisibility(0);
            } else {
                gradientTextView.setVisibility(8);
            }
        }

        public final void D(b bVar) {
            this.f60557g = bVar;
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.item_subscription_list;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(List list, sj.b bVar, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bVar, (i11 & 4) != 0 ? false : z10);
    }

    /* access modifiers changed from: protected */
    public int N1(List<UserInfoFollowings> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public final void Q1(b bVar) {
        this.I = bVar;
        b bVar2 = new b(this.G, this.H);
        bVar2.D(this.I);
        F1(bVar2);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(List<UserInfoFollowings> list, sj.b bVar, boolean z10) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        this.H = z10;
    }
}
