package com.transsion.publish.adapter;

import ak.s;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.publish.R$layout;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.web.api.WebConstants;
import hp.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/transsion/publish/adapter/SelectLocationAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/room/api/bean/LocationPlace;", "Lcom/transsion/publish/adapter/SelectLocationAdapter$SelectLocationItemVH;", "<init>", "()V", "", "lat", "lon", "", "D1", "(Ljava/lang/Double;Ljava/lang/Double;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "C1", "(Landroid/view/ViewGroup;I)Lcom/transsion/publish/adapter/SelectLocationAdapter$SelectLocationItemVH;", "holder", "item", "B1", "(Lcom/transsion/publish/adapter/SelectLocationAdapter$SelectLocationItemVH;Lcom/transsion/room/api/bean/LocationPlace;)V", "F", "Ljava/lang/Double;", "curLat", "G", "curLon", "SelectLocationItemVH", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SelectLocationAdapter extends BaseQuickAdapter {
    private Double F;
    private Double G;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/publish/adapter/SelectLocationAdapter$SelectLocationItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lhp/j;", "viewBinding", "<init>", "(Lhp/j;)V", "a", "Lhp/j;", "f", "()Lhp/j;", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class SelectLocationItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final j f59202a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public SelectLocationItemVH(hp.j r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f59202a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.adapter.SelectLocationAdapter.SelectLocationItemVH.<init>(hp.j):void");
        }

        public final j f() {
            return this.f59202a;
        }
    }

    public SelectLocationAdapter() {
        super(R$layout.item_select_location, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(SelectLocationItemVH selectLocationItemVH, LocationPlace locationPlace) {
        String str;
        double d11;
        double d12;
        Intrinsics.h(selectLocationItemVH, "holder");
        Intrinsics.h(locationPlace, WebConstants.FIELD_ITEM);
        selectLocationItemVH.f().f61975c.setText(locationPlace.getName());
        String distance = locationPlace.getDistance();
        if (distance == null || distance.length() == 0) {
            Double d13 = this.F;
            if (d13 != null) {
                d11 = d13.doubleValue();
            } else {
                d11 = 0.0d;
            }
            if (d11 > 0.0d) {
                Double d14 = this.G;
                if (d14 != null) {
                    d12 = d14.doubleValue();
                } else {
                    d12 = 0.0d;
                }
                if (d12 > 0.0d) {
                    if (this.F == null || this.G == null || locationPlace.getLat() == null || locationPlace.getLon() == null) {
                        str = null;
                    } else {
                        s sVar = s.f50109a;
                        Double d15 = this.F;
                        Intrinsics.e(d15);
                        double doubleValue = d15.doubleValue();
                        Double d16 = this.G;
                        Intrinsics.e(d16);
                        double doubleValue2 = d16.doubleValue();
                        Double lat = locationPlace.getLat();
                        Intrinsics.e(lat);
                        double doubleValue3 = lat.doubleValue();
                        Double lon = locationPlace.getLon();
                        Intrinsics.e(lon);
                        str = sVar.a(doubleValue, doubleValue2, doubleValue3, lon.doubleValue());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (!(str == null || str.length() == 0)) {
                        sb2.append(locationPlace.getDistance());
                        sb2.append("·");
                    }
                    sb2.append(locationPlace.getAddress());
                    selectLocationItemVH.f().f61974b.setText(sb2);
                }
            }
        }
        str = locationPlace.getDistance();
        StringBuilder sb22 = new StringBuilder();
        sb22.append(locationPlace.getDistance());
        sb22.append("·");
        sb22.append(locationPlace.getAddress());
        selectLocationItemVH.f().f61974b.setText(sb22);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public SelectLocationItemVH y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        j c11 = j.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new SelectLocationItemVH(c11);
    }

    public final void D1(Double d11, Double d12) {
        this.F = d11;
        this.G = d12;
    }
}
