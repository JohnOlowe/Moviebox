package com.transsion.api.gateway.config;

/* compiled from: source */
public enum WorkMode {
    MODE_TEST(1),
    MODE_ONLINE(3);
    
    private int mode;

    private WorkMode(int i11) {
        this.mode = i11;
    }

    public int getMode() {
        return this.mode;
    }
}
