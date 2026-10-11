package com.transsion.home.view;

import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.home.bean.HomeTabItem;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class c implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomTabAdView f54803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f54804b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomeTabItem f54805c;

    public /* synthetic */ c(CustomTabAdView customTabAdView, AppCompatImageView appCompatImageView, HomeTabItem homeTabItem) {
        this.f54803a = customTabAdView;
        this.f54804b = appCompatImageView;
        this.f54805c = homeTabItem;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return CustomTabAdView.h(this.f54803a, this.f54804b, this.f54805c, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Long) obj3).longValue());
    }
}
