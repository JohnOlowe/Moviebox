/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class AppointSubject
extends Subject {
    public static final int $stable = 8;
    private String appointmentDate;

    public AppointSubject(String string2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -1, -1 >>> 5, null);
        this.appointmentDate = string2;
    }

    public static /* synthetic */ AppointSubject copy$default(AppointSubject appointSubject, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = appointSubject.appointmentDate;
        }
        return appointSubject.copy(string2);
    }

    public final String component1() {
        return this.appointmentDate;
    }

    public final AppointSubject copy(String string2) {
        AppointSubject appointSubject = new AppointSubject(string2);
        return appointSubject;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AppointSubject;
        if (!bl2) {
            return false;
        }
        object = (AppointSubject)object;
        String string2 = this.appointmentDate;
        object = ((AppointSubject)object).appointmentDate;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAppointmentDate() {
        return this.appointmentDate;
    }

    public int hashCode() {
        int n8;
        String string2 = this.appointmentDate;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setAppointmentDate(String string2) {
        this.appointmentDate = string2;
    }

    public String toString() {
        String string2 = this.appointmentDate;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppointSubject(appointmentDate=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

