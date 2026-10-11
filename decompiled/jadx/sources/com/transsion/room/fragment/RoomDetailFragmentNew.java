package com.transsion.room.fragment;

import ab.n;
import ak.k;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import aq.h;
import bq.o;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLLinearLayout;
import com.therouter.TheRouter;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.expand.ExpandView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.baseui.widget.PileLayout;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.room.R$color;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import f.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b:09H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bC\u0010DJ-\u0010I\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020=2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000309H\u0016¢\u0006\u0004\bI\u0010JR\u001f\u0010M\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b:098\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010T\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u0014\u0010V\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010OR\u0014\u0010X\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010OR\u0014\u0010Z\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010OR\u0014\u0010\\\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010OR\u0014\u0010^\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010OR\u0018\u0010a\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010g\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u001d\u0010z\u001a\u0004\u0018\u00010u8BX\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR#\u0010\u0001\u001a\u0010\u0012\f\u0012\n }*\u0004\u0018\u00010|0|0{8\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010R\"\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010w\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/room/fragment/RoomDetailFragmentNew;", "Lcom/transsion/room/fragment/RoomBaseFragment;", "Lbq/o;", "", "<init>", "()V", "", "j1", "h1", "Landroid/content/Context;", "context", "p1", "(Landroid/content/Context;)V", "S0", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "roomItem", "q1", "(Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "d1", "e1", "m1", "l1", "checkToShowEmptyView", "", "collapsePercentage", "Q0", "(Landroid/content/Context;F)V", "", "checkLogin", "()Z", "Landroid/view/LayoutInflater;", "inflater", "T0", "(Landroid/view/LayoutInflater;)Lbq/o;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "initViewData", "initViewModel", "Lcom/transsion/publish/bean/PublishResult;", "eventBean", "n1", "(Lcom/transsion/publish/bean/PublishResult;)V", "initListener", "retryLoadData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "u0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "y0", "()Ljava/util/List;", "", "position", "Landroidx/fragment/app/Fragment;", "m0", "(I)Landroidx/fragment/app/Fragment;", "k1", "v0", "(I)V", "Lcom/transsion/room/view/RoomHomeTabTitleView;", "tabView", "index", "tabList", "x0", "(Lcom/transsion/room/view/RoomHomeTabTitleView;ILjava/util/List;)V", "g", "Ljava/util/List;", "mTabs", "h", "I", "dp22", "i", "initialRoomCoverSize", "j", "finalRoomCoverSize", "k", "finalRoomHeaderSize", "l", "finalMarginStart", "m", "initialMarginStart", "n", "finalMarginTop", "o", "initialMarginTop", "p", "Ljava/lang/String;", "mGroupId", "q", "Z", "mIsNeedStartRoomHome", "r", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "mRoomDetailItem", "Lcom/transsion/share/share/ShareDialogFragment;", "s", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "t", "Lcom/transsion/publish/bean/PublishResult;", "u", "Landroid/view/View;", "mLoadingView", "Lab/n;", "v", "Lab/n;", "mMemberAvatarShapeModel", "Lcom/transsnet/loginapi/ILoginApi;", "w", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "x", "Landroidx/activity/result/b;", "mLoginLaunch", "Lcom/transsion/publish/api/IPublishApi;", "y", "R0", "()Lcom/transsion/publish/api/IPublishApi;", "mPublishedApi", "z", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomDetailFragmentNew extends RoomBaseFragment<o, String> {

    /* renamed from: z  reason: collision with root package name */
    public static final a f60282z = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private final List f60283g = CollectionsKt.o(Utils.a().getString(R$string.Popular), Utils.a().getString(R$string.Newest));

    /* renamed from: h  reason: collision with root package name */
    private final int f60284h = dk.a.b(24);

    /* renamed from: i  reason: collision with root package name */
    private final int f60285i = dk.a.b(52);

    /* renamed from: j  reason: collision with root package name */
    private final int f60286j = dk.a.b(24);

    /* renamed from: k  reason: collision with root package name */
    private final int f60287k = dk.a.b(28);

    /* renamed from: l  reason: collision with root package name */
    private final int f60288l = dk.a.b(48);

    /* renamed from: m  reason: collision with root package name */
    private final int f60289m = dk.a.b(12);

    /* renamed from: n  reason: collision with root package name */
    private final int f60290n = dk.a.b(12);

    /* renamed from: o  reason: collision with root package name */
    private final int f60291o = dk.a.b(54);
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f60292p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f60293q;

    /* renamed from: r  reason: collision with root package name */
    private RoomItem f60294r;

    /* renamed from: s  reason: collision with root package name */
    private ShareDialogFragment f60295s;

    /* renamed from: t  reason: collision with root package name */
    private PublishResult f60296t;

    /* renamed from: u  reason: collision with root package name */
    private View f60297u;

    /* renamed from: v  reason: collision with root package name */
    private final n f60298v;

    /* renamed from: w  reason: collision with root package name */
    private final Lazy f60299w;

    /* renamed from: x  reason: collision with root package name */
    private final androidx.activity.result.b f60300x;

    /* renamed from: y  reason: collision with root package name */
    private final Lazy f60301y;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomDetailFragmentNew a(RoomItem roomItem, String str, boolean z10) {
            RoomDetailFragmentNew roomDetailFragmentNew = new RoomDetailFragmentNew();
            roomDetailFragmentNew.setArguments(androidx.core.os.d.b(TuplesKt.a(WebConstants.FIELD_ITEM, roomItem), TuplesKt.a("id", str), TuplesKt.a("need_start_room_home", Boolean.valueOf(z10))));
            return roomDetailFragmentNew;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomDetailFragmentNew f60302a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(RoomDetailFragmentNew roomDetailFragmentNew) {
            super(true);
            this.f60302a = roomDetailFragmentNew;
        }

        public void handleOnBackPressed() {
            this.f60302a.j1();
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60303a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60303a = function1;
        }

        public final Function a() {
            return this.f60303a;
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
            this.f60303a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomDetailFragmentNew f60304a;

        d(RoomDetailFragmentNew roomDetailFragmentNew) {
            this.f60304a = roomDetailFragmentNew;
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
            String O0;
            Intrinsics.h(str, "id");
            if (!com.transsion.baseui.util.c.f52699a.a(2, 2000) && (O0 = this.f60304a.f60292p) != null) {
                this.f60304a.p0().x(O0);
            }
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    public RoomDetailFragmentNew() {
        n m11 = n.a().q(0, 10.0f).p(n.f35878m).m();
        Intrinsics.g(m11, "build(...)");
        this.f60298v = m11;
        this.f60299w = LazyKt.b(new a0());
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new b0(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f60300x = registerForActivityResult;
        this.f60301y = LazyKt.b(new c0());
    }

    private final void Q0(Context context, float f11) {
        String str;
        int i11;
        ViewGroup.LayoutParams layoutParams;
        boolean z10;
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        boolean z11;
        RoomJoinAnimationView roomJoinAnimationView3;
        ExpandView expandView;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        int i12;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        View view;
        ConstraintLayout constraintLayout;
        FrameLayout frameLayout;
        ImageView imageView;
        RoomItem roomItem;
        Cover cover;
        String averageHueDark;
        String str2;
        Cover cover2;
        Cover cover3;
        int i13 = this.f60285i;
        float f12 = ((float) i13) - (((float) (i13 - this.f60286j)) * f11);
        float f13 = ((float) i13) - (((float) (i13 - this.f60287k)) * f11);
        int i14 = this.f60289m;
        float f14 = ((float) i14) - (((float) (i14 - this.f60288l)) * f11);
        int i15 = this.f60291o;
        float f15 = ((float) i15) - (((float) (i15 - this.f60290n)) * f11);
        RoomItem roomItem2 = this.f60294r;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (roomItem2 == null || (cover3 = roomItem2.getCover()) == null) {
            str = null;
        } else {
            str = cover3.getAverageHueDark();
        }
        int i16 = 0;
        boolean z12 = true;
        if (str == null || str.length() == 0 || (roomItem = this.f60294r) == null || (cover = roomItem.getCover()) == null || (averageHueDark = cover.getAverageHueDark()) == null || !StringsKt.W(averageHueDark, com.transsion.gslb.Utils.SEPARATOR, false, 2, (Object) null)) {
            i11 = context.getResources().getColor(R$color.post_detail_top_bg);
        } else {
            RoomItem roomItem3 = this.f60294r;
            if (roomItem3 == null || (cover2 = roomItem3.getCover()) == null) {
                str2 = null;
            } else {
                str2 = cover2.getAverageHueDark();
            }
            i11 = Color.parseColor(str2);
        }
        int a11 = i00.a.a(f11, i11, context.getResources().getColor(com.tn.lib.widget.R$color.bg_01));
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (imageView = oVar.f50568k) == null)) {
            imageView.setBackgroundColor(a11);
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (frameLayout = oVar2.f50562e) == null)) {
            frameLayout.setBackgroundColor(a11);
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (constraintLayout = oVar3.f50560c) == null)) {
            constraintLayout.setBackgroundColor(a11);
        }
        o oVar4 = (o) getMViewBinding();
        if (!(oVar4 == null || (view = oVar4.f50576s) == null)) {
            view.setBackgroundColor(a11);
        }
        o oVar5 = (o) getMViewBinding();
        if (oVar5 == null || (linearLayout2 = oVar5.f50569l) == null) {
            layoutParams = null;
        } else {
            layoutParams = linearLayout2.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart((int) f14);
        marginLayoutParams.topMargin = (int) f15;
        marginLayoutParams.height = (int) f13;
        o oVar6 = (o) getMViewBinding();
        if (!(oVar6 == null || (linearLayout = oVar6.f50569l) == null)) {
            linearLayout.setLayoutParams(marginLayoutParams);
        }
        o oVar7 = (o) getMViewBinding();
        if (!(oVar7 == null || (shapeableImageView2 = oVar7.f50566i) == null)) {
            layoutParams2 = shapeableImageView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int i17 = (int) f12;
        layoutParams2.width = i17;
        layoutParams2.height = i17;
        o oVar8 = (o) getMViewBinding();
        if (!(oVar8 == null || (shapeableImageView = oVar8.f50566i) == null)) {
            shapeableImageView.setLayoutParams(layoutParams2);
        }
        o oVar9 = (o) getMViewBinding();
        if (!(oVar9 == null || (appCompatTextView = oVar9.f50574q) == null)) {
            if (f11 > 0.9f) {
                i12 = 1;
            } else {
                i12 = 2;
            }
            appCompatTextView.setMaxLines(i12);
        }
        float f16 = f11 * ((float) 2);
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        o oVar10 = (o) getMViewBinding();
        if (!(oVar10 == null || (appCompatImageView = oVar10.f50567j) == null)) {
            appCompatImageView.setAlpha(((float) 1) - f16);
        }
        o oVar11 = (o) getMViewBinding();
        if (!(oVar11 == null || (expandView = oVar11.f50561d) == null)) {
            expandView.setAlpha(((float) 1) - f16);
        }
        o oVar12 = (o) getMViewBinding();
        if (!(oVar12 == null || (roomJoinAnimationView3 = oVar12.f50575r) == null)) {
            roomJoinAnimationView3.setAlpha(((float) 1) - f16);
        }
        int i18 = ((((float) 1) - f16) > 0.0f ? 1 : ((((float) 1) - f16) == 0.0f ? 0 : -1));
        if (i18 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        o oVar13 = (o) getMViewBinding();
        if (!(oVar13 == null || (roomJoinAnimationView2 = oVar13.f50575r) == null)) {
            if (roomJoinAnimationView2.getVisibility() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 == z10) {
                return;
            }
        }
        o oVar14 = (o) getMViewBinding();
        if (oVar14 != null && (roomJoinAnimationView = oVar14.f50575r) != null) {
            if (i18 <= 0) {
                z12 = false;
            }
            if (!z12) {
                i16 = 8;
            }
            roomJoinAnimationView.setVisibility(i16);
        }
    }

    private final IPublishApi R0() {
        return (IPublishApi) this.f60301y.getValue();
    }

    private final void S0() {
        String str = this.f60292p;
        if (str != null) {
            p0().p(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            roomDetailFragmentNew.m1();
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        boolean z10;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            RoomItem roomItem = roomDetailFragmentNew.f60294r;
            if (roomItem != null) {
                z10 = Intrinsics.c(roomItem.getHasJoin(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                roomDetailFragmentNew.e1();
            } else {
                roomDetailFragmentNew.d1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.k1();
    }

    /* access modifiers changed from: private */
    public static final void X0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.k1();
    }

    /* access modifiers changed from: private */
    public static final void Y0(RoomDetailFragmentNew roomDetailFragmentNew, AppBarLayout appBarLayout, int i11) {
        Context context = appBarLayout.getContext();
        Intrinsics.g(context, "getContext(...)");
        roomDetailFragmentNew.Q0(context, ((float) Math.abs(i11)) / ((float) appBarLayout.getTotalScrollRange()));
    }

    /* access modifiers changed from: private */
    public static final void Z0(RoomDetailFragmentNew roomDetailFragmentNew, View view) {
        roomDetailFragmentNew.j1();
    }

    /* access modifiers changed from: private */
    public static final Unit a1(RoomDetailFragmentNew roomDetailFragmentNew, RoomItem roomItem) {
        if (roomItem == null) {
            roomDetailFragmentNew.checkToShowEmptyView();
        } else {
            roomDetailFragmentNew.showContentView();
            roomDetailFragmentNew.q1(roomItem);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(RoomDetailFragmentNew roomDetailFragmentNew, RoomNet roomNet) {
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        roomDetailFragmentNew.S0();
        if (roomNet == null) {
            o oVar = (o) roomDetailFragmentNew.getMViewBinding();
            if (!(oVar == null || (roomJoinAnimationView2 = oVar.f50575r) == null)) {
                roomJoinAnimationView2.setStatus(RoomJoinStatus.JOIN);
            }
        } else {
            o oVar2 = (o) roomDetailFragmentNew.getMViewBinding();
            if (!(oVar2 == null || (roomJoinAnimationView = oVar2.f50575r) == null)) {
                roomJoinAnimationView.setStatus(RoomJoinStatus.JOINED);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(RoomDetailFragmentNew roomDetailFragmentNew, RoomNet roomNet) {
        if (roomNet != null) {
            roomDetailFragmentNew.S0();
        }
        return Unit.f74408a;
    }

    private final boolean checkLogin() {
        ILoginApi mLoginApi;
        ILoginApi mLoginApi2 = getMLoginApi();
        if (mLoginApi2 != null && mLoginApi2.a()) {
            return true;
        }
        androidx.activity.result.b bVar = this.f60300x;
        Context context = getContext();
        Intent intent = null;
        if (!(context == null || (mLoginApi = getMLoginApi()) == null)) {
            intent = mLoginApi.o(context);
        }
        bVar.a(intent);
        return false;
    }

    private final void checkToShowEmptyView() {
        if (!m.f34545a.e()) {
            showNoNetworkView(false);
        } else {
            showEmptyView(false);
        }
    }

    private final void d1() {
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        o oVar = (o) getMViewBinding();
        if ((oVar != null && (roomJoinAnimationView2 = oVar.f50575r) != null && roomJoinAnimationView2.isLoading()) || !checkLogin() || com.transsion.baseui.util.c.f52699a.a(1001, 2000)) {
            return;
        }
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
            return;
        }
        String str = this.f60292p;
        if (str == null) {
            RoomItem roomItem = this.f60294r;
            if (roomItem != null) {
                str = roomItem.getGroupId();
            } else {
                str = null;
            }
        }
        if (str != null) {
            o oVar2 = (o) getMViewBinding();
            if (!(oVar2 == null || (roomJoinAnimationView = oVar2.f50575r) == null)) {
                roomJoinAnimationView.setStatus(RoomJoinStatus.LOADING);
            }
            p0().w(str);
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "room_detail", "join", this.f60292p, (String) null, (String) null, (String) null, 56, (Object) null);
        }
    }

    private final void e1() {
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinAnimationView roomJoinAnimationView2;
        o oVar = (o) getMViewBinding();
        if (oVar == null || (roomJoinAnimationView2 = oVar.f50575r) == null || !roomJoinAnimationView2.isLoading()) {
            String str = this.f60292p;
            if (str == null) {
                RoomItem roomItem = this.f60294r;
                if (roomItem != null) {
                    str = roomItem.getGroupId();
                } else {
                    str = null;
                }
            }
            if (str != null) {
                o oVar2 = (o) getMViewBinding();
                if (!(oVar2 == null || (roomJoinAnimationView = oVar2.f50575r) == null)) {
                    roomJoinAnimationView.setStatus(RoomJoinStatus.LOADING);
                }
                p0().x(str);
                com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "room_detail", "leave", this.f60292p, (String) null, (String) null, (String) null, 56, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f1(RoomDetailFragmentNew roomDetailFragmentNew, ActivityResult activityResult) {
        RoomJoinAnimationView roomJoinAnimationView;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            roomDetailFragmentNew.S0();
            roomDetailFragmentNew.d1();
            return;
        }
        o oVar = (o) roomDetailFragmentNew.getMViewBinding();
        if (oVar != null && (roomJoinAnimationView = oVar.f50575r) != null) {
            roomJoinAnimationView.setStatus(RoomJoinStatus.JOIN);
        }
    }

    /* access modifiers changed from: private */
    public static final IPublishApi g1() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f60299w.getValue();
    }

    private final void h1() {
        w wVar = new w(this);
        String name = PublishResult.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, wVar);
    }

    /* access modifiers changed from: private */
    public static final Unit i1(RoomDetailFragmentNew roomDetailFragmentNew, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        roomDetailFragmentNew.n1(publishResult);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void j1() {
        if (this.f60293q) {
            h.i(h.f50200a, (String) null, (String) null, (String) null, false, 15, (Object) null);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void l1(RoomItem roomItem) {
        List<String> list;
        Group group;
        String str;
        boolean z10;
        String str2;
        ColorStateList colorStateList;
        String str3;
        int i11;
        PileLayout pileLayout;
        Cover cover;
        String averageHueDark;
        PileLayout pileLayout2;
        Cover cover2;
        String averageHueDark2;
        String str4;
        PileLayout pileLayout3;
        AppCompatTextView appCompatTextView;
        long j11;
        String str5;
        Group group2;
        List<String> memberAvatars = roomItem.getMemberAvatars();
        String str6 = null;
        if (memberAvatars != null) {
            list = CollectionsKt.U0(memberAvatars);
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            o oVar = (o) getMViewBinding();
            if (oVar != null && (group = oVar.f50563f) != null) {
                jg.c.g(group);
                return;
            }
            return;
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (group2 = oVar2.f50563f) == null)) {
            jg.c.k(group2);
        }
        if (roomItem.getUserCount() != null) {
            Long userCount = roomItem.getUserCount();
            Intrinsics.e(userCount);
            str = k.d(userCount.longValue());
        } else {
            str = "0";
        }
        o oVar3 = (o) getMViewBinding();
        long j12 = 0;
        if (!(oVar3 == null || (appCompatTextView = oVar3.f50572o) == null)) {
            Long userCount2 = roomItem.getUserCount();
            if (userCount2 != null) {
                j11 = userCount2.longValue();
            } else {
                j11 = 0;
            }
            if (j11 == 1) {
                str5 = Utils.a().getString(com.transsion.room.R$string.one_members);
            } else {
                str5 = Utils.a().getString(com.transsion.room.R$string.x_members, new Object[]{str});
            }
            appCompatTextView.setText(str5);
        }
        o oVar4 = (o) getMViewBinding();
        if (!(oVar4 == null || (pileLayout3 = oVar4.f50571n) == null)) {
            pileLayout3.removeAllViews();
        }
        Long userCount3 = roomItem.getUserCount();
        if (userCount3 != null) {
            j12 = userCount3.longValue();
        }
        if (j12 > 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        Cover cover3 = roomItem.getCover();
        if (cover3 != null) {
            str2 = cover3.getAverageHueDark();
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0 || (cover2 = roomItem.getCover()) == null || (averageHueDark2 = cover2.getAverageHueDark()) == null || !StringsKt.W(averageHueDark2, com.transsion.gslb.Utils.SEPARATOR, false, 2, (Object) null)) {
            colorStateList = androidx.core.content.b.getColorStateList(Utils.a(), R$color.post_detail_top_bg);
        } else {
            Cover cover4 = roomItem.getCover();
            if (cover4 != null) {
                str4 = cover4.getAverageHueDark();
            } else {
                str4 = null;
            }
            colorStateList = ColorStateList.valueOf(Color.parseColor(str4));
        }
        for (String str7 : list) {
            o oVar5 = (o) getMViewBinding();
            if (!(oVar5 == null || (pileLayout2 = oVar5.f50571n) == null)) {
                ShapeableImageView shapeableImageView = new ShapeableImageView(pileLayout2.getContext());
                shapeableImageView.setStrokeWidth((float) dk.a.b(2));
                shapeableImageView.setStrokeColor(colorStateList);
                shapeableImageView.setShapeAppearanceModel(this.f60298v);
                int b11 = dk.a.b(1);
                shapeableImageView.setPadding(b11, b11, b11, b11);
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                f.a aVar = f.f61182a;
                Context context = pileLayout2.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(str7).m(this.f60284h).c(this.f60284h).i(com.tn.lib.widget.R$color.transparent).d(shapeableImageView);
                int i12 = this.f60284h;
                pileLayout2.addView(shapeableImageView, i12, i12);
            }
        }
        if (z10) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_member_avatar_more, (ViewGroup) null);
            Cover cover5 = roomItem.getCover();
            if (cover5 != null) {
                str3 = cover5.getAverageHueDark();
            } else {
                str3 = null;
            }
            if (str3 == null || str3.length() == 0 || (cover = roomItem.getCover()) == null || (averageHueDark = cover.getAverageHueDark()) == null || !StringsKt.W(averageHueDark, com.transsion.gslb.Utils.SEPARATOR, false, 2, (Object) null)) {
                i11 = inflate.getContext().getResources().getColor(R$color.post_detail_top_bg);
            } else {
                Cover cover6 = roomItem.getCover();
                if (cover6 != null) {
                    str6 = cover6.getAverageHueDark();
                }
                i11 = Color.parseColor(str6);
            }
            ((BLLinearLayout) inflate.findViewById(R$id.v_more)).setBackgroundDrawable(new DrawableCreator.Builder().setCornersRadius((float) dk.a.b(12)).setSolidColor(inflate.getContext().getResources().getColor(com.tn.lib.widget.R$color.gray_dark_30)).setStrokeColor(i11).setStrokeWidth((float) dk.a.b(2)).build());
            o oVar6 = (o) getMViewBinding();
            if (oVar6 != null && (pileLayout = oVar6.f50571n) != null) {
                int i13 = this.f60284h;
                pileLayout.addView(inflate, i13, i13);
            }
        }
    }

    private final void m1() {
        String str;
        ShareDialogFragment shareDialogFragment;
        ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
        PostType postType = PostType.GROUP_TYPE;
        String str2 = this.f60292p;
        RoomItem roomItem = this.f60294r;
        String str3 = null;
        if (roomItem != null) {
            str = roomItem.getCreatorId();
        } else {
            str = null;
        }
        String value = ReportType.GROUP.getValue();
        RoomItem roomItem2 = this.f60294r;
        if (roomItem2 != null) {
            str3 = roomItem2.getName();
        }
        ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str2, str, value, str3, "", false, false, false, "groupdetail", (String) null, (String) null, 3072, (Object) null);
        this.f60295s = b11;
        if (b11 != null) {
            b11.G0(new d(this));
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.g0();
        ShareDialogFragment shareDialogFragment2 = this.f60295s;
        if ((shareDialogFragment2 == null || !shareDialogFragment2.isAdded()) && childFragmentManager.k0("share") == null && (shareDialogFragment = this.f60295s) != null) {
            shareDialogFragment.show(childFragmentManager, "share");
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "room_detail", "share", this.f60292p, (String) null, (String) null, (String) null, 56, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void o1(RoomDetailFragmentNew roomDetailFragmentNew) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        roomDetailFragmentNew.p1(a11);
    }

    private final void p1(Context context) {
        UploadView uploadView = new UploadView(context);
        uploadView.setPageName("room_detail");
        if (!uploadView.isShow()) {
            uploadView.setVisibility(0);
            uploadView.setAlpha(1.0f);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 == null || b11.isFinishing() || b11.isDestroyed()) {
                b11 = com.blankj.utilcode.util.a.b();
            }
            if (b11 != null && !b11.isFinishing() && !b11.isDestroyed()) {
                uploadView.show(b11);
            } else {
                return;
            }
        }
        uploadView.showFloatView(this.f60296t);
    }

    private final void q1(RoomItem roomItem) {
        RoomJoinAnimationView roomJoinAnimationView;
        RoomJoinStatus roomJoinStatus;
        ExpandView expandView;
        AppCompatTextView appCompatTextView;
        ShapeableImageView shapeableImageView;
        this.f60294r = roomItem;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (shapeableImageView = oVar.f50566i) == null)) {
            f.a aVar = f.f61182a;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            String avatar = roomItem.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            m11.g(avatar).m(this.f60284h).c(this.f60284h).d(shapeableImageView);
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (appCompatTextView = oVar2.f50574q) == null)) {
            appCompatTextView.setText(roomItem.getName());
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (expandView = oVar3.f50561d) == null)) {
            expandView.m(roomItem.getDescription());
        }
        o oVar4 = (o) getMViewBinding();
        if (!(oVar4 == null || (roomJoinAnimationView = oVar4.f50575r) == null)) {
            if (Intrinsics.c(roomItem.getHasJoin(), Boolean.TRUE)) {
                roomJoinStatus = RoomJoinStatus.JOINED;
            } else {
                roomJoinStatus = RoomJoinStatus.JOIN;
            }
            roomJoinAnimationView.setStatus(roomJoinStatus);
        }
        l1(roomItem);
    }

    /* renamed from: T0 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getLoadingView() {
        if (this.f60297u == null) {
            this.f60297u = LayoutInflater.from(requireContext()).inflate(R$layout.layout_room_detail_loading, getFlStateView(), false);
        }
        return this.f60297u;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        GradientTextView gradientTextView;
        AppCompatImageView appCompatImageView;
        RoomJoinAnimationView roomJoinAnimationView;
        AppCompatImageView appCompatImageView2;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (appCompatImageView2 = oVar.f50567j) == null)) {
            appCompatImageView2.setOnClickListener(new f0(this));
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (roomJoinAnimationView = oVar2.f50575r) == null)) {
            roomJoinAnimationView.setOnClickListener(new g0(this));
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (appCompatImageView = oVar3.f50565h) == null)) {
            appCompatImageView.setOnClickListener(new u(this));
        }
        o oVar4 = (o) getMViewBinding();
        if (oVar4 != null && (gradientTextView = oVar4.f50573p) != null) {
            gradientTextView.setOnClickListener(new v(this));
        }
    }

    public void initViewData() {
        RoomItem roomItem;
        boolean z10;
        hj.b logViewConfig;
        HashMap g11;
        OnBackPressedDispatcher onBackPressedDispatcher;
        AppCompatImageView appCompatImageView;
        AppBarLayout appBarLayout;
        ImageView imageView;
        String groupId;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            roomItem = (RoomItem) arguments.getParcelable(WebConstants.FIELD_ITEM);
        } else {
            roomItem = null;
        }
        if (roomItem == null || (groupId = roomItem.getGroupId()) == null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                str = arguments2.getString("id");
            }
        } else {
            str = groupId;
        }
        this.f60292p = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("need_start_room_home");
        } else {
            z10 = false;
        }
        this.f60293q = z10;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (imageView = oVar.f50568k) == null)) {
            jg.c.e(imageView);
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (appBarLayout = oVar2.f50559b) == null)) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.g) new d0(this));
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (appCompatImageView = oVar3.f50564g) == null)) {
            appCompatImageView.setOnClickListener(new e0(this));
        }
        FragmentActivity activity = getActivity();
        if (!(activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null)) {
            androidx.lifecycle.u viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.i(viewLifecycleOwner, new b(this));
        }
        super.initViewData();
        String str2 = this.f60292p;
        if (str2 != null && (logViewConfig = getLogViewConfig()) != null && (g11 = logViewConfig.g()) != null) {
            String str3 = (String) g11.put("group_id", str2);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        p0().q().j(this, new c(new t(this)));
        p0().s().j(this, new c(new y(this)));
        p0().t().j(this, new c(new z(this)));
        h1();
        String str = this.f60292p;
        if (str != null) {
            p0().C(str);
        }
    }

    public void k1() {
        Context context;
        IPublishApi R0;
        RoomItem roomItem = this.f60294r;
        if (roomItem != null && (context = getContext()) != null && (R0 = R0()) != null) {
            String groupId = roomItem.getGroupId();
            String str = "";
            if (groupId == null) {
                groupId = str;
            }
            String name = roomItem.getName();
            if (name == null) {
                name = str;
            }
            String avatar = roomItem.getAvatar();
            if (avatar != null) {
                str = avatar;
            }
            R0.a(context, groupId, name, str);
        }
    }

    public void loadDefaultData() {
        showLoadingView();
        S0();
    }

    public Fragment m0(int i11) {
        if (i11 == 0) {
            IPostDetailApi q02 = q0();
            if (q02 != null) {
                return q02.k(this.f60292p);
            }
            return null;
        }
        IPostDetailApi q03 = q0();
        if (q03 != null) {
            return q03.e(this.f60292p);
        }
        return null;
    }

    public final void n1(PublishResult publishResult) {
        Integer num;
        o oVar;
        AppCompatImageView appCompatImageView;
        this.f60296t = publishResult;
        if (publishResult != null) {
            num = Integer.valueOf(publishResult.getState());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0 && (oVar = (o) getMViewBinding()) != null && (appCompatImageView = oVar.f50565h) != null) {
            appCompatImageView.postDelayed(new x(this), 1500);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("room_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void retryLoadData() {
        S0();
    }

    public MagicIndicator u0() {
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            return oVar.f50570m;
        }
        return null;
    }

    public void x0(RoomHomeTabTitleView roomHomeTabTitleView, int i11, List list) {
        Intrinsics.h(roomHomeTabTitleView, "tabView");
        Intrinsics.h(list, "tabList");
        roomHomeTabTitleView.setTitle((String) list.get(i11));
    }

    public List y0() {
        return this.f60283g;
    }

    public ViewPager2 z0() {
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            return oVar.f50577t;
        }
        return null;
    }

    public void v0(int i11) {
    }
}
