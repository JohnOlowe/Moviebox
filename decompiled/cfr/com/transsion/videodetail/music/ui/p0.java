/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment;
import kotlin.jvm.functions.Function1;

public final class p0
implements Function1 {
    public final /* synthetic */ SubjectMusicHeaderFragment a;

    public /* synthetic */ p0(SubjectMusicHeaderFragment subjectMusicHeaderFragment) {
        this.a = subjectMusicHeaderFragment;
    }

    public final Object invoke(Object object) {
        SubjectMusicHeaderFragment subjectMusicHeaderFragment = this.a;
        object = (MusicLikedRemoteItemBean)object;
        return SubjectMusicHeaderFragment.a0(subjectMusicHeaderFragment, (MusicLikedRemoteItemBean)object);
    }
}

