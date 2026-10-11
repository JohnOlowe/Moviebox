package com.transsion.ugcvideodetail.hepler;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sj.b;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f68494a = new g();

    /* compiled from: source */
    public static final class a implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1 f68495a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCVideoDetailViewModel f68496b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f68497c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f68498d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f68499e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f68500f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Boolean f68501g;

        a(Function1 function1, UGCVideoDetailViewModel uGCVideoDetailViewModel, String str, String str2, String str3, String str4, Boolean bool) {
            this.f68495a = function1;
            this.f68496b = uGCVideoDetailViewModel;
            this.f68497c = str;
            this.f68498d = str2;
            this.f68499e = str3;
            this.f68500f = str4;
            this.f68501g = bool;
        }

        public void a(int i11, long j11, View view) {
            Function1 function1 = this.f68495a;
            UGCVideoDetailViewModel uGCVideoDetailViewModel = this.f68496b;
            String str = this.f68497c;
            String str2 = this.f68498d;
            String str3 = this.f68499e;
            String str4 = this.f68500f;
            Boolean bool = this.f68501g;
            try {
                Result.Companion companion = Result.Companion;
                UGCVideo uGCVideo = (UGCVideo) function1.invoke(Integer.valueOf(i11));
                if (uGCVideo != null) {
                    String ugcVideoId = uGCVideo.getUgcVideoId();
                    if (ugcVideoId != null) {
                        if (!uGCVideoDetailViewModel.a0(ugcVideoId)) {
                            uGCVideoDetailViewModel.e0(ugcVideoId);
                            if (str != null) {
                                h.f68502a.g(str, uGCVideo, i11, j11, str2, str3, str4, bool);
                            }
                        }
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private g() {
    }

    public static /* synthetic */ b b(g gVar, RecyclerView recyclerView, UGCVideoDetailViewModel uGCVideoDetailViewModel, String str, Function1 function1, String str2, String str3, String str4, Boolean bool, int i11, Object obj) {
        String str5;
        String str6;
        String str7;
        Boolean bool2;
        int i12 = i11;
        if ((i12 & 16) != 0) {
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i12 & 32) != 0) {
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i12 & 64) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i12 & 128) != 0) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        return gVar.a(recyclerView, uGCVideoDetailViewModel, str, function1, str5, str6, str7, bool2);
    }

    public final b a(RecyclerView recyclerView, UGCVideoDetailViewModel uGCVideoDetailViewModel, String str, Function1 function1, String str2, String str3, String str4, Boolean bool) {
        RecyclerView recyclerView2 = recyclerView;
        Intrinsics.h(recyclerView, "recyclerView");
        Intrinsics.h(uGCVideoDetailViewModel, "viewModel");
        Intrinsics.h(function1, "getItemAtPosition");
        b bVar = new b(0.6f, new a(function1, uGCVideoDetailViewModel, str, str2, str3, str4, bool), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        recyclerView.addOnScrollListener(bVar);
        return bVar;
    }

    public final void c(UGCVideo uGCVideo, int i11, String str, String str2, String str3, String str4) {
        if (uGCVideo != null && str != null) {
            h.f68502a.f(str, uGCVideo, i11, str2, str3, str4);
        }
    }
}
