/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone.bean;

import java.io.Serializable;

public final class LoginSmsCodeRequest
implements Serializable {
    private int authType;
    private String cc;
    private String inviteCode;
    private String mail;
    private String package_name;
    private String password;
    private String phone;
    private int type;
    private String verificationCode;

    public final String account() {
        String string2;
        int n8 = this.authType;
        int n9 = 1;
        if (n8 == n9) {
            string2 = this.mail;
            if (string2 == null) {
                string2 = "";
            }
        } else {
            string2 = this.cc;
            String string3 = this.phone;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public final String dataKey() {
        String string2;
        int n8 = this.authType;
        int n9 = 1;
        String string3 = "_";
        if (n8 == n9) {
            string2 = this.mail;
            String string4 = this.verificationCode;
            String string5 = this.password;
            String string6 = this.inviteCode;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string3);
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(string5);
            stringBuilder.append(string3);
            stringBuilder.append(string6);
            string2 = stringBuilder.toString();
        } else {
            string2 = this.cc;
            String string7 = this.phone;
            String string8 = this.verificationCode;
            String string9 = this.password;
            String string10 = this.inviteCode;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string7);
            stringBuilder.append(string3);
            stringBuilder.append(string8);
            stringBuilder.append(string3);
            stringBuilder.append(string9);
            stringBuilder.append(string3);
            stringBuilder.append(string10);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public final int getAuthType() {
        return this.authType;
    }

    public final String getCc() {
        return this.cc;
    }

    public final String getInviteCode() {
        return this.inviteCode;
    }

    public final String getMail() {
        return this.mail;
    }

    public final String getPackage_name() {
        return this.package_name;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final void setAuthType(int n8) {
        this.authType = n8;
    }

    public final void setCc(String string2) {
        this.cc = string2;
    }

    public final void setInviteCode(String string2) {
        this.inviteCode = string2;
    }

    public final void setMail(String string2) {
        this.mail = string2;
    }

    public final void setPackage_name(String string2) {
        this.package_name = string2;
    }

    public final void setPassword(String string2) {
        this.password = string2;
    }

    public final void setPhone(String string2) {
        this.phone = string2;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setVerificationCode(String string2) {
        this.verificationCode = string2;
    }
}

