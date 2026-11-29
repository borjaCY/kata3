package software.ulpgc.katas.domain.model;

import java.time.Instant;
import java.util.Objects;

public record User(String name, Gender gender, Instant birthday, Photo photo) {
    public record Photo(byte[] data) {

        @Override
            public boolean equals(Object obj) {
                if (obj == this) return true;
                if (obj == null || obj.getClass() != this.getClass()) return false;
                var that = (Photo) obj;
                return Objects.equals(this.data, that.data);
            }

        @Override
            public String toString() {
                return "Photo[" +
                        "data=" + data + ']';
            }


        }
}
