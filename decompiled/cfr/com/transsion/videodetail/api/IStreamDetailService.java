/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.api;

import androidx.fragment.app.Fragment;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function1;

public interface IStreamDetailService {
    public Fragment a(String var1, String var2, String var3);

    public Fragment b(Subject var1, String var2, String var3, boolean var4, boolean var5);

    public void c(Fragment var1, int var2, String var3, Function1 var4);

    public Fragment d(Subject var1, String var2, String var3, boolean var4, boolean var5);
}

