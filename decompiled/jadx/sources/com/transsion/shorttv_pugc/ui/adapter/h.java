package com.transsion.shorttv_pugc.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.shorttv_pugc.base.adapter.BaseBindingQuickAdapter;
import com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView;
import com.transsion.shorttv_pugc.bean.DubsInfo;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ms.e;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/h;", "Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter;", "Lcom/transsion/shorttv_pugc/bean/DubsInfo;", "Lms/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "H1", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lms/e;", "binding", "item", "", "I1", "(Lms/e;Lcom/transsion/shorttv_pugc/bean/DubsInfo;)V", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class h extends BaseBindingQuickAdapter<DubsInfo, e> {
    public h() {
        super((List) null, 1, (DefaultConstructorMarker) null);
    }

    /* renamed from: H1 */
    public e E1(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.h(layoutInflater, "inflater");
        Intrinsics.h(viewGroup, "parent");
        e c11 = e.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* renamed from: I1 */
    public void F1(e eVar, DubsInfo dubsInfo) {
        int i11;
        Intrinsics.h(eVar, "binding");
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        eVar.f75762b.setSelected(dubsInfo.isSelected());
        AppCompatTextView appCompatTextView = eVar.f75763c;
        String lanName = dubsInfo.getLanName();
        String str = "";
        if (lanName == null) {
            lanName = str;
        }
        appCompatTextView.setText(lanName);
        ShortTvGradientTextView shortTvGradientTextView = eVar.f75764d;
        String lanName2 = dubsInfo.getLanName();
        if (lanName2 != null) {
            str = lanName2;
        }
        shortTvGradientTextView.setText(str);
        AppCompatTextView appCompatTextView2 = eVar.f75763c;
        Intrinsics.g(appCompatTextView2, "tvName");
        int i12 = 8;
        if (!dubsInfo.isSelected()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        appCompatTextView2.setVisibility(i11);
        ShortTvGradientTextView shortTvGradientTextView2 = eVar.f75764d;
        Intrinsics.g(shortTvGradientTextView2, "tvNameSelected");
        if (dubsInfo.isSelected()) {
            i12 = 0;
        }
        shortTvGradientTextView2.setVisibility(i12);
    }
}
