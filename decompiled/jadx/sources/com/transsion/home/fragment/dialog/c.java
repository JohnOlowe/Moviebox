package com.transsion.home.fragment.dialog;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class c implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f54042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f54043b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f54044c;

    public /* synthetic */ c(AppCompatImageView appCompatImageView, String str, View view) {
        this.f54042a = appCompatImageView;
        this.f54043b = str;
        this.f54044c = view;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return CategoryDiscoverDialog.a.D1(this.f54042a, this.f54043b, this.f54044c, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Long) obj3).longValue());
    }
}
