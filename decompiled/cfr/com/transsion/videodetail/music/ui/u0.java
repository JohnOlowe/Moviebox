/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment;
import kotlin.jvm.functions.Function1;

public final class u0
implements Function1 {
    public final /* synthetic */ SubjectMusicHeaderFragment a;

    public /* synthetic */ u0(SubjectMusicHeaderFragment subjectMusicHeaderFragment) {
        this.a = subjectMusicHeaderFragment;
    }

    public final Object invoke(Object object) {
        SubjectMusicHeaderFragment subjectMusicHeaderFragment = this.a;
        object = (DownloadBean)object;
        return SubjectMusicHeaderFragment.c0(subjectMusicHeaderFragment, (DownloadBean)object);
    }
}

