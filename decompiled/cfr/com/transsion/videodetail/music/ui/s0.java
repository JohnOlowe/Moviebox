/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment;
import kotlin.jvm.functions.Function1;

public final class s0
implements Function1 {
    public final /* synthetic */ SubjectMusicHeaderFragment a;

    public /* synthetic */ s0(SubjectMusicHeaderFragment subjectMusicHeaderFragment) {
        this.a = subjectMusicHeaderFragment;
    }

    public final Object invoke(Object object) {
        SubjectMusicHeaderFragment subjectMusicHeaderFragment = this.a;
        object = (MusicLikedDbBean)object;
        return SubjectMusicHeaderFragment.g0(subjectMusicHeaderFragment, (MusicLikedDbBean)object);
    }
}

