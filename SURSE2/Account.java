package CLASE;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;

public class Account {
    Information info_user;
    ArrayList<Character> charater_list;
    int played_games;

    public Account(ArrayList<Character> charater_list ,int played_games, Information info_user) {
        this.played_games = played_games;
        this.charater_list = charater_list;
        this.info_user = info_user;
    }

    static class Information {
        Credentials user_credentials;
        SortedSet<String> favorite_games;
        String name;
        String country;

        public Information(Credentials user_credentials , SortedSet<String> favorite_games, String name, String country) {
            this.name = name;
            this.country = country;
            this.favorite_games = favorite_games;
            this.user_credentials = user_credentials;
        }

        private Information(Builder builder) {
            this.user_credentials = builder.user_credentials;
            this.favorite_games = builder.favorite_games;
            this.name = builder.name;
            this.country = builder.country;
        }

        public static class Builder {
            private Credentials user_credentials;
            private SortedSet<String> favorite_games;
            private String name;
            private String country;

            public Builder setUserCredentials(Credentials user_credentials) {
                this.user_credentials = user_credentials;
                return this;
            }

            public Builder setFavoriteGames(SortedSet<String> favorite_games) {
                this.favorite_games = favorite_games;
                return this;
            }

            public Builder setName(String name) {
                this.name = name;
                return this;
            }

            public Builder setCountry(String country) {
                this.country = country;
                return this;
            }


            public Information build() {
                return new Information(this);
            }
        }
    }

}
