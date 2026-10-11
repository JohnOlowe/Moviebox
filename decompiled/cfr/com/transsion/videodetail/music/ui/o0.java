/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class o0
implements Function1 {
    public final /* synthetic */ SubjectMusicHeaderFragment a;
    public final /* synthetic */ MovieDetailViewModel b;

    public /* synthetic */ o0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MovieDetailViewModel movieDetailViewModel) {
        this.a = subjectMusicHeaderFragment;
        this.b = movieDetailViewModel;
    }

    public final Object invoke(Object object) {
        SubjectMusicHeaderFragment subjectMusicHeaderFragment = this.a;
        MovieDetailViewModel movieDetailViewModel = this.b;
        object = (Pair)object;
        return SubjectMusicHeaderFragment.h0(subjectMusicHeaderFragment, movieDetailViewModel, (Pair)object);
    }
}

