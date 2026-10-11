/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import bg.b;
import com.therouter.router.RouteItem;

public interface IMovieDetailService {
    public void a(RouteItem var1, b var2);

    public void b(Context var1, Bundle var2, Class var3, String var4);

    public void c(Fragment var1);

    public String d();

    public Fragment e(Bundle var1, Class var2);
}

