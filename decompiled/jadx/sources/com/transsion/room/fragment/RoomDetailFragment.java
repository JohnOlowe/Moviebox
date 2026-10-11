package com.transsion.room.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import bq.n;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.therouter.TheRouter;
import com.tn.lib.view.CheckInAnimationView;
import com.tn.lib.view.ToolBarCheckInAnimationView;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.PileLayout;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.view.PublishStateView;
import com.transsion.room.R$drawable;
import com.transsion.room.R$string;
import com.transsion.room.activity.CreateRoomActivity;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import f.j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 o2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002>pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0013\u0010\n\u001a\u00020\u0005*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\"H\u0016¢\u0006\u0004\b/\u0010$J\u0017\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0019H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004R\u0016\u0010@\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010L\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u001b\u0010[\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001d\u0010d\u001a\u0004\u0018\u00010`8BX\u0002¢\u0006\f\n\u0004\ba\u0010X\u001a\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010?R\u0016\u0010l\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010BR\u0016\u0010n\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010B¨\u0006q"}, d2 = {"Lcom/transsion/room/fragment/RoomDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lbq/n;", "<init>", "()V", "", "D0", "N0", "H0", "Lcom/tn/lib/view/CheckInAnimationView;", "B0", "(Lcom/tn/lib/view/CheckInAnimationView;)V", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "roomItem", "c1", "(Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "Landroid/view/View;", "tvCheckIn", "Landroid/widget/TextView;", "tvEdit", "X0", "(Landroid/view/View;Landroid/widget/TextView;)V", "C0", "V0", "b1", "", "coverUrl", "Z0", "(Ljava/lang/String;)V", "", "position", "F0", "(I)Ljava/lang/String;", "U0", "", "checkLogin", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "isAudioShowNoNetworkLayout", "Landroid/view/LayoutInflater;", "inflater", "G0", "(Landroid/view/LayoutInflater;)Lbq/n;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "loadDefaultData", "a", "I", "mTabSelectIndex", "b", "Z", "isNeedShowLoginActivity", "Landroidx/activity/result/b;", "c", "Landroidx/activity/result/b;", "loginLaunch", "d", "updateInfoLaunch", "e", "Ljava/lang/String;", "mGroupId", "f", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "mRoomDetailItem", "Lcom/transsion/share/share/ShareDialogFragment;", "g", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "h", "netResultSuccess", "Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "i", "Lkotlin/Lazy;", "E0", "()Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "roomDetailViewModel", "Lab/n;", "j", "Lab/n;", "shapeModel", "Lcom/transsnet/loginapi/ILoginApi;", "k", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lcom/transsion/room/fragment/RoomDetailFragment$CollapsingToolbarLayoutState;", "l", "Lcom/transsion/room/fragment/RoomDetailFragment$CollapsingToolbarLayoutState;", "state", "m", "sz", "n", "dealWith80", "o", "dealWithElse", "p", "CollapsingToolbarLayoutState", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class RoomDetailFragment extends PageStatusFragment<n> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f60257p = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f60258a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f60259b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.activity.result.b f60260c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.activity.result.b f60261d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f60262e;

    /* renamed from: f  reason: collision with root package name */
    private RoomItem f60263f;

    /* renamed from: g  reason: collision with root package name */
    private ShareDialogFragment f60264g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f60265h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f60266i;

    /* renamed from: j  reason: collision with root package name */
    private ab.n f60267j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f60268k = LazyKt.b(new f());

    /* renamed from: l  reason: collision with root package name */
    private CollapsingToolbarLayoutState f60269l;

    /* renamed from: m  reason: collision with root package name */
    private final int f60270m = a0.a(20.0f);

    /* renamed from: n  reason: collision with root package name */
    private boolean f60271n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f60272o;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/transsion/room/fragment/RoomDetailFragment$CollapsingToolbarLayoutState;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "INTERNEDIATE", "TOOLBAR", "APPBAR", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private enum CollapsingToolbarLayoutState {
        EXPANDED,
        COLLAPSED,
        INTERNEDIATE,
        TOOLBAR,
        APPBAR;

        static {
            CollapsingToolbarLayoutState[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<CollapsingToolbarLayoutState> getEntries() {
            return $ENTRIES;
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

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomDetailFragment f60276a;

        c(RoomDetailFragment roomDetailFragment) {
            this.f60276a = roomDetailFragment;
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            this.f60276a.f60258a = i11;
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60277a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60277a = function1;
        }

        public final Function a() {
            return this.f60277a;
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
            this.f60277a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class e implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomDetailFragment f60278a;

        e(RoomDetailFragment roomDetailFragment) {
            this.f60278a = roomDetailFragment;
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
            String x02;
            Intrinsics.h(str, "id");
            if (!com.transsion.baseui.util.c.f52699a.a(2, 2000) && (x02 = this.f60278a.f60262e) != null) {
                this.f60278a.E0().x(x02);
            }
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    public RoomDetailFragment() {
        RoomDetailFragment$special$$inlined$viewModels$default$1 roomDetailFragment$special$$inlined$viewModels$default$1 = new RoomDetailFragment$special$$inlined$viewModels$default$1(this);
        this.f60266i = FragmentViewModelLazyKt.a(this, Reflection.b(RoomDetailViewModel.class), new RoomDetailFragment$special$$inlined$viewModels$default$2(roomDetailFragment$special$$inlined$viewModels$default$1), new RoomDetailFragment$special$$inlined$viewModels$default$3(roomDetailFragment$special$$inlined$viewModels$default$1, this));
        ab.n m11 = ab.n.a().q(0, 20.0f).p(ab.n.f35878m).m();
        Intrinsics.g(m11, "build(...)");
        this.f60267j = m11;
    }

    private final void B0(CheckInAnimationView checkInAnimationView) {
        String str;
        int currentState = checkInAnimationView.getCurrentState();
        if (currentState != 2 && currentState != 4) {
            if (currentState == 1) {
                checkInAnimationView.upDateState(2);
                C0();
            } else if (currentState == 3) {
                checkInAnimationView.upDateState(4);
                if (!com.transsion.baseui.util.c.f52699a.a(2, 2000) && (str = this.f60262e) != null) {
                    E0().x(str);
                }
            }
        }
    }

    private final void C0() {
        RoomItem roomItem;
        String groupId;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        CheckInAnimationView checkInAnimationView;
        if (checkLogin() && !com.transsion.baseui.util.c.f52699a.a(1, 2000) && (roomItem = this.f60263f) != null && (groupId = roomItem.getGroupId()) != null) {
            E0().w(groupId);
            n nVar = (n) getMViewBinding();
            if (!(nVar == null || (checkInAnimationView = nVar.f50551t) == null)) {
                checkInAnimationView.upDateState(2);
            }
            n nVar2 = (n) getMViewBinding();
            if (!(nVar2 == null || (toolBarCheckInAnimationView = nVar2.f50549r) == null)) {
                toolBarCheckInAnimationView.upDateState(2);
            }
            D0();
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "groupdetail", "checkin", this.f60262e, (String) null, (String) null, (String) null, 56, (Object) null);
        }
    }

    private final void D0() {
        String str = this.f60262e;
        if (str != null) {
            E0().p(str);
        }
    }

    /* access modifiers changed from: private */
    public final RoomDetailViewModel E0() {
        return (RoomDetailViewModel) this.f60266i.getValue();
    }

    /* access modifiers changed from: private */
    public final String F0(int i11) {
        int i12;
        if (i11 == 0) {
            i12 = R$string.hot;
        } else {
            i12 = R$string.s_new;
        }
        String string = getString(i12);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    private final void H0() {
        AppBarLayout appBarLayout;
        PublishStateView publishStateView;
        AppCompatImageView appCompatImageView;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (appCompatImageView = nVar.f50537f) == null)) {
            appCompatImageView.setImageResource(R$mipmap.icon_white_back);
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (publishStateView = nVar2.f50539h) == null)) {
            publishStateView.setImageResource(R$mipmap.libui_ic_base_whit_publish);
        }
        n nVar3 = (n) getMViewBinding();
        if (nVar3 != null && (appBarLayout = nVar3.f50533b) != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.g) new i(this));
        }
    }

    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [android.widget.TextView] */
    /* JADX WARNING: type inference failed for: r2v3, types: [java.lang.CharSequence] */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void I0(com.transsion.room.fragment.RoomDetailFragment r4, com.google.android.material.appbar.AppBarLayout r5, int r6) {
        /*
            if (r6 != 0) goto L_0x0008
            com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState r5 = com.transsion.room.fragment.RoomDetailFragment.CollapsingToolbarLayoutState.EXPANDED
            r4.f60269l = r5
            goto L_0x025f
        L_0x0008:
            int r0 = java.lang.Math.abs(r6)
            int r5 = r5.getTotalScrollRange()
            if (r0 < r5) goto L_0x0018
            com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState r5 = com.transsion.room.fragment.RoomDetailFragment.CollapsingToolbarLayoutState.COLLAPSED
            r4.f60269l = r5
            goto L_0x025f
        L_0x0018:
            com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState r5 = com.transsion.room.fragment.RoomDetailFragment.CollapsingToolbarLayoutState.INTERNEDIATE
            r4.f60269l = r5
            int r5 = java.lang.Math.abs(r6)
            r6 = 1117782016(0x42a00000, float:80.0)
            int r6 = com.blankj.utilcode.util.a0.a(r6)
            r0 = 1110441984(0x42300000, float:44.0)
            r1 = 1
            r2 = 0
            r3 = 0
            if (r5 <= r6) goto L_0x015f
            boolean r5 = r4.f60271n
            if (r5 == 0) goto L_0x0032
            return
        L_0x0032:
            r4.f60271n = r1
            r4.f60272o = r3
            com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState r5 = com.transsion.room.fragment.RoomDetailFragment.CollapsingToolbarLayoutState.TOOLBAR
            r4.f60269l = r5
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0057
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x0057
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            if (r5 == 0) goto L_0x0057
            int r6 = com.blankj.utilcode.util.a0.a(r0)
            int r0 = com.blankj.utilcode.util.d.c()
            int r6 = r6 + r0
            r5.height = r6
        L_0x0057:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x006a
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x006a
            int r6 = com.blankj.utilcode.util.d.c()
            r5.setPadding(r3, r6, r3, r3)
        L_0x006a:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x007b
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x007b
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            goto L_0x007c
        L_0x007b:
            r5 = r2
        L_0x007c:
            boolean r6 = r5 instanceof com.google.android.material.appbar.CollapsingToolbarLayout.c
            if (r6 == 0) goto L_0x0084
            com.google.android.material.appbar.CollapsingToolbarLayout$c r5 = (com.google.android.material.appbar.CollapsingToolbarLayout.c) r5
            r5.topMargin = r3
        L_0x0084:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0095
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x0095
            int r6 = com.tn.lib.widget.R$color.bg_01
            r5.setBackgroundResource(r6)
        L_0x0095:
            ak.x r5 = ak.x.f50116a
            boolean r5 = r5.a()
            if (r5 == 0) goto L_0x00d1
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x00ae
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50537f
            if (r5 == 0) goto L_0x00ae
            int r6 = com.tn.lib.widget.R$mipmap.icon_white_back
            r5.setImageResource(r6)
        L_0x00ae:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x00bf
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50542k
            if (r5 == 0) goto L_0x00bf
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_whit_share
            r5.setImageResource(r6)
        L_0x00bf:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0104
            com.transsion.publish.view.PublishStateView r5 = r5.f50539h
            if (r5 == 0) goto L_0x0104
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_whit_publish
            r5.setImageResource(r6)
            goto L_0x0104
        L_0x00d1:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x00e2
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50537f
            if (r5 == 0) goto L_0x00e2
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_black_left
            r5.setImageResource(r6)
        L_0x00e2:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x00f3
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50542k
            if (r5 == 0) goto L_0x00f3
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_black_share
            r5.setImageResource(r6)
        L_0x00f3:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0104
            com.transsion.publish.view.PublishStateView r5 = r5.f50539h
            if (r5 == 0) goto L_0x0104
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_black_publish
            r5.setImageResource(r6)
        L_0x0104:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0113
            com.google.android.material.imageview.ShapeableImageView r5 = r5.f50538g
            if (r5 == 0) goto L_0x0113
            jg.c.k(r5)
        L_0x0113:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x011e
            com.tn.lib.view.ToolBarCheckInAnimationView r5 = r5.f50549r
            goto L_0x011f
        L_0x011e:
            r5 = r2
        L_0x011f:
            g4.a r6 = r4.getMViewBinding()
            bq.n r6 = (bq.n) r6
            if (r6 == 0) goto L_0x012a
            android.widget.TextView r6 = r6.f50550s
            goto L_0x012b
        L_0x012a:
            r6 = r2
        L_0x012b:
            r4.X0(r5, r6)
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0148
            androidx.appcompat.widget.AppCompatTextView r5 = r5.f50556y
            if (r5 == 0) goto L_0x0148
            com.transsion.moviedetailapi.bean.RoomItem r6 = r4.f60263f
            if (r6 == 0) goto L_0x0142
            java.lang.String r2 = r6.getName()
        L_0x0142:
            r5.setText(r2)
            jg.c.k(r5)
        L_0x0148:
            g4.a r4 = r4.getMViewBinding()
            bq.n r4 = (bq.n) r4
            if (r4 == 0) goto L_0x025f
            com.transsion.publish.view.PublishStateView r4 = r4.f50539h
            if (r4 == 0) goto L_0x025f
            java.lang.String r5 = "#ffffff"
            int r5 = android.graphics.Color.parseColor(r5)
            r4.setProgressColor(r5)
            goto L_0x025f
        L_0x015f:
            boolean r5 = r4.f60272o
            if (r5 == 0) goto L_0x0164
            return
        L_0x0164:
            r4.f60272o = r1
            r4.f60271n = r3
            com.transsion.room.fragment.RoomDetailFragment$CollapsingToolbarLayoutState r5 = com.transsion.room.fragment.RoomDetailFragment.CollapsingToolbarLayoutState.APPBAR
            r4.f60269l = r5
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0184
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x0184
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            if (r5 == 0) goto L_0x0184
            int r6 = com.blankj.utilcode.util.a0.a(r0)
            r5.height = r6
        L_0x0184:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0193
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x0193
            r5.setPadding(r3, r3, r3, r3)
        L_0x0193:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x01a4
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x01a4
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            goto L_0x01a5
        L_0x01a4:
            r5 = r2
        L_0x01a5:
            boolean r6 = r5 instanceof com.google.android.material.appbar.CollapsingToolbarLayout.c
            if (r6 == 0) goto L_0x01b1
            com.google.android.material.appbar.CollapsingToolbarLayout$c r5 = (com.google.android.material.appbar.CollapsingToolbarLayout.c) r5
            int r6 = com.blankj.utilcode.util.d.c()
            r5.topMargin = r6
        L_0x01b1:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x01c2
            androidx.appcompat.widget.Toolbar r5 = r5.f50546o
            if (r5 == 0) goto L_0x01c2
            int r6 = com.tn.lib.widget.R$color.transparent
            r5.setBackgroundResource(r6)
        L_0x01c2:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x01d3
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50537f
            if (r5 == 0) goto L_0x01d3
            int r6 = com.tn.lib.widget.R$mipmap.icon_white_back
            r5.setImageResource(r6)
        L_0x01d3:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x01e4
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f50542k
            if (r5 == 0) goto L_0x01e4
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_whit_share
            r5.setImageResource(r6)
        L_0x01e4:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x01f5
            com.transsion.publish.view.PublishStateView r5 = r5.f50539h
            if (r5 == 0) goto L_0x01f5
            int r6 = com.tn.lib.widget.R$mipmap.libui_ic_base_whit_publish
            r5.setImageResource(r6)
        L_0x01f5:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x020a
            com.transsion.publish.view.PublishStateView r5 = r5.f50539h
            if (r5 == 0) goto L_0x020a
            java.lang.String r6 = "#FF5ABF"
            int r6 = android.graphics.Color.parseColor(r6)
            r5.setProgressColor(r6)
        L_0x020a:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0215
            com.tn.lib.view.CheckInAnimationView r5 = r5.f50551t
            goto L_0x0216
        L_0x0215:
            r5 = r2
        L_0x0216:
            g4.a r6 = r4.getMViewBinding()
            bq.n r6 = (bq.n) r6
            if (r6 == 0) goto L_0x0220
            android.widget.TextView r2 = r6.f50552u
        L_0x0220:
            r4.X0(r5, r2)
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0232
            com.google.android.material.imageview.ShapeableImageView r5 = r5.f50538g
            if (r5 == 0) goto L_0x0232
            jg.c.g(r5)
        L_0x0232:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0241
            com.tn.lib.view.ToolBarCheckInAnimationView r5 = r5.f50549r
            if (r5 == 0) goto L_0x0241
            jg.c.g(r5)
        L_0x0241:
            g4.a r5 = r4.getMViewBinding()
            bq.n r5 = (bq.n) r5
            if (r5 == 0) goto L_0x0250
            android.widget.TextView r5 = r5.f50550s
            if (r5 == 0) goto L_0x0250
            jg.c.g(r5)
        L_0x0250:
            g4.a r4 = r4.getMViewBinding()
            bq.n r4 = (bq.n) r4
            if (r4 == 0) goto L_0x025f
            androidx.appcompat.widget.AppCompatTextView r4 = r4.f50556y
            if (r4 == 0) goto L_0x025f
            jg.c.g(r4)
        L_0x025f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.fragment.RoomDetailFragment.I0(com.transsion.room.fragment.RoomDetailFragment, com.google.android.material.appbar.AppBarLayout, int):void");
    }

    /* access modifiers changed from: private */
    public static final void J0(RoomDetailFragment roomDetailFragment, CheckInAnimationView checkInAnimationView, View view) {
        roomDetailFragment.B0(checkInAnimationView);
    }

    /* access modifiers changed from: private */
    public static final void K0(RoomDetailFragment roomDetailFragment, ToolBarCheckInAnimationView toolBarCheckInAnimationView, View view) {
        roomDetailFragment.B0(toolBarCheckInAnimationView);
    }

    /* access modifiers changed from: private */
    public static final void L0(RoomDetailFragment roomDetailFragment, ActivityResult activityResult) {
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        CheckInAnimationView checkInAnimationView;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            roomDetailFragment.C0();
            return;
        }
        n nVar = (n) roomDetailFragment.getMViewBinding();
        if (!(nVar == null || (checkInAnimationView = nVar.f50551t) == null)) {
            checkInAnimationView.upDateState(1);
        }
        n nVar2 = (n) roomDetailFragment.getMViewBinding();
        if (nVar2 != null && (toolBarCheckInAnimationView = nVar2.f50549r) != null) {
            toolBarCheckInAnimationView.upDateState(1);
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(RoomDetailFragment roomDetailFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            roomDetailFragment.D0();
        }
    }

    private final void N0() {
        n nVar = (n) getMViewBinding();
        if (nVar != null) {
            TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(nVar.f50543l.f50479d, nVar.f50557z, new s(this));
            nVar.f50543l.f50479d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
            if (nVar.f50557z.getAdapter() != null) {
                tabLayoutMediator.attach();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(RoomDetailFragment roomDetailFragment, TabLayout.Tab tab, int i11) {
        Intrinsics.h(tab, "tab");
        TextView textView = new TextView(roomDetailFragment.requireContext());
        String[] strArr = {roomDetailFragment.getString(R$string.hot), roomDetailFragment.getString(R$string.s_new)};
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{16842913}, new int[0]}, new int[]{androidx.core.content.b.getColor(roomDetailFragment.requireContext(), R$color.text_01), androidx.core.content.b.getColor(roomDetailFragment.requireContext(), R$color.text_02)});
        textView.setText(strArr[i11]);
        textView.setGravity(17);
        textView.setTextSize(14.0f);
        textView.setTextColor(colorStateList);
        tab.setCustomView((View) textView);
    }

    /* access modifiers changed from: private */
    public static final void P0(RoomDetailFragment roomDetailFragment, View view) {
        FragmentActivity activity = roomDetailFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(RoomDetailFragment roomDetailFragment, RoomItem roomItem) {
        roomDetailFragment.showContentView();
        if (roomItem == null) {
            PageStatusFragment.showEmptyView$default(roomDetailFragment, false, 1, (Object) null);
        } else {
            roomDetailFragment.c1(roomItem);
            roomDetailFragment.f60265h = true;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit R0(RoomDetailFragment roomDetailFragment, RoomNet roomNet) {
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        CheckInAnimationView checkInAnimationView;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView2;
        CheckInAnimationView checkInAnimationView2;
        CheckInAnimationView checkInAnimationView3;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView3;
        if (roomNet == null) {
            if (roomDetailFragment.f60269l == CollapsingToolbarLayoutState.INTERNEDIATE) {
                n nVar = (n) roomDetailFragment.getMViewBinding();
                if (!(nVar == null || (toolBarCheckInAnimationView3 = nVar.f50549r) == null)) {
                    toolBarCheckInAnimationView3.setVisibility(0);
                }
            } else {
                n nVar2 = (n) roomDetailFragment.getMViewBinding();
                if (!(nVar2 == null || (checkInAnimationView3 = nVar2.f50551t) == null)) {
                    checkInAnimationView3.setVisibility(0);
                }
            }
            n nVar3 = (n) roomDetailFragment.getMViewBinding();
            if (!(nVar3 == null || (checkInAnimationView2 = nVar3.f50551t) == null)) {
                checkInAnimationView2.upDateState(1);
            }
            n nVar4 = (n) roomDetailFragment.getMViewBinding();
            if (!(nVar4 == null || (toolBarCheckInAnimationView2 = nVar4.f50549r) == null)) {
                toolBarCheckInAnimationView2.upDateState(1);
            }
        } else {
            RoomItem roomItem = roomDetailFragment.f60263f;
            if (roomItem != null) {
                roomItem.setHasJoin(Boolean.TRUE);
            }
            n nVar5 = (n) roomDetailFragment.getMViewBinding();
            if (!(nVar5 == null || (checkInAnimationView = nVar5.f50551t) == null)) {
                checkInAnimationView.upDateState(3);
            }
            n nVar6 = (n) roomDetailFragment.getMViewBinding();
            if (!(nVar6 == null || (toolBarCheckInAnimationView = nVar6.f50549r) == null)) {
                toolBarCheckInAnimationView.upDateState(3);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(RoomDetailFragment roomDetailFragment, RoomNet roomNet) {
        if (roomNet != null) {
            roomDetailFragment.D0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi T0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void U0() {
        n nVar;
        PublishStateView publishStateView;
        String str;
        String str2;
        String str3;
        RoomItem roomItem = this.f60263f;
        if (roomItem != null && (nVar = (n) getMViewBinding()) != null && (publishStateView = nVar.f50539h) != null) {
            String str4 = this.f60262e;
            if (str4 == null) {
                str = "";
            } else {
                str = str4;
            }
            String avatar = roomItem.getAvatar();
            if (avatar == null) {
                str2 = "";
            } else {
                str2 = avatar;
            }
            String name = roomItem.getName();
            if (name == null) {
                str3 = "";
            } else {
                str3 = name;
            }
            PublishStateView.publishSource$default(publishStateView, 4, (String) null, (String) null, (String) null, (String) null, str, str3, str2, false, 286, (Object) null);
        }
    }

    private final void V0() {
        AppCompatImageView appCompatImageView;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (appCompatImageView = nVar.f50542k) != null) {
            appCompatImageView.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(RoomDetailFragment roomDetailFragment, View view) {
        String str;
        ShareDialogFragment shareDialogFragment;
        RoomDetailFragment roomDetailFragment2 = roomDetailFragment;
        ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
        PostType postType = PostType.GROUP_TYPE;
        String str2 = roomDetailFragment2.f60262e;
        RoomItem roomItem = roomDetailFragment2.f60263f;
        String str3 = null;
        if (roomItem != null) {
            str = roomItem.getCreatorId();
        } else {
            str = null;
        }
        String value = ReportType.GROUP.getValue();
        RoomItem roomItem2 = roomDetailFragment2.f60263f;
        if (roomItem2 != null) {
            str3 = roomItem2.getName();
        }
        ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str2, str, value, str3, "", false, false, false, "groupdetail", (String) null, (String) null, 3072, (Object) null);
        roomDetailFragment2.f60264g = b11;
        if (b11 != null) {
            b11.G0(new e(roomDetailFragment2));
        }
        FragmentManager childFragmentManager = roomDetailFragment.getChildFragmentManager();
        childFragmentManager.g0();
        ShareDialogFragment shareDialogFragment2 = roomDetailFragment2.f60264g;
        if ((shareDialogFragment2 == null || !shareDialogFragment2.isAdded()) && childFragmentManager.k0("share") == null && (shareDialogFragment = roomDetailFragment2.f60264g) != null) {
            shareDialogFragment.show(childFragmentManager, "share");
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "groupdetail", "share", roomDetailFragment2.f60262e, (String) null, (String) null, (String) null, 56, (Object) null);
    }

    private final void X0(View view, TextView textView) {
        String str;
        boolean z10;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        CheckInAnimationView checkInAnimationView;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView2;
        CheckInAnimationView checkInAnimationView2;
        String str2;
        UserInfo i11;
        RoomItem roomItem = this.f60263f;
        String str3 = null;
        if (roomItem != null) {
            str = roomItem.getCreatorId();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            ILoginApi loginApi = getLoginApi();
            if (loginApi == null || (i11 = loginApi.i()) == null) {
                str2 = null;
            } else {
                str2 = i11.getUserId();
            }
            RoomItem roomItem2 = this.f60263f;
            if (roomItem2 != null) {
                str3 = roomItem2.getCreatorId();
            }
            if (TextUtils.equals(str2, str3)) {
                if (view != null) {
                    jg.c.g(view);
                }
                if (textView != null) {
                    jg.c.k(textView);
                }
                if (textView != null) {
                    textView.setOnClickListener(new h(this));
                    return;
                }
                return;
            }
        }
        if (view != null) {
            jg.c.k(view);
        }
        if (textView != null) {
            jg.c.g(textView);
        }
        RoomItem roomItem3 = this.f60263f;
        if (roomItem3 != null) {
            z10 = Intrinsics.c(roomItem3.getHasJoin(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (z10) {
            n nVar = (n) getMViewBinding();
            if (!(nVar == null || (checkInAnimationView2 = nVar.f50551t) == null)) {
                checkInAnimationView2.upDateState(3);
            }
            n nVar2 = (n) getMViewBinding();
            if (nVar2 != null && (toolBarCheckInAnimationView2 = nVar2.f50549r) != null) {
                toolBarCheckInAnimationView2.upDateState(3);
                return;
            }
            return;
        }
        n nVar3 = (n) getMViewBinding();
        if (!(nVar3 == null || (checkInAnimationView = nVar3.f50551t) == null)) {
            checkInAnimationView.upDateState(1);
        }
        n nVar4 = (n) getMViewBinding();
        if (nVar4 != null && (toolBarCheckInAnimationView = nVar4.f50549r) != null) {
            toolBarCheckInAnimationView.upDateState(1);
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(RoomDetailFragment roomDetailFragment, View view) {
        Intent intent = new Intent(roomDetailFragment.requireActivity(), CreateRoomActivity.class);
        intent.putExtra("field_key", roomDetailFragment.f60263f);
        intent.putExtra("field_type", "type_edit");
        androidx.activity.result.b bVar = roomDetailFragment.f60261d;
        if (bVar != null) {
            bVar.a(intent);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "groupdetail", "edit_room", roomDetailFragment.f60262e, (String) null, (String) null, (String) null, 56, (Object) null);
    }

    private final void Z0(String str) {
        Integer num;
        int i11;
        ExpandView expandView;
        ShapeableImageView shapeableImageView;
        ViewGroup.LayoutParams layoutParams;
        n nVar = (n) getMViewBinding();
        if (nVar == null || (shapeableImageView = nVar.f50541j) == null || (layoutParams = shapeableImageView.getLayoutParams()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(layoutParams.width);
        }
        f.a aVar = f.f61182a;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        String e11 = f.a.e(aVar, str, i11, false, false, 12, (Object) null);
        n nVar2 = (n) getMViewBinding();
        if (nVar2 != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            f.b g11 = aVar.m(requireContext).g(str);
            ShapeableImageView shapeableImageView2 = nVar2.f50541j;
            Intrinsics.g(shapeableImageView2, "ivRoomCover");
            g11.d(shapeableImageView2);
            Context requireContext2 = requireContext();
            Intrinsics.g(requireContext2, "requireContext(...)");
            f.b g12 = aVar.m(requireContext2).g(str);
            ShapeableImageView shapeableImageView3 = nVar2.f50538g;
            Intrinsics.g(shapeableImageView3, "ivCoverSmall");
            g12.d(shapeableImageView3);
        }
        Glide.with(requireContext()).asBitmap().load(e11).into(new RoomDetailFragment$showCover$2(this));
        n nVar3 = (n) getMViewBinding();
        if (nVar3 != null && (expandView = nVar3.f50554w) != null) {
            expandView.addOnLayoutChangeListener(new j(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a1(RoomDetailFragment roomDetailFragment, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        n nVar = (n) roomDetailFragment.getMViewBinding();
        if (nVar != null) {
            ViewGroup.LayoutParams layoutParams = nVar.f50534c.getLayoutParams();
            int i19 = i14 - i12;
            int i20 = i18 - i16;
            if (layoutParams != null) {
                layoutParams.height += i19 - i20;
            }
            nVar.f50534c.setLayoutParams(layoutParams);
        }
    }

    private final void b1() {
        int i11;
        long j11;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Long postCount;
        String str;
        PileLayout pileLayout;
        List<String> memberAvatars;
        List<String> memberAvatars2;
        PileLayout pileLayout2;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (pileLayout2 = nVar.f50544m) == null)) {
            pileLayout2.removeAllViews();
        }
        RoomItem roomItem = this.f60263f;
        if (roomItem == null || (memberAvatars2 = roomItem.getMemberAvatars()) == null) {
            i11 = 0;
        } else {
            i11 = memberAvatars2.size();
        }
        for (int i12 = 0; i12 < i11; i12++) {
            RoomItem roomItem2 = this.f60263f;
            if (roomItem2 == null || (memberAvatars = roomItem2.getMemberAvatars()) == null) {
                str = null;
            } else {
                str = memberAvatars.get(i12);
            }
            ShapeableImageView shapeableImageView = new ShapeableImageView(getContext());
            shapeableImageView.setShapeAppearanceModel(this.f60267j);
            if (str != null) {
                f.a aVar = f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                aVar.m(requireContext).g(str).i(R$drawable.ic_avatar_default).m(this.f60270m).c(this.f60270m).d(shapeableImageView);
            }
            n nVar2 = (n) getMViewBinding();
            if (!(nVar2 == null || (pileLayout = nVar2.f50544m) == null)) {
                int i13 = this.f60270m;
                pileLayout.addView(shapeableImageView, i13, i13);
            }
        }
        RoomItem roomItem3 = this.f60263f;
        if (roomItem3 == null || (postCount = roomItem3.getPostCount()) == null) {
            j11 = 0;
        } else {
            j11 = postCount.longValue();
        }
        if (j11 > 0) {
            n nVar3 = (n) getMViewBinding();
            if (!(nVar3 == null || (appCompatTextView2 = nVar3.f50553v) == null)) {
                jg.c.k(appCompatTextView2);
            }
            n nVar4 = (n) getMViewBinding();
            if (nVar4 != null && (appCompatTextView = nVar4.f50553v) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                String string = getString(R$string.member_count_check_in);
                Intrinsics.g(string, "getString(...)");
                String format = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(j11)}, 1));
                Intrinsics.g(format, "format(...)");
                appCompatTextView.setText(format);
            }
        }
    }

    private final void c1(RoomItem roomItem) {
        HashMap g11;
        String avatar;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        TextView textView;
        CheckInAnimationView checkInAnimationView;
        TextView textView2;
        ExpandView expandView;
        String str;
        AppCompatTextView appCompatTextView;
        this.f60263f = roomItem;
        if (TextUtils.equals(roomItem.getLevel(), "LIMIT") && com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("adult_restricted", true)) {
            new AdultRestrictedDialogFragment().show(requireActivity().getSupportFragmentManager(), "AdultRestrictedDialogFragment");
        }
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (appCompatTextView = nVar.f50555x) == null)) {
            appCompatTextView.setText(roomItem.getName());
        }
        n nVar2 = (n) getMViewBinding();
        String str2 = null;
        if (!(nVar2 == null || (expandView = nVar2.f50554w) == null)) {
            RoomItem roomItem2 = this.f60263f;
            if (roomItem2 != null) {
                str = roomItem2.getDescription();
            } else {
                str = null;
            }
            expandView.m(str);
        }
        CollapsingToolbarLayoutState collapsingToolbarLayoutState = this.f60269l;
        if (collapsingToolbarLayoutState == CollapsingToolbarLayoutState.INTERNEDIATE || collapsingToolbarLayoutState == CollapsingToolbarLayoutState.COLLAPSED) {
            n nVar3 = (n) getMViewBinding();
            if (nVar3 != null) {
                toolBarCheckInAnimationView = nVar3.f50549r;
            } else {
                toolBarCheckInAnimationView = null;
            }
            n nVar4 = (n) getMViewBinding();
            if (nVar4 != null) {
                textView = nVar4.f50550s;
            } else {
                textView = null;
            }
            X0(toolBarCheckInAnimationView, textView);
        } else {
            n nVar5 = (n) getMViewBinding();
            if (nVar5 != null) {
                checkInAnimationView = nVar5.f50551t;
            } else {
                checkInAnimationView = null;
            }
            n nVar6 = (n) getMViewBinding();
            if (nVar6 != null) {
                textView2 = nVar6.f50552u;
            } else {
                textView2 = null;
            }
            X0(checkInAnimationView, textView2);
        }
        b1();
        RoomItem roomItem3 = this.f60263f;
        if (!(roomItem3 == null || (avatar = roomItem3.getAvatar()) == null)) {
            Z0(avatar);
        }
        N0();
        E0().v(roomItem);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            RoomItem roomItem4 = this.f60263f;
            if (roomItem4 != null) {
                str2 = roomItem4.getGroupId();
            }
            g11.put("group_id", str2);
        }
        V0();
        U0();
    }

    private final boolean checkLogin() {
        Intent o11;
        androidx.activity.result.b bVar;
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || loginApi.a()) {
            return true;
        }
        if (this.f60260c == null) {
            this.f60259b = true;
        }
        Context context = getContext();
        if (context == null || (o11 = loginApi.o(context)) == null || (bVar = this.f60260c) == null) {
            return false;
        }
        bVar.a(o11);
        return false;
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f60268k.getValue();
    }

    /* renamed from: G0 */
    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        ToolBarCheckInAnimationView toolBarCheckInAnimationView;
        CheckInAnimationView checkInAnimationView;
        this.f60260c = registerForActivityResult(new j(), new k(this));
        this.f60261d = registerForActivityResult(new j(), new l(this));
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (checkInAnimationView = nVar.f50551t) == null)) {
            checkInAnimationView.setOnClickListener(new m(this, checkInAnimationView));
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (toolBarCheckInAnimationView = nVar2.f50549r) == null)) {
            toolBarCheckInAnimationView.setOnClickListener(new n(this, toolBarCheckInAnimationView));
        }
        U0();
        V0();
    }

    public void initViewData() {
        ViewGroup.LayoutParams layoutParams;
        AppCompatImageView appCompatImageView;
        Toolbar toolbar;
        pageStateFitStatusBar();
        n nVar = (n) getMViewBinding();
        if (nVar == null || (toolbar = nVar.f50546o) == null) {
            layoutParams = null;
        } else {
            layoutParams = toolbar.getLayoutParams();
        }
        if (layoutParams instanceof CollapsingToolbarLayout.c) {
            ((CollapsingToolbarLayout.c) layoutParams).topMargin = com.blankj.utilcode.util.d.c();
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (appCompatImageView = nVar2.f50537f) == null)) {
            appCompatImageView.setOnClickListener(new o(this));
        }
        n nVar3 = (n) getMViewBinding();
        if (nVar3 != null) {
            nVar3.f50557z.setAdapter(new com.transsion.room.adapter.c(this.f60262e, this));
            nVar3.f50557z.registerOnPageChangeCallback(new c(this));
            N0();
        }
        H0();
    }

    public void initViewModel() {
        RoomDetailViewModel E0 = E0();
        E0.q().j(this, new d(new p(this)));
        E0.s().j(this, new d(new q(this)));
        E0.t().j(this, new d(new r(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        showLoadingView();
        D0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("groupdetail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            D0();
        }
    }

    public void onCreate(Bundle bundle) {
        RoomItem roomItem;
        String groupId;
        super.onCreate(bundle);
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
        this.f60262e = str;
    }

    public void retryLoadData() {
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomDetailFragment f60275a;

        b(RoomDetailFragment roomDetailFragment) {
            this.f60275a = roomDetailFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            View view;
            int i11;
            if (tab != null) {
                view = tab.getCustomView();
            } else {
                view = null;
            }
            TextView textView = (TextView) view;
            if (textView != null) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
            }
            if (this.f60275a.isVisible()) {
                HashMap hashMap = new HashMap();
                String x02 = this.f60275a.f60262e;
                if (x02 == null) {
                    x02 = "";
                }
                hashMap.put("group_id", x02);
                RoomDetailFragment roomDetailFragment = this.f60275a;
                if (tab != null) {
                    i11 = tab.getPosition();
                } else {
                    i11 = 0;
                }
                hashMap.put("page_tab_name", roomDetailFragment.F0(i11));
                com.transsion.baselib.helper.a.f52514a.l("groupdetail", hashMap);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            View view;
            if (tab != null) {
                view = tab.getCustomView();
            } else {
                view = null;
            }
            TextView textView = (TextView) view;
            if (textView != null) {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }
    }
}
