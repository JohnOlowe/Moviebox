package com.transsion.publish.ui;

import android.location.Address;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.SelectLocationAdapter;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jg.c;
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
import lg.a;
import sm.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 P2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001d\u0010O\u001a\u0004\u0018\u00010J8BX\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/transsion/publish/ui/SelectLocationFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lhp/i;", "<init>", "()V", "", "checkGPS", "t0", "requestCurrentLocation", "A0", "r0", "D0", "F0", "", "type", "z0", "(I)V", "", "Lcom/transsion/room/api/bean/LocationPlace;", "list", "G0", "(Ljava/util/List;)V", "item", "B0", "(Lcom/transsion/room/api/bean/LocationPlace;)V", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lhp/i;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "getEmptyDescText", "initViewData", "initViewModel", "initListener", "retryLoadData", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "Lcom/transsion/publish/adapter/SelectLocationAdapter;", "a", "Lcom/transsion/publish/adapter/SelectLocationAdapter;", "mAdapter", "Lcom/transsion/publish/viewmodel/LocationPlaceViewModel;", "b", "Lcom/transsion/publish/viewmodel/LocationPlaceViewModel;", "mViewModel", "", "c", "Ljava/lang/Double;", "lat", "d", "lon", "e", "Ljava/lang/String;", "countryCode", "f", "Lcom/transsion/room/api/bean/LocationPlace;", "curLocationPlace", "g", "Landroid/view/View;", "mLoadingView", "h", "I", "placeType", "Laq/a;", "i", "Laq/a;", "mGpsServiceHelper", "Lcom/transsion/room/api/IRoomApi;", "j", "Lkotlin/Lazy;", "getMRoomApi", "()Lcom/transsion/room/api/IRoomApi;", "mRoomApi", "k", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SelectLocationFragment extends PageStatusFragment<i> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f59401k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private SelectLocationAdapter f59402a;

    /* renamed from: b  reason: collision with root package name */
    private LocationPlaceViewModel f59403b;

    /* renamed from: c  reason: collision with root package name */
    private Double f59404c;

    /* renamed from: d  reason: collision with root package name */
    private Double f59405d;

    /* renamed from: e  reason: collision with root package name */
    private String f59406e;

    /* renamed from: f  reason: collision with root package name */
    private LocationPlace f59407f;

    /* renamed from: g  reason: collision with root package name */
    private View f59408g;

    /* renamed from: h  reason: collision with root package name */
    private int f59409h;

    /* renamed from: i  reason: collision with root package name */
    private aq.a f59410i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f59411j = LazyKt.b(new r0());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SelectLocationFragment a(LocationPlace locationPlace) {
            SelectLocationFragment selectLocationFragment = new SelectLocationFragment();
            selectLocationFragment.setArguments(d.b(TuplesKt.a("location_data", locationPlace)));
            return selectLocationFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f59412a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f59412a = function1;
        }

        public final Function a() {
            return this.f59412a;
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
            this.f59412a.invoke(obj);
        }
    }

    private final void A0() {
        SelectLocationAdapter selectLocationAdapter = this.f59402a;
        if (selectLocationAdapter != null) {
            selectLocationAdapter.D1(this.f59404c, this.f59405d);
        }
        a.C0299a aVar = lg.a.f27369a;
        int i11 = this.f59409h;
        a.C0299a.f(aVar, "LocationS", "Select--- get location success, placeType:" + i11 + ", do next", false, 4, (Object) null);
        int i12 = this.f59409h;
        if (i12 == 0) {
            r0();
        } else if (i12 == 1) {
            F0();
        } else if (i12 == 2) {
            z0(2);
        }
        if (this.f59404c != null && this.f59405d != null) {
            MMKV b11 = com.transsion.baselib.report.launch.b.f1681a.b();
            Double d11 = this.f59404c;
            Double d12 = this.f59405d;
            b11.putString("key_lo_last_lat_lon", d11 + "," + d12);
        }
    }

    private final void B0(LocationPlace locationPlace) {
        fp.a aVar = new fp.a();
        aVar.o(8);
        aVar.n(1);
        aVar.q(locationPlace);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(SelectLocationFragment selectLocationFragment, LocationPlace locationPlace) {
        String str;
        if (locationPlace == null) {
            a.C0299a.f(lg.a.f27369a, "LocationS", "Select--- get location fail", false, 4, (Object) null);
            selectLocationFragment.showContentView();
            SelectLocationAdapter selectLocationAdapter = selectLocationFragment.f59402a;
            if (selectLocationAdapter != null) {
                selectLocationAdapter.Y0(selectLocationFragment.getErrorView(false));
            }
            return Unit.f74408a;
        }
        selectLocationFragment.f59404c = locationPlace.getLat();
        selectLocationFragment.f59405d = locationPlace.getLon();
        Address locationAddress = locationPlace.getLocationAddress();
        if (locationAddress != null) {
            str = locationAddress.getCountryCode();
        } else {
            str = null;
        }
        selectLocationFragment.f59406e = str;
        selectLocationFragment.f59407f = locationPlace;
        selectLocationFragment.A0();
        return Unit.f74408a;
    }

    private final void D0() {
        Double d11 = this.f59404c;
        if (d11 != null) {
            double doubleValue = d11.doubleValue();
            Double d12 = this.f59405d;
            if (d12 != null) {
                double doubleValue2 = d12.doubleValue();
                IRoomApi mRoomApi = getMRoomApi();
                if (mRoomApi != null) {
                    mRoomApi.e(doubleValue, doubleValue2, new y0(this));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E0(SelectLocationFragment selectLocationFragment, List list) {
        String name;
        String distance;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            selectLocationFragment.z0(0);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((LocationPlace) it.next()).setCountryCode(selectLocationFragment.f59406e);
            }
            LocationPlaceViewModel locationPlaceViewModel = selectLocationFragment.f59403b;
            if (locationPlaceViewModel != null) {
                locationPlaceViewModel.o(list);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(collection);
            LocationPlace locationPlace = selectLocationFragment.f59407f;
            if (!(locationPlace == null || (name = locationPlace.getName()) == null || name.length() == 0 || (distance = locationPlace.getDistance()) == null || distance.length() == 0)) {
                arrayList.add(locationPlace);
            }
            selectLocationFragment.G0(arrayList);
        }
        return Unit.f74408a;
    }

    private final void F0() {
        double d11;
        LocationPlaceViewModel locationPlaceViewModel = this.f59403b;
        if (locationPlaceViewModel != null) {
            Double d12 = this.f59404c;
            double d13 = 0.0d;
            if (d12 != null) {
                d11 = d12.doubleValue();
            } else {
                d11 = 0.0d;
            }
            Double valueOf = Double.valueOf(d11);
            Double d14 = this.f59405d;
            if (d14 != null) {
                d13 = d14.doubleValue();
            }
            locationPlaceViewModel.k(valueOf, Double.valueOf(d13));
        }
    }

    private final void G0(List list) {
        showContentView();
        if (list.isEmpty()) {
            showEmptyView(false);
            return;
        }
        SelectLocationAdapter selectLocationAdapter = this.f59402a;
        if (selectLocationAdapter != null) {
            selectLocationAdapter.n1(CollectionsKt.U0(list));
        }
    }

    private final void checkGPS() {
        LinearLayout linearLayout;
        aq.a aVar = this.f59410i;
        if (aVar == null || !aVar.b()) {
            i iVar = (i) getMViewBinding();
            if (iVar != null && (linearLayout = iVar.f61970b) != null) {
                c.k(linearLayout);
            }
        } else if (this.f59405d == null || this.f59404c == null) {
            a.C0299a.r(lg.a.f27369a, "LocationS", new String[]{"Select---GPS is open, location null, get location----"}, false, 4, (Object) null);
            requestCurrentLocation();
        } else {
            a.C0299a.r(lg.a.f27369a, "LocationS", new String[]{"Select---GPS is open, location not null"}, false, 4, (Object) null);
            A0();
        }
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi) this.f59411j.getValue();
    }

    /* access modifiers changed from: private */
    public static final IRoomApi mRoomApi_delegate$lambda$0() {
        return (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0078, code lost:
        if (r6.b(r7, r4.doubleValue(), r3.doubleValue(), r1.doubleValue()) > 30000.0f) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r0() {
        /*
            r15 = this;
            lg.a$a r0 = lg.a.f27369a
            r4 = 4
            r5 = 0
            java.lang.String r1 = "LocationS"
            java.lang.String r2 = "Select--- client, getCache"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r1 = "key_lo_last_lat_lon"
            r2 = 0
            java.lang.String r3 = r0.getString(r1, r2)
            r0 = 1
            if (r3 == 0) goto L_0x0094
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x007b }
            java.lang.String r1 = ","
            java.lang.String[] r4 = new java.lang.String[]{r1}     // Catch:{ all -> 0x007b }
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            java.util.List r1 = kotlin.text.StringsKt.S0(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x007b }
            boolean r2 = r1.isEmpty()     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x0034
        L_0x0032:
            r2 = r0
            goto L_0x007e
        L_0x0034:
            r2 = 0
            java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x007b }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x007b }
            java.lang.Double r3 = kotlin.text.StringsKt.s(r3)     // Catch:{ all -> 0x007b }
            java.lang.Object r1 = r1.get(r0)     // Catch:{ all -> 0x007b }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x007b }
            java.lang.Double r1 = kotlin.text.StringsKt.s(r1)     // Catch:{ all -> 0x007b }
            java.lang.Double r4 = r15.f59404c     // Catch:{ all -> 0x007b }
            if (r4 == 0) goto L_0x0032
            java.lang.Double r5 = r15.f59405d     // Catch:{ all -> 0x007b }
            if (r5 == 0) goto L_0x0032
            if (r3 == 0) goto L_0x0032
            if (r1 == 0) goto L_0x0032
            ak.s r6 = ak.s.f50109a     // Catch:{ all -> 0x007b }
            kotlin.jvm.internal.Intrinsics.e(r4)     // Catch:{ all -> 0x007b }
            double r7 = r4.doubleValue()     // Catch:{ all -> 0x007b }
            java.lang.Double r4 = r15.f59405d     // Catch:{ all -> 0x007b }
            kotlin.jvm.internal.Intrinsics.e(r4)     // Catch:{ all -> 0x007b }
            double r9 = r4.doubleValue()     // Catch:{ all -> 0x007b }
            double r11 = r3.doubleValue()     // Catch:{ all -> 0x007b }
            double r13 = r1.doubleValue()     // Catch:{ all -> 0x007b }
            float r1 = r6.b(r7, r9, r11, r13)     // Catch:{ all -> 0x007b }
            r3 = 1189765120(0x46ea6000, float:30000.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0032
            goto L_0x007e
        L_0x007b:
            r1 = move-exception
            r2 = r0
            goto L_0x0086
        L_0x007e:
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0085 }
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0085 }
            goto L_0x0090
        L_0x0085:
            r1 = move-exception
        L_0x0086:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.a(r1)
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)
        L_0x0090:
            kotlin.Result.m0boximpl(r1)
            goto L_0x0095
        L_0x0094:
            r2 = r0
        L_0x0095:
            if (r2 == 0) goto L_0x009f
            com.transsion.publish.viewmodel.LocationPlaceViewModel r0 = r15.f59403b
            if (r0 == 0) goto L_0x00b2
            r0.i()
            goto L_0x00b2
        L_0x009f:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = "LocationS"
            java.lang.String r3 = "Select--- client 已超距离，清除缓存，使用 getNearbyPlaces"
            r1.c(r2, r3, r0)
            com.transsion.publish.viewmodel.LocationPlaceViewModel r0 = r15.f59403b
            if (r0 == 0) goto L_0x00af
            r0.h()
        L_0x00af:
            r15.D0()
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.SelectLocationFragment.r0():void");
    }

    private final void requestCurrentLocation() {
        IRoomApi mRoomApi;
        showLoadingView();
        FragmentActivity activity = getActivity();
        if (activity != null && (mRoomApi = getMRoomApi()) != null) {
            mRoomApi.b(activity, new w0(this));
        }
    }

    private final void t0() {
        String str;
        Integer v11;
        ConfigBean c11 = f.f2508c.a().c("sa_use_server_place", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        int i11 = 0;
        if (!(str == null || str.length() == 0 || (v11 = StringsKt.v(str)) == null)) {
            i11 = v11.intValue();
        }
        this.f59409h = i11;
    }

    /* access modifiers changed from: private */
    public static final void u0(SelectLocationFragment selectLocationFragment, View view) {
        aq.a aVar;
        a.C0299a.f(lg.a.f27369a, "LocationS", "Select--- openGPS click", false, 4, (Object) null);
        if (selectLocationFragment.getActivity() != null && (aVar = selectLocationFragment.f59410i) != null) {
            aVar.a(new x0(selectLocationFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit v0(SelectLocationFragment selectLocationFragment, boolean z10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (z10) {
            i iVar = (i) selectLocationFragment.getMViewBinding();
            if (!(iVar == null || (linearLayout2 = iVar.f61970b) == null)) {
                c.g(linearLayout2);
            }
            selectLocationFragment.requestCurrentLocation();
        } else {
            i iVar2 = (i) selectLocationFragment.getMViewBinding();
            if (!(iVar2 == null || (linearLayout = iVar2.f61970b) == null)) {
                c.k(linearLayout);
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocationS", "Select--- openGPS result:" + z10, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void w0(SelectLocationFragment selectLocationFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        LocationPlace locationPlace;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof LocationPlace) {
                locationPlace = (LocationPlace) item;
            } else {
                locationPlace = null;
            }
            if (locationPlace != null) {
                selectLocationFragment.B0(locationPlace);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit x0(SelectLocationFragment selectLocationFragment, List list) {
        String name;
        String distance;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            lg.a.f27369a.c("LocationS", "Select--- server, 无数据", true);
            selectLocationFragment.z0(1);
        } else {
            List U0 = CollectionsKt.U0(collection);
            a.C0299a aVar = lg.a.f27369a;
            int size = list.size();
            aVar.c("LocationS", "Select--- server,有数据展示，count:" + size, true);
            LocationPlace locationPlace = selectLocationFragment.f59407f;
            if (!(locationPlace == null || (name = locationPlace.getName()) == null || name.length() == 0 || (distance = locationPlace.getDistance()) == null || distance.length() == 0)) {
                U0.add(0, locationPlace);
            }
            selectLocationFragment.G0(U0);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(SelectLocationFragment selectLocationFragment, List list) {
        String name;
        String distance;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            lg.a.f27369a.c("LocationS", "Select--- client 无缓存 getNearbyPlaces", true);
            selectLocationFragment.D0();
        } else {
            List U0 = CollectionsKt.U0(collection);
            a.C0299a aVar = lg.a.f27369a;
            int size = list.size();
            aVar.c("LocationS", "Select--- client, 有缓存，使用缓存数据，count:" + size, true);
            LocationPlace locationPlace = selectLocationFragment.f59407f;
            if (!(locationPlace == null || (name = locationPlace.getName()) == null || name.length() == 0 || (distance = locationPlace.getDistance()) == null || distance.length() == 0)) {
                U0.add(0, locationPlace);
            }
            selectLocationFragment.G0(U0);
        }
        return Unit.f74408a;
    }

    private final void z0(int i11) {
        String name;
        String distance;
        ArrayList arrayList = new ArrayList();
        LocationPlace locationPlace = this.f59407f;
        if (!(locationPlace == null || (name = locationPlace.getName()) == null || name.length() == 0 || (distance = locationPlace.getDistance()) == null || distance.length() == 0)) {
            arrayList.add(locationPlace);
        }
        G0(arrayList);
    }

    public String getEmptyDescText() {
        String string = Utils.a().getString(R$string.location_fail_tips);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public View getLoadingView() {
        if (this.f59408g == null) {
            this.f59408g = LayoutInflater.from(requireContext()).inflate(R$layout.layout_select_location_loading, getFlStateView(), false);
        }
        return this.f59408g;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (appCompatTextView = iVar.f61972d) != null) {
            appCompatTextView.setOnClickListener(new t0(this));
        }
    }

    public void initViewData() {
        RecyclerView recyclerView;
        t0();
        SelectLocationAdapter selectLocationAdapter = new SelectLocationAdapter();
        selectLocationAdapter.w1(new s0(this));
        this.f59402a = selectLocationAdapter;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (recyclerView = iVar.f61971c) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f59402a);
        }
    }

    public void initViewModel() {
        LocationPlaceViewModel locationPlaceViewModel = (LocationPlaceViewModel) new v0((y0) this).a(LocationPlaceViewModel.class);
        locationPlaceViewModel.l().j(this, new b(new u0(this)));
        locationPlaceViewModel.j().j(this, new b(new v0(this)));
        this.f59403b = locationPlaceViewModel;
        checkGPS();
    }

    public void onCreate(Bundle bundle) {
        Serializable serializable;
        LocationPlace locationPlace;
        Double d11;
        Double d12;
        String str;
        String str2;
        String str3;
        Double d13;
        Double d14;
        String str4;
        LocationPlace locationPlace2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        aq.a aVar = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("location_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof LocationPlace) {
            locationPlace = (LocationPlace) serializable;
        } else {
            locationPlace = null;
        }
        this.f59407f = locationPlace;
        a.C0299a aVar2 = lg.a.f27369a;
        if (locationPlace != null) {
            d11 = locationPlace.getLat();
        } else {
            d11 = null;
        }
        LocationPlace locationPlace3 = this.f59407f;
        if (locationPlace3 != null) {
            d12 = locationPlace3.getLon();
        } else {
            d12 = null;
        }
        LocationPlace locationPlace4 = this.f59407f;
        if (locationPlace4 != null) {
            str = locationPlace4.getName();
        } else {
            str = null;
        }
        LocationPlace locationPlace5 = this.f59407f;
        if (locationPlace5 != null) {
            str2 = locationPlace5.getDistance();
        } else {
            str2 = null;
        }
        a.C0299a.v(aVar2, "LocationS", "Select--- onCreate, lat:" + d11 + ", lon：" + d12 + " name:" + str + ",distance:" + str2, false, 4, (Object) null);
        LocationPlace locationPlace6 = this.f59407f;
        if (locationPlace6 != null) {
            if (locationPlace6 != null) {
                str3 = locationPlace6.getDistance();
            } else {
                str3 = null;
            }
            if ((str3 == null || str3.length() == 0) && (locationPlace2 = this.f59407f) != null) {
                locationPlace2.setDistance("<1m");
            }
            LocationPlace locationPlace7 = this.f59407f;
            if (locationPlace7 != null) {
                d13 = locationPlace7.getLat();
            } else {
                d13 = null;
            }
            this.f59404c = d13;
            LocationPlace locationPlace8 = this.f59407f;
            if (locationPlace8 != null) {
                d14 = locationPlace8.getLon();
            } else {
                d14 = null;
            }
            this.f59405d = d14;
            LocationPlace locationPlace9 = this.f59407f;
            if (locationPlace9 != null) {
                str4 = locationPlace9.getCountryCode();
            } else {
                str4 = null;
            }
            this.f59406e = str4;
        }
        IRoomApi mRoomApi = getMRoomApi();
        if (mRoomApi != null) {
            aVar = mRoomApi.f(this);
        }
        this.f59410i = aVar;
    }

    public void retryLoadData() {
        requestCurrentLocation();
    }

    /* renamed from: s0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
