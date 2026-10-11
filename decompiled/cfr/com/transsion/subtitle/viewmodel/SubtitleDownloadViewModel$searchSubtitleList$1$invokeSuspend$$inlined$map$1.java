/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;

public final class SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1
implements b {
    final /* synthetic */ b a;
    final /* synthetic */ SubtitleDownloadViewModel b;
    final /* synthetic */ i c;
    final /* synthetic */ String d;
    final /* synthetic */ DownloadBean e;
    final /* synthetic */ String f;
    final /* synthetic */ int g;

    public SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1(b b9, SubtitleDownloadViewModel subtitleDownloadViewModel, i i8, String string2, DownloadBean downloadBean, String string3, int n8) {
        this.a = b9;
        this.b = subtitleDownloadViewModel;
        this.c = i8;
        this.d = string2;
        this.e = downloadBean;
        this.f = string3;
        this.g = n8;
    }

    public Object a(c object, Continuation object2) {
        b b9 = this.a;
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.b;
        i i8 = this.c;
        String string2 = this.d;
        DownloadBean downloadBean = this.e;
        String string3 = this.f;
        int n8 = this.g;
        SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2 subtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2 = new SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2((c)object, subtitleDownloadViewModel, i8, string2, downloadBean, string3, n8);
        if ((object = b9.a(subtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

