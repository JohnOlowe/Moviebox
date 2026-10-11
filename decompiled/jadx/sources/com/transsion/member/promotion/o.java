package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class o implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f55612a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f55613b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function0 f55614c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function0 f55615d;

    public /* synthetic */ o(String str, Function0 function0, Function0 function02, Function0 function03) {
        this.f55612a = str;
        this.f55613b = function0;
        this.f55614c = function02;
        this.f55615d = function03;
    }

    public final Object invoke(Object obj, Object obj2) {
        return PromotionManager.u(this.f55612a, this.f55613b, this.f55614c, this.f55615d, (FragmentActivity) obj, (SkuPromotionItem) obj2);
    }
}
