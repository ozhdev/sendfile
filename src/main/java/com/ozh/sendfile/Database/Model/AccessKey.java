package com.ozh.sendfile.Database.Model;

import org.jetbrains.annotations.NotNull;

public class AccessKey {
    private final String keyText;
    private long createdAt;
    private long expiresAt;
    boolean isExpires;
    
    public AccessKey(@NotNull String keyText , 
        long createdAt , long expiresAt , boolean isExpires) {
            this.keyText = keyText;
            this.createdAt = createdAt;
            this.expiresAt = expiresAt;
            this.isExpires = isExpires;
        }

        public void setCreatedAt(int createdAt) {
            this.createdAt = createdAt;
        }

        public boolean isExpires() {
            return isExpires;
        }

        public void setExpires(boolean isExpires) {
            this.isExpires = isExpires;
        }

        public void setExpiresAt(int expiresAt) {
            this.expiresAt = expiresAt;
        }

        public String getKeyText() {
            return keyText;
        }

        public long getExpiresAt() {
            return expiresAt;
        }

        public long getCreatedAt() {
            return createdAt;
        }
}
