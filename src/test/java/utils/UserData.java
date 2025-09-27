package utils;


    public class UserData {
        private String username;
        private String password;
        private String role;

        private UserData(Builder builder) {
            this.username = builder.username;
            this.password = builder.password;
            this.role = builder.role;
        }

        // Getters
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getRole() { return role; }

        // Builder Class
        public static class Builder {
            private String username;
            private String password;
            private String role;

            public Builder username(String username) {
                this.username = username; return this;
            }

            public Builder password(String password) {
                this.password = password; return this;
            }

            public Builder role(String role) {
                this.role = role; return this;
            }

            public UserData build() {
                return new UserData(this);
            }
        }
    }

