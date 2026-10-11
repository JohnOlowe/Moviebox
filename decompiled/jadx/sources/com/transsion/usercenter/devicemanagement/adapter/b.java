package com.transsion.usercenter.devicemanagement.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import java.util.List;
import jw.d;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/usercenter/devicemanagement/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Ljw/d;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljw/d;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class b extends BaseQuickAdapter {
    public b() {
        super(R$layout.item_linked_device, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, d dVar) {
        int i11;
        int i12;
        boolean z10;
        int i13;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dVar, WebConstants.FIELD_ITEM);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.deviceIcon);
        String a11 = dVar.a();
        if (a11 == null || StringsKt.q0(a11)) {
            imageView.setImageResource(dVar.c());
        } else {
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(dVar.a()).i(dVar.c()).d(imageView);
        }
        baseViewHolder.setText(R$id.deviceName, (CharSequence) dVar.d());
        View view = baseViewHolder.getView(R$id.currentDeviceTag);
        int i14 = 8;
        if (dVar.e()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.loginTimeLayout);
        if (dVar.e()) {
            i12 = 8;
        } else {
            i12 = 0;
        }
        view2.setVisibility(i12);
        int i15 = R$id.lastLoginTime;
        String b11 = dVar.b();
        if (b11 == null) {
            b11 = "";
        }
        baseViewHolder.setText(i15, (CharSequence) b11);
        View view3 = baseViewHolder.getView(R$id.deviceDivider);
        if (baseViewHolder.getBindingAdapterPosition() != CollectionsKt.n(getData())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i14 = 0;
        }
        view3.setVisibility(i14);
        View view4 = baseViewHolder.itemView;
        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
        if (dVar.e()) {
            i13 = 74;
        } else {
            i13 = 69;
        }
        layoutParams.height = a.b(i13);
        view4.setLayoutParams(layoutParams);
    }
}
