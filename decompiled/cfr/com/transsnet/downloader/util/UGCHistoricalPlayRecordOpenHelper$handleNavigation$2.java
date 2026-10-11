/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class UGCHistoricalPlayRecordOpenHelper$handleNavigation$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ DownloadBean $downloadBean;
    final /* synthetic */ boolean $isDownloaded;
    final /* synthetic */ boolean $isShortTV;
    final /* synthetic */ String $ops;
    final /* synthetic */ String $queryVideoId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $ugcVideoId;
    final /* synthetic */ String $ugcVideoType;
    final /* synthetic */ String $videoStyle;
    int label;

    UGCHistoricalPlayRecordOpenHelper$handleNavigation$2(String string2, boolean bl, DownloadBean downloadBean, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl2, Continuation continuation) {
        this.$videoStyle = string2;
        this.$isDownloaded = bl;
        this.$downloadBean = downloadBean;
        this.$ugcVideoId = string3;
        this.$queryVideoId = string4;
        this.$subjectId = string5;
        this.$collectionId = string6;
        this.$ops = string7;
        this.$ugcVideoType = string8;
        this.$isShortTV = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$videoStyle;
        boolean bl = this.$isDownloaded;
        DownloadBean downloadBean = this.$downloadBean;
        String string3 = this.$ugcVideoId;
        String string4 = this.$queryVideoId;
        String string5 = this.$subjectId;
        String string6 = this.$collectionId;
        String string7 = this.$ops;
        String string8 = this.$ugcVideoType;
        boolean bl2 = this.$isShortTV;
        object = new UGCHistoricalPlayRecordOpenHelper$handleNavigation$2(string2, bl, downloadBean, string3, string4, string5, string6, string7, string8, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCHistoricalPlayRecordOpenHelper$handleNavigation$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCHistoricalPlayRecordOpenHelper$handleNavigation$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$videoStyle;
            Object object2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
            boolean bl = Intrinsics.c(object, object2);
            n8 = this.$isDownloaded ? 1 : 0;
            if (n8 != 0) {
                object2 = this.$downloadBean;
                if (object2 != null) {
                    String string2 = this.$ugcVideoId;
                    boolean bl2 = this.$isShortTV;
                    String string3 = this.$subjectId;
                    String string4 = this.$collectionId;
                    String string5 = this.$ops;
                    String string6 = this.$ugcVideoType;
                    String string7 = this.$videoStyle;
                    if (string2 == null) {
                        string2 = ((DownloadBean)object2).getUgcVideoId();
                    }
                    String string8 = string2;
                    if (!bl2 && !bl) {
                        object = UGCHistoricalPlayRecordOpenHelper.a;
                        UGCHistoricalPlayRecordOpenHelper.b((UGCHistoricalPlayRecordOpenHelper)object, string2, string4, string5, (DownloadBean)object2);
                    } else {
                        UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper = UGCHistoricalPlayRecordOpenHelper.a;
                        UGCHistoricalPlayRecordOpenHelper.c(uGCHistoricalPlayRecordOpenHelper, string3, string8, string4, string5, string6, string7);
                    }
                    object = Unit.a;
                } else {
                    bl = false;
                    object = null;
                }
            } else {
                object = this.$ugcVideoId;
                if (object == null) {
                    object = this.$queryVideoId;
                }
                object2 = UGCHistoricalPlayRecordOpenHelper.a;
                String string9 = this.$subjectId;
                String string10 = this.$collectionId;
                String string11 = this.$ops;
                String string12 = this.$ugcVideoType;
                String string13 = this.$videoStyle;
                UGCHistoricalPlayRecordOpenHelper.c((UGCHistoricalPlayRecordOpenHelper)object2, string9, (String)object, string10, string11, string12, string13);
                object = Unit.a;
            }
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

