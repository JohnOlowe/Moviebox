package com.transsion.home.adapter.trending.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TeamInfo;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.usercenter.R$string;
import com.transsion.web.api.WebConstants;
import ej.f;
import il.b;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002*+B)\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010!R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010!¨\u0006,"}, d2 = {"Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/LiveListItem;", "Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter$SportLiveViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;IZ)V", "item", "position", "", "G1", "(Lcom/transsion/home/bean/LiveListItem;Lcom/transsion/home/bean/OperateItem;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "C1", "(Landroid/view/ViewGroup;I)Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter$SportLiveViewHolder;", "holder", "B1", "(Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter$SportLiveViewHolder;Lcom/transsion/home/bean/LiveListItem;)V", "F1", "(Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter$SportLiveViewHolder;)V", "E1", "D1", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "Z", "itemWidth", "J", "itemHeight", "K", "teamImageSize", "L", "a", "SportLiveViewHolder", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SportLiveAdapter extends BaseQuickAdapter {
    public static final a L = new a((DefaultConstructorMarker) null);
    public static final int M = 8;
    public static final String N = "MatchNotStart";
    public static final String O = "MatchIng";
    public static final String P = "MatchEnded";
    private final OperateItem F;
    private final int G;
    private final boolean H;
    private final int I;
    private final int J;
    private final int K;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/home/adapter/trending/adapter/SportLiveAdapter$SportLiveViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/view/View;", "rootView", "<init>", "(Landroid/view/View;)V", "", "timestamp", "", "g", "(J)Ljava/lang/String;", "Lcom/transsion/home/bean/LiveListItem;", "item", "", "j", "(Lcom/transsion/home/bean/LiveListItem;)V", "i", "()V", "h", "a", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "Lkotlinx/coroutines/t1;", "b", "Lkotlinx/coroutines/t1;", "job", "c", "Lcom/transsion/home/bean/LiveListItem;", "info", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class SportLiveViewHolder extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final View f53789a;

        /* renamed from: b  reason: collision with root package name */
        private t1 f53790b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public LiveListItem f53791c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public SportLiveViewHolder(View view) {
            super(view);
            Intrinsics.h(view, "rootView");
            this.f53789a = view;
        }

        private final String g(long j11) {
            int i11;
            int p11 = TimeUtilKt.p(j11);
            if (p11 == 0) {
                long currentTimeMillis = j11 - System.currentTimeMillis();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(" · HH:mm:ss");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0:00"));
                i();
                String format = simpleDateFormat.format(Long.valueOf(currentTimeMillis));
                Intrinsics.g(format, "format(...)");
                return format;
            } else if (p11 < 0) {
                return "";
            } else {
                Resources resources = this.f53789a.getContext().getResources();
                if (p11 == 1) {
                    i11 = R$string.user_day_left;
                } else {
                    i11 = R$string.user_days_left;
                }
                String string = resources.getString(i11, new Object[]{Integer.valueOf(p11)});
                return " · " + string;
            }
        }

        public final void h() {
            t1 t1Var = this.f53790b;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f53790b = null;
        }

        public final void i() {
            String str;
            u uVar;
            LiveListItem liveListItem = this.f53791c;
            if (liveListItem != null) {
                if (liveListItem != null) {
                    str = liveListItem.getStatus();
                } else {
                    str = null;
                }
                if (!Intrinsics.c(str, SportLiveAdapter.O)) {
                    t1 t1Var = this.f53790b;
                    if (t1Var != null) {
                        t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
                    }
                    Context context = this.itemView.getContext();
                    if (context instanceof u) {
                        uVar = (u) context;
                    } else {
                        uVar = null;
                    }
                    if (uVar != null) {
                        this.f53790b = k.d(v.a(uVar), (CoroutineContext) null, (CoroutineStart) null, new SportLiveAdapter$SportLiveViewHolder$startCutDown$1(uVar, this, (Continuation<? super SportLiveAdapter$SportLiveViewHolder$startCutDown$1>) null), 3, (Object) null);
                    }
                }
            }
        }

        public final void j(LiveListItem liveListItem) {
            long j11;
            if (liveListItem != null) {
                this.f53791c = liveListItem;
                Long startTime = liveListItem.getStartTime();
                if (startTime != null) {
                    j11 = startTime.longValue();
                } else {
                    j11 = 0;
                }
                TextView textView = (TextView) getView(R$id.main_op_sport_live_status_text);
                c.k(textView);
                long currentTimeMillis = j11 - System.currentTimeMillis();
                if (liveListItem.getStartTime() == null || currentTimeMillis > 0) {
                    liveListItem.setStatus(SportLiveAdapter.N);
                } else {
                    liveListItem.setStatus(SportLiveAdapter.O);
                }
                String status = liveListItem.getStatus();
                if (Intrinsics.c(status, SportLiveAdapter.N)) {
                    textView.setText(this.f53789a.getContext().getString(com.transsion.home.R$string.sport_live_upcoming) + g(j11));
                    textView.setBackgroundResource(R$drawable.bg_corner_tips_rectangle_2);
                } else if (Intrinsics.c(status, SportLiveAdapter.O)) {
                    textView.setText("");
                    textView.setBackgroundResource(R$mipmap.ic_op_sport_live_status);
                } else {
                    c.h(textView);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SportLiveAdapter(int i11, OperateItem operateItem, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_main_operation_sport_live : i11, operateItem, i12, z10);
    }

    private final void G1(LiveListItem liveListItem, OperateItem operateItem, int i11) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_sport_live_item");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.G));
        b.a(operateItem, hashMap);
        String matchId = liveListItem.getMatchId();
        String str = "";
        if (matchId == null) {
            matchId = str;
        }
        hashMap.put("match_id", matchId);
        String status = liveListItem.getStatus();
        if (status == null) {
            status = str;
        }
        hashMap.put("match_status", status);
        String ops = liveListItem.getOps();
        if (ops != null) {
            str = ops;
        }
        hashMap.put("ops", str);
        com.transsion.baselib.helper.a.f52514a.a(SubTabFragment.f54435u.a(this.G), hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(SportLiveViewHolder sportLiveViewHolder, LiveListItem liveListItem) {
        String str;
        String str2;
        String avatar;
        String str3;
        String str4;
        Intrinsics.h(sportLiveViewHolder, "holder");
        Intrinsics.h(liveListItem, WebConstants.FIELD_ITEM);
        z(sportLiveViewHolder, getItemViewType(sportLiveViewHolder.getBindingAdapterPosition()));
        ShapeableImageView shapeableImageView = (ShapeableImageView) sportLiveViewHolder.getViewOrNull(R$id.main_op_sport_live_image);
        String str5 = "";
        if (shapeableImageView != null) {
            f.a aVar = f.f61182a;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            Image image = liveListItem.getImage();
            if (image == null || (str3 = image.getUrl()) == null) {
                str3 = str5;
            }
            f.b c11 = m11.g(str3).m(this.I).c(this.J);
            Image image2 = liveListItem.getImage();
            if (image2 == null || (str4 = image2.getThumbnail()) == null) {
                str4 = str5;
            }
            c11.l(str4).d(shapeableImageView);
        }
        sportLiveViewHolder.j(liveListItem);
        f.a aVar2 = f.f61182a;
        f.b m12 = aVar2.m(getContext());
        TeamInfo team1 = liveListItem.getTeam1();
        if (team1 == null || (str = team1.getAvatar()) == null) {
            str = str5;
        }
        m12.g(str).i(R$mipmap.ic_op_live_default).m(this.K).c(this.K).d((ImageView) sportLiveViewHolder.getView(R$id.main_op_sport_live_team1_image));
        f.b m13 = aVar2.m(getContext());
        TeamInfo team2 = liveListItem.getTeam2();
        if (!(team2 == null || (avatar = team2.getAvatar()) == null)) {
            str5 = avatar;
        }
        m13.g(str5).i(R$mipmap.ic_op_live_default).m(this.K).c(this.K).d((ImageView) sportLiveViewHolder.getView(R$id.main_op_sport_live_team2_image));
        int i11 = R$id.main_op_sport_live_team1;
        TeamInfo team12 = liveListItem.getTeam1();
        String str6 = null;
        if (team12 != null) {
            str2 = team12.getName();
        } else {
            str2 = null;
        }
        sportLiveViewHolder.setText(i11, (CharSequence) str2);
        int i12 = R$id.main_op_sport_live_team2;
        TeamInfo team22 = liveListItem.getTeam2();
        if (team22 != null) {
            str6 = team22.getName();
        }
        sportLiveViewHolder.setText(i12, (CharSequence) str6);
        G1(liveListItem, this.F, sportLiveViewHolder.getBindingAdapterPosition());
    }

    /* renamed from: C1 */
    public SportLiveViewHolder z0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_main_operation_sport_live, viewGroup, false);
        Intrinsics.g(inflate, "inflate(...)");
        SportLiveViewHolder sportLiveViewHolder = new SportLiveViewHolder(inflate);
        ShapeableImageView shapeableImageView = (ShapeableImageView) sportLiveViewHolder.getViewOrNull(R$id.main_op_sport_live_image);
        if (shapeableImageView != null) {
            shapeableImageView.getLayoutParams().width = this.I;
            shapeableImageView.getLayoutParams().height = this.J;
        }
        return sportLiveViewHolder;
    }

    /* renamed from: D1 */
    public void onViewAttachedToWindow(SportLiveViewHolder sportLiveViewHolder) {
        Intrinsics.h(sportLiveViewHolder, "holder");
        super.onViewAttachedToWindow(sportLiveViewHolder);
        sportLiveViewHolder.i();
    }

    /* renamed from: E1 */
    public void onViewDetachedFromWindow(SportLiveViewHolder sportLiveViewHolder) {
        Intrinsics.h(sportLiveViewHolder, "holder");
        super.onViewDetachedFromWindow(sportLiveViewHolder);
        sportLiveViewHolder.h();
    }

    /* renamed from: F1 */
    public void onViewRecycled(SportLiveViewHolder sportLiveViewHolder) {
        Intrinsics.h(sportLiveViewHolder, "holder");
        super.onViewRecycled(sportLiveViewHolder);
        sportLiveViewHolder.h();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SportLiveAdapter(int i11, OperateItem operateItem, int i12, boolean z10) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        int i13 = 2;
        this.F = operateItem;
        this.G = i12;
        this.H = z10;
        this.K = a0.a(30.0f);
        i13 = z10 ? 3 : i13;
        int a11 = a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i13 * 8)) - 24)) * 1.0f) / ((float) i13));
        this.I = a11;
        this.J = (int) (((double) a11) * 0.56d);
    }
}
